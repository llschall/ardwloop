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
#ifndef ardwloop_jni
#define ardwloop_jni

#include "ardwloop_core.h"

int entry_check(int i);
void entry_begin(int reboot, int read, int post, int beforeK, int j);

void entry_init();
void entry_setup(long);
void entry_loop();

void entry_reset();

char entry_prg();

V *entry_s();
void entry_str(char* str, int size);
int entry_arr(int);
V *entry_r();

char entry_prg();
int entry_reset_pin();
int entry_rc();
int entry_sc();
int entry_arrc();
int entry_delay_read();
int entry_delay_post();

#endif