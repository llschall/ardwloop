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
package org.llschall.ardwloop.jni;

public class NativeEntry {

    static {
        System.loadLibrary("entry");
    }

    public NativeEntry(boolean injectOnly) {
        inject();
        if (injectOnly) {
            return;
        }
        importS("", 0, 'a', 0, 0, 0, 0, 0);
    }

    public NativeEntry() {
        this(false);
    }

    public native int init();

    public native void inject();

    public native int ping(int i);

    public native int pong(int i);

    public native void setup(long baud);

    public native void loop();

    public native char prg();

    public native int resetPin();

    public native int rc();

    public native int sc();

    public native int arrc();

    public native int delayRead();

    public native int delayPost();

    public native void reset();

    public native int exportR(char v, char d);

    public native void importS(String str, int size, char c, int v, int w, int x, int y, int z);

    public native int exportArray(int i);
}