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
#include "ardwloop_core.h"

int entry_check(int i) {
  log("\n# ardwloop_jni.h entry_check#");
  return i * 2;
}

void entry_init() {
  core_init(0);
}

void entry_setup(long baud) {
  log("\n# ardwloop_jni.h entry_setup#\n");
  core_setup(baud);
}

void entry_loop() {
  log("\n# ardwloop_jni.h entry_loop#\n");
  core_loop();
}

void entry_reset() {
  log("# ardwloop_jni.h entry_reset#");
  reset();
}

char entry_prg() { return core_prg(); }
int entry_reset_pin() { return core_reset_pin(); }
int entry_rc() { return core_rc(); }
int entry_sc() { return core_sc(); }
int entry_arrc() {return core_arrc(); }
int entry_delay_read() { return core_delay_read(); }
int entry_delay_post() { return core_delay_post(); }

V *entry_s() { return core_s(); }
void entry_str(char* str, int size) { core_str(str, size); }
int entry_arr(int i) { return core_arr(i); }
V *entry_r() { return core_r(); }
