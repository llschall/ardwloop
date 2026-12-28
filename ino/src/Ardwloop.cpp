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
#include "Ardwloop.h"
#include "ardwloop_buffer.h"
#include "ardwloop_core.h"
#include "ardwloop_init.h"
#include "ardwloop_utils.h"
#include <stdio.h>

/////////////////////////////////

void ardw_setup(long baud) {
  inject_arduino_h();
  inject_serial();
  core_setup(baud);
}

void ardw_setup_inject(long baud, void (*prm_serial_begin)(int), int (*prm_available)(),
                       int (*prm_read)(char *, int), int (*prm_write)(char)) {
  inject_arduino_h();
  fct_inject_serial(prm_serial_begin, prm_available, prm_read, prm_write);
  core_setup(baud);
}

void ardw_loop() { core_loop(); }

/////////////////////////////////

V *ardw_s() { return core_s(); }
int ardw_array(int i) { return core_arr(i); }
void ardw_str(char* str, int size) { core_str(str, size); }
V *ardw_r() { return core_r(); }
V *ardw_p() { return core_p(); }

void ardw_post(bool (*p)()) { core_post(p); }
char ardw_prg() { return core_prg(); }

void ardw_log(void (*p)(const char *)) {
  inject_log(p);
}