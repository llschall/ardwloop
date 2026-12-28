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
package org.llschall.ardwloop.serial.misc;

import org.llschall.ardwloop.serial.port.ISerialPort;

public class FakePort implements ISerialPort {

    final IArduino arduino;

    public FakePort(IArduino arduino) {
        this.arduino = arduino;
    }

    @Override
    public int bytesAvailable() {
        return arduino.available();
    }

    @Override
    public void readBytes(byte[] bytes, long n) {
        for (int i = 0; i < n; i++) {
            bytes[i] = (byte) arduino.send();
        }
    }

    @Override
    public int writeBytes(byte[] bytes, int size) {
        for (byte b : bytes) {
            arduino.receive((char) b);
        }
        return size;
    }

    @Override
    public boolean openPort() {
        return true;
    }

    @Override
    public void closePort() {

    }

    @Override
    public String getDescriptivePortName() {
        return "FAKE";
    }

    @Override
    public String getSystemPortName() {
        return "FAKE";
    }

    @Override
    public String getPortDescription() {
        return "FAKE";
    }

    @Override
    public int getBaudRate() {
        return 0;
    }

    @Override
    public void setBaudRate(int baud) {

    }
}
