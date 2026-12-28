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
package org.llschall.ardwloop.serial.bus;

import org.llschall.ardwloop.structure.utils.Logger;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;

class Cable {

    final String logId;

    private final ArrayBlockingQueue<Character> input = new ArrayBlockingQueue<>(99);
    private final ArrayBlockingQueue<Character> available = new ArrayBlockingQueue<>(99);
    private final ArrayBlockingQueue<Character> output = new ArrayBlockingQueue<>(99);

    public Cable(String logId) {
        this.logId = logId;
    }

    void push(char c) {
        input.add(c);
    }

    void pushZero() {
        available.add('*');
    }

    String check() {
        int size = input.size();
        return check(size);
    }

    String check(int n) {
        Logger.msg("check " + n);
        StringWriter writer = new StringWriter();
        for (int i = 0; i < n; i++) {
            try {
                Character c = input.poll(1, java.util.concurrent.TimeUnit.SECONDS);
                if (c == null) {
                    throw new RuntimeException("Time out while waiting on " + logId);
                }
                writer.append(c);
                available.add(c);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        return writer.toString();
    }

    int available() {
        try {
            Character c = available.take();
            if (c == '*') return 0;
            output.add(c);
            return 1;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    String dump() {
        StringWriter writer = new StringWriter();
        ArrayList<Character> list;
        list = new ArrayList<>(this.input);
        for (int i = list.size() - 1; i >= 0; i--) {
            writer.append(list.get(i));
        }
        writer.append(" >>> ");
        list = new ArrayList<>(this.output);
        for (int i = list.size() - 1; i >= 0; i--) {
            writer.append(list.get(i));
        }
        return writer.toString();
    }

    void release(int n) {
        for (int i = 0; i < n; i++) {
            Character c = input.remove();
            output.add(c);
        }
    }

    void releaseAll() {
        while (!input.isEmpty()) {
            Character c = input.remove();
            output.add(c);
        }
    }

    char pull() {
        try {
            return output.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void clear() {
        input.clear();
    }
}
