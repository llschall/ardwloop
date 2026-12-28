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
#ifndef ardwloop_read_h
#define ardwloop_read_h

int impl_read(const int n);

void set_delay_read(int ms);

int get_delay_read();

void reset_bfn();

void receive_r(const char END, int *ARR, int ARRc, int Rc, const char *H, const int Kc, const char *K, struct D **Rv);

#endif
