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
package org.llschall.ardwloop;

import org.llschall.ardwloop.structure.StructureTimer;
import org.llschall.ardwloop.structure.utils.Logger;
import org.llschall.ardwloop.value.SerialData;

/**
 * Intended to check the connection on start-up only.
 */
class CheckSetup {

    private CheckSetup() {
        // never called
    }

    /**
     * Checks of the Serial connection is functional.
     *
     * @param args: ignored
     */
    public static void main(String[] args) {

        Logger.msg("Java: " + System.getProperty("java.runtime.version"));
        new CheckSetup().start();
    }

    void start() {

        new ArdwloopStarter().start(new IArdwProgram() {
            @Override
            public SerialData ardwSetup(SerialData s) {

                Logger.msg("""
                        \n
                        * * * * * * * * * * * * * * * * * * * * *
                         * *   Setup successfully triggered  * *
                        * * * * * * * * * * * * * * * * * * * * *
                        """);

                StructureTimer.get().shutdown();

                // dead code
                return new SerialData();
            }

            @Override
            public SerialData ardwLoop(SerialData s) {
                return null;
            }

            @Override
            public int getReadDelayMs() {
                return 0;
            }

            @Override
            public int getPostDelayMs() {
                return 0;
            }
        }, IArdwConfig.BAUD_9600);
    }

}
