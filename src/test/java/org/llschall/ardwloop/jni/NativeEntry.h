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
void fake_log(char *msg);
void fake_delay(unsigned long);
void fake_write_low(int);
void fake_write_high(int);
void fake_pin_out(int);
void fake_serial_begin(int);
int fake_available();
int fake_read(char *, int);
int fake_write(char);
void fake_post(bool);

void back_print(int log, char *str);
void back_print(int log, char *str, va_list c);

void log_dbg(char *str);
void log_dbg(char *str, va_list c);

int env_not_found_error();
int class_not_found_error();

int import_S(char* str, int size, char c, int v, int w, int x, int y, int z);
int export_d(D data, jchar d);
int export_v(V data, jchar v, jchar d);
int export_arr(int);