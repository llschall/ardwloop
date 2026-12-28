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
#ifndef ardwloop_init
#define ardwloop_init

void inject_arduino_h();

void inject_serial();

void inject_log(void (*p)(const char *));

void impl_log(const char *msg);

void impl_delay(unsigned long ms);

void impl_write_low(int i);

void impl_write_high(int i);

void impl_pin_out(int pin);

void impl_serial_begin(int baud);

int impl_available();

int impl_read(char *buffer, const int n);

int impl_write(char c);

bool impl_post();

#endif