
#include <HTTPClient.h>
#include "ArduinoJson.h"
#include <WiFiUdp.h>
#include <PubSubClient.h>
#include <NewPing.h> //sensor ultrasonido
#include <ESP32Servo.h>
// Replace 0 by ID of this current device
const int DEVICE_ID = 1;
const int GROUP_ID = 1;
Servo servo;

int test_delay = 1000; // so we don't spam the API
boolean describe_tests = true;
int cont=0;
// Replace 0.0.0.0 by your server local IP (ipconfig [windows] or ifconfig [Linux o MacOS] gets IP assigned to your PC)
String serverName = "http://192.168.126.125:8084/";
HTTPClient http;

// Replace WifiName and WifiPassword by your WiFi credentials
#define STASSID "Xiaomi 11T"    //"Your_Wifi_SSID"
#define STAPSK "123elcorteingles" //"Your_Wifi_PASSWORD"
//#define PIN_LED 17

// MQTT configuration
WiFiClient espClient;
PubSubClient client(espClient);

// Server IP, where de MQTT broker is deployed
const char *MQTT_BROKER_ADRESS = "192.168.126.125"; //poner el de mi router
const uint16_t MQTT_PORT = 1883;
const char* mqtt_topic = "Sensor 1"; // Nuevo topic para suscribirse

// Name for this MQTT client
const char *MQTT_CLIENT_NAME = "ESP_ivansamuel"; //este valor depende de la placa, lo suyo es poner el getDeviceId() para no ir cambiando

// callback a ejecutar cuando se recibe un mensaje
// en este ejemplo, muestra por serial el mensaje recibido

String mensaje="";
void OnMqttReceived(char* topic, byte* payload, unsigned int length) {
  Serial.print("Received on ");
  Serial.print(topic);
  Serial.print(": ");

  String content = "";
  for (size_t i = 0; i < length; i++)
  {
    content.concat((char)payload[i]);
  }
  Serial.print(content);
  Serial.println();
  if (content == "OFF" || content == "ON"){
  mensaje = content;

  }
}

// inicia la comunicacion MQTT
// inicia establece el servidor y el callback al recibir un mensaje
void InitMqtt()
{
  client.setServer(MQTT_BROKER_ADRESS, MQTT_PORT);
  client.setCallback(OnMqttReceived);
}
#define TRIG_PIN 5
#define ECHO_PIN 18
#define MAX_DISTANCE 200 // Distancia máxima en cm
NewPing sonar(TRIG_PIN, ECHO_PIN, MAX_DISTANCE);
#define LED_VERDE 27
#define LED_NARANJA 26
#define LED_ROJO 25

// Setup
void setup()
{
  Serial.begin(9600);
  //Iniciar conexion con el WIFI
  Serial.println();
  Serial.print("Conectando a ");
  Serial.println(STASSID);
  //pinMode(PIN_LED, OUTPUT);
  servo.attach(17);
  pinMode(TRIG_PIN, OUTPUT);
  //Implementamos el semaforo
  pinMode(LED_VERDE,OUTPUT);
  pinMode(LED_NARANJA,OUTPUT);
  pinMode(LED_ROJO,OUTPUT);
  //
  pinMode(ECHO_PIN, INPUT);
  /* Explicitly set the ESP32 to be a WiFi-client, otherwise, it by default,
     would try to act as both a client and an access-point and could cause
     network-issues with your other WiFi-devices on your WiFi-network. */
  WiFi.mode(WIFI_STA);
  WiFi.begin(STASSID, STAPSK);

  while (WiFi.status() != WL_CONNECTED)
  {
    delay(500);
    Serial.print(".");
  }

  InitMqtt();

  Serial.println("");
  Serial.println("WiFi connected");
  Serial.println("IP address: ");
  Serial.println(WiFi.localIP());
  Serial.println("Setup!");
}

