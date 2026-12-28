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
#ifndef ardwloop_core_h
#define ardwloop_core_h

//////////////////////////////////
// MODEL
//////////

struct D {
  int v, w, x, y, z;
};
struct V {
  D a, b, c, d, e, f, g, h, i;
};

void reboot();

void wr(char);
char rd();

void fct_inject(void (*prm_log)(const char *), void (*prm_delay)(unsigned long),
                void (*prm_write_low)(int), void (*prm_write_high)(int),
                void (*prm_pin_out)(int), bool (*prm_post)());

void fct_inject_serial(void (*prm_serial_begin)(int), int (*prm_available)(),
                       int (*prm_read)(char *, int), int (*prm_write)(char));

void func_delay(unsigned long ms);
int func_read(char *arr, int n);
int func_available();

void core_init(int);
void core_setup(long);
void core_loop();

void core_post(bool (*p)());

char core_prg();
int core_reset_pin();
int core_rc();
int core_sc();
int core_arrc();
int core_delay_read();
int core_delay_post();
V *core_s();
void core_str(char* str, int size);
int core_arr(int);
V *core_p();
V *core_r();

void init_j();
void reset();
void send_s();
void send_p();

void log(const char *, int, int);
void log(const char *, int, char);
void log(const char *, char, int);
void log(const char *, char, char);
void log(const char *);

#endif