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

import org.llschall.ardwloop.serial.misc.IArduino;
import org.llschall.ardwloop.structure.utils.Logger;

// Commodore side
class Arduino implements IArduino {

    private final AbstractBusTest busTest;
    int av = 0;

    public Arduino(AbstractBusTest busTest) {
        this.busTest = busTest;
    }

    @Override
    public int available() {
        int i = busTest.cableA2C.available();
        Logger.msg("Commodore.av " + i + " (" + av + ")");
        if (i == 0) {
            av++;
            busTest.check(av);
        } else {
            av = 0;
        }
        return i;
    }

    @Override
    public char send() {
        char c = busTest.cableA2C.pull();
        Logger.msg("Commodore.rd " + c);
        return c;
    }

    @Override
    public void receive(char c) {
        Logger.msg("Commodore.wr " + c);
        busTest.cableC2A.push(c);
    }

}