// conecta o reconecta al MQTT
// consigue conectar -> suscribe a topic y publica un mensaje
// no -> espera 5 segundos
void ConnectMqtt()
{
  Serial.print("Empezando conexion con el MQTT");
  if (client.connect(MQTT_CLIENT_NAME))
  {
    
    Serial.print("Conectado");
    client.subscribe(mqtt_topic);
  }
  else
  {
    Serial.print("Failed MQTT connection, rc=");
    Serial.print(client.state());
    Serial.println(" intenta de nuevo en 5 segundos");

    delay(5000);
  }
}

// gestiona la comunicación MQTT
// comprueba que el cliente está conectado
// no -> intenta reconectar
// si -> llama al MQTT loop
void HandleMqtt()
{
  if (!client.connected())
  {
    ConnectMqtt();
      }
  client.loop();
  
}

String response;

String serializeSensor(float status, long timestamp, float value, int groupId, int nPlaca)
{
  // StaticJsonObject allocates memory on the stack, it can be
  // replaced by DynamicJsonDocument which allocates in the heap.
  //
  DynamicJsonDocument doc(2048);

  // Add values in the document
  //
  doc["status"] = status;
  doc["timestamp"] = timestamp;
  doc["value"] = value;
  doc["groupId"] = groupId;
  doc["nPlaca"] = nPlaca;
  doc["removed"] = false;

  // Generate the minified JSON and send it to the Serial port.
  //
  String output;
  serializeJson(doc, output);
  Serial.println(output);

  return output;
}
void deserializeSensor(int httpResponseCode)
{
  if (httpResponseCode > 0)
  {
    Serial.print("HTTP Response code: ");
    Serial.println(httpResponseCode);
    String responseJson = http.getString();
    // allocate the memory for the document
    DynamicJsonDocument doc(ESP.getMaxAllocHeap());

    // parse a JSON array
    DeserializationError error = deserializeJson(doc, responseJson);

    if (error)
    {
      Serial.print(F("deserializeJson() failed: "));
      Serial.println(error.f_str());
      return;
    }

    // extract the values
    JsonArray array = doc.as<JsonArray>();
    for (JsonObject sensor : array)
    {
      int id = sensor["id"];
      String status = sensor["status"].as<String>();
      long timestamp = sensor["timestamp"];
      int value = sensor["value"];
      int groupId = sensor["groupId"];
      int nPlaca = sensor["nPlaca"];

      Serial.println((
                         "Sensor: [id: " + String(id) +
                         ", status: " + status +
                         ", timestamp: " + String(timestamp) +
                         ", value: " + String(value) +
                         ", groupId: " + String(groupId) +
                         ", nPlaca: " + String(nPlaca) +
                         "]")
                         .c_str());
    }
  }
  else
  {
    Serial.print("Error code: ");
    Serial.println(httpResponseCode);
  }
}

String serializeActuator(float status, int idActuator, long timestamp, float value, int groupId, int nPlaca)
{
  DynamicJsonDocument doc(2048);

  doc["status"] = status;
  doc["idActuator"] = idActuator;
  doc["timestamp"] = timestamp;
  doc["value"] = value;
  doc["groupId"] = groupId;
  doc["nPlaca"] = nPlaca;
  doc["removed"] = false;

  String output;
  serializeJson(doc, output);
  return output;
}
void deserializeActuator(int httpResponseCode)
{

  if (httpResponseCode > 0)
  {
    Serial.print("HTTP Response code: ");
    Serial.println(httpResponseCode);
    String responseJson = http.getString();
    // allocate the memory for the document
    DynamicJsonDocument doc(ESP.getMaxAllocHeap());

    // parse a JSON array
    DeserializationError error = deserializeJson(doc, responseJson);

    if (error)
    {
      Serial.print(F("deserializeJson() failed: "));
      Serial.println(error.f_str());
      return;
    }

    // extract the values
    JsonArray array = doc.as<JsonArray>();
    for (JsonObject sensor : array)
    {
    float status = doc["status"];
    int idActuator = doc["idActuator"];
    float value= doc["value"];
    long timestamp = doc["timestamp"];
    int idGroup = doc["idGroup"];
    int nPlaca = doc["nPlaca"];

Serial.println((
                     "Actuador: [status: " + String(status) +
                     ", idActuator: " + String(idActuator) +
                     ", value: " + String(value) +
                     ", timestamp: " + String(timestamp) +
                     ", idGroup: " + String(idGroup) +
                     ", nPlaca: " + String(nPlaca) +
                     "]")
                     .c_str());
    }
  }
  else
  {
    Serial.print("Error code: ");
    Serial.println(httpResponseCode);
  }
}
void test_response(int httpResponseCode)
{
  delay(test_delay);
  if (httpResponseCode > 0)
  {
    Serial.print("HTTP Response code: ");
    Serial.println(httpResponseCode);
    String payload = http.getString();
    Serial.println(payload);
  }
  else
  {
    Serial.print("Error code: ");
    Serial.println(httpResponseCode);
  }
}

