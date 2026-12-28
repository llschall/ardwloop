/*
 * Copyright 2024 Laurent Schall
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

/*
 * Welcome to the Ardwloop Demo,
 * customized for board based on ESP32 and bluetooth communication.
 *
 * Featuring Ardwloop 0.4.3
 *
 * Make sure you selected an ESP32 board in your IDE
 * before trying to compile this.
 */

#include <Ardwloop.h>
#include <BluetoothSerial.h>

int LED_BUILTIN = 2;

BluetoothSerial SerialBT;

void prm_serial_begin(int i) {
    SerialBT.begin("BT2024");
}

int prm_available() {
  return SerialBT.available();
}

int prm_read(char* c, int i) {
  return SerialBT.readBytes(c,i);
}

int prm_write(char c) {
  return SerialBT.write(c);
}

void setup() {
  pinMode(LED_BUILTIN, OUTPUT);
  digitalWrite(LED_BUILTIN, HIGH);
  delay(700);

  // Make the led blink on start up
  for (int i = 0; i < 5; i++) {
    digitalWrite(LED_BUILTIN, HIGH);
    delay(300);
    digitalWrite(LED_BUILTIN, LOW);
    delay(300);
  }

  // Inject the BluetoothSerial library dependency
  ardw_setup_inject(BAUD_9600,
                    &prm_serial_begin, &prm_available, &prm_read, &prm_write);
}

int i = 0;
int last_v = -1;

void loop() {
  ardw_loop();

  int v = ardw_r()->a.v;

  if (v == 1) {
    digitalWrite(LED_BUILTIN, HIGH);
    if (v != last_v) {
      i++;
    }
  } else {
    digitalWrite(LED_BUILTIN, LOW);
  }

  ardw_s()->a.x = i;
  last_v = v;

  delay(99);
}