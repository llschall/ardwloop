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
package org.llschall.ardwloop.serial;

import org.junit.jupiter.api.Assertions;
import org.llschall.ardwloop.structure.utils.Logger;

class ResetEntry implements IBackEntry {

    final String rb = "K-CWC12C5C4C03C7C9C";
    int av = 0;

    @Override
    public int available() {
        if (av > rb.length() - 1) {
            System.err.println("ERROR av[" + av + "]");
            Logger.err("FAILURE");
            Assertions.fail();
        }
        char c = rb.charAt(av);
        av++;
        return c == '-' ? 0 : 1;
    }

    @Override
    public char read() {
        av--;
        if (av > rb.length() - 1) {
            System.err.println("ERROR rb[" + av + "]");
            Logger.err("FAILURE");
            Assertions.fail();
        }
        char c = rb.charAt(av);
        System.out.println("JAVA rb[" + av + "] > " + c);
        av++;
        return c;
    }

    @Override
    public void write(char c) {
        System.out.println("JAVA char = " + c);
    }

}