void describe(char *description)
{
  if (describe_tests)
    Serial.println(description);
}

void GET_tests()
{

 /*  describe("Test GET all sensors");
  String serverPath = serverName + "/api/sensor/all*";
  http.begin(serverPath.c_str());
  deserializeDeviceBody(http.GET());
*/
  describe("Test GET all sensors with Connection");
  String serverPath = serverName + "/api/sensor";
  http.begin(serverPath.c_str());
  deserializeSensor(http.GET());

  describe("Test GET Sensor by idSensor");
  serverPath = serverName + "/api/sensor/:idSensor";
  http.begin(serverPath.c_str());
  deserializeSensor(http.GET());

  describe("Test GET last Sensor Byid");
  serverPath = serverName + "/api/sensor/last";
  http.begin(serverPath.c_str());
  deserializeSensor(http.GET());
  
  describe("Test GET last Sensor ByGroup");
  serverPath = serverName + "/api/sensor/group/last";
  http.begin(serverPath.c_str());
  deserializeSensor(http.GET());

       // ACTUADORES
  describe("Test GET all actuators");
  serverPath = serverName + "/api/actuador/all";
  http.begin(serverPath.c_str());
  deserializeActuator(http.GET());

  describe("Test GET all actuators with Connection");
  serverPath = serverName + "/api/actuador";
  http.begin(serverPath.c_str());
  deserializeActuator(http.GET());

  describe("Test GET actuador ById");
  serverPath = serverName + "/api/actuador/:idActuador";
  http.begin(serverPath.c_str());
  deserializeActuator(http.GET());
}

void POST_tests()
{

  //post de un actuador
  //value será 1 si la barrera esta abierta
  //0 en caso contrario
  int valor;
  int estado;
  if (mensaje=="ON"){
    estado=1; //1 significa que está encendido
    valor=1; // 1 significa que la barrera está abierta
  }else{
    estado=0; //0 significa apagado
    valor=0; // 0 significa que la barrera está cerrada
  }
  String actuator_states_body = serializeActuator(estado, 1,millis(),valor, GROUP_ID, 1);
//float status, int idActuator, long timestamp, float value, int groupId, int nPlaca
  describe("Test POST with actuators");
  String serverPath = serverName + "/api/actuador";
  http.begin(serverPath.c_str());
  test_response(http.POST(actuator_states_body));

  

  String sensor_value_body = serializeSensor(estado, millis(),sonar.ping_cm(),GROUP_ID, 1);
//int idSensor, float status, long timestamp, float value, int groupId, int nPlaca
  describe("Test POST with sensors");
  serverPath = serverName + "/api/sensor";
  http.begin(serverPath.c_str());
  test_response(http.POST(sensor_value_body));
}

 
 

// Run the tests!
void loop()
{
  if(cont==1000){
    cont=0;
    POST_tests();

    //seguir terminando el loop
 /*   int estadoLed= digitalRead(PIN_LED);
    if(estadoLed == HIGH){
      Serial.println("El led esta encendido");
    }else{
      Serial.println("El led está apagado");
    }*/

  }else{
    cont++;
  }

  if(mensaje == "ON"){
    servo.write(90);
    digitalWrite(LED_ROJO, LOW);
    digitalWrite(LED_VERDE, HIGH);
    
  }else{
    servo.write(0);
    digitalWrite(LED_VERDE, LOW);
    digitalWrite(LED_ROJO, HIGH);
  }

    
  
 
  HandleMqtt();
  //POST_tests();
}