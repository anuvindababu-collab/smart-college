#include <ESP8266WiFi.h>
#include <ESP8266HTTPClient.h>

// WiFi Details
const char* ssid = SECRET_SSID;
const char* password = SECRET_PASS;

// Backend URL
const char* serverURL =
"http://192.168.224.99:8080/api/sensor-readings";

// Sensor Pins
#define TDS_PIN A0
#define TRIG_PIN D1
#define ECHO_PIN D2

// IoT Device ID
const int deviceId = 1;

// Tank height in cm
// Testing value only. Change after measuring actual tank.
const float TANK_HEIGHT = 9.0;

void setup() {

  Serial.begin(9600);

  pinMode(TRIG_PIN, OUTPUT);
  pinMode(ECHO_PIN, INPUT);

  digitalWrite(TRIG_PIN, LOW);

  WiFi.mode(WIFI_STA);
  WiFi.begin(ssid, password);

  Serial.print("Connecting to WiFi");

  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }

  Serial.println("\nWiFi Connected!");
  Serial.println(WiFi.localIP());

  Serial.println("SMART COLLEGE IoT MONITORING STARTED");
}

void loop() {

  if (WiFi.status() == WL_CONNECTED) {

    // -------------------------
    // 1. TDS SENSOR READING
    // -------------------------

    int rawValue = analogRead(TDS_PIN);

    float voltage = rawValue * (3.3 / 1023.0);

    float tdsValue =
      (133.42 * voltage * voltage * voltage
      - 255.86 * voltage * voltage
      + 857.39 * voltage) * 0.5;

    Serial.print("Raw ADC: ");
    Serial.println(rawValue);

    Serial.print("TDS Value: ");
    Serial.print(tdsValue);
    Serial.println(" ppm");


    // -------------------------
    // 2. HC-SR04 WATER LEVEL
    // -------------------------

    digitalWrite(TRIG_PIN, LOW);
    delayMicroseconds(5);

    digitalWrite(TRIG_PIN, HIGH);
    delayMicroseconds(10);

    digitalWrite(TRIG_PIN, LOW);

    unsigned long duration =
      pulseIn(ECHO_PIN, HIGH, 30000);

    float waterLevel = -1;

    if (duration > 0) {

      float distance = duration * 0.0343 / 2;

      waterLevel =
        ((TANK_HEIGHT - distance) / TANK_HEIGHT) * 100;

      waterLevel = constrain(waterLevel, 0, 100);

      Serial.print("Distance: ");
      Serial.print(distance);
      Serial.println(" cm");

      Serial.print("Water Level: ");
      Serial.print(waterLevel);
      Serial.println("%");

      if (waterLevel <= 20) {
        Serial.println("ALERT: LOW WATER LEVEL");
      } else {
        Serial.println("Water Level Normal");
      }

    } else {
      Serial.println("No Echo Detected");
    }


    // -------------------------
    // 3. SEND DATA TO BACKEND
    // -------------------------

    WiFiClient client;
    HTTPClient http;

    http.begin(client, serverURL);

    http.addHeader("Content-Type", "application/json");

    String jsonData = "{";

    jsonData += "\"deviceId\":" + String(deviceId) + ",";
    jsonData += "\"tdsValue\":" + String(tdsValue, 2);

    if (waterLevel >= 0) {
      jsonData += ",\"waterLevel\":" + String(waterLevel, 2);
    }

    jsonData += "}";

    Serial.println("\nSending sensor data:");
    Serial.println(jsonData);

    int httpResponseCode = http.POST(jsonData);

    Serial.print("HTTP Response: ");
    Serial.println(httpResponseCode);

    if (httpResponseCode > 0) {
      Serial.println(http.getString());
    }

    http.end();

  } else {

    Serial.println("WiFi disconnected!");

  }

  Serial.println("-----------------------------");

  delay(10000);
}