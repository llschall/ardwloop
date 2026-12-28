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
import org.llschall.ardwloop.structure.StructureException;
import org.llschall.ardwloop.structure.utils.Logger;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

import static org.llschall.ardwloop.serial.Serial.C;
import static org.llschall.ardwloop.serial.Serial.C_;
import static org.llschall.ardwloop.serial.Serial.J;
import static org.llschall.ardwloop.serial.Serial.J_;
import static org.llschall.ardwloop.serial.Serial.K;
import static org.llschall.ardwloop.serial.Serial.K_;
import static org.llschall.ardwloop.serial.Serial.P;
import static org.llschall.ardwloop.serial.Serial.R;
import static org.llschall.ardwloop.serial.Serial.T;

public class MsgEntry implements IBackEntry {

    final List<Msg> msgs; // list of all messages
    int m = 0; // index of the current message
    boolean writing; // false if reading message should be made available
    int i = 0; // index of the current char
    int av = 0; // how many successive times available() is called

    MsgEntry(char program, int resetPin, int rc, int sc, int arrc, int read, int post) {
        this.msgs = new ArrayList<>();
        this.msgs.add(new Msg("", K_ + P + J + K + P));
        this.msgs.add(new Msg(J_, J_));
        this.msgs.add(new Msg("", K_));

        String c = arrc < 10 ? "0" + arrc : "" + arrc;
        String c2a = C_ + program + C + resetPin + C + rc + C + sc + C + c + C + read + C + post + C;
        this.msgs.add(new Msg(K_, c2a));

        StringWriter writer = new StringWriter();
        writer.append(R);
        for (int i1 = 0; i1 < arrc; i1++) {
            writer.append("+");
        }

        this.msgs.add(new Msg("S000" + T, writer.toString() + T));
    }

    MsgEntry(char program, int resetPin, int rc, int sc, int arrc) {
        this(program, resetPin, rc, sc, arrc, 0, 0);
    }

    void addMsg(String a2c, String c2a) {
        msgs.add(new Msg(a2c, c2a));
    }

    @Override
    public int available() {
        if (writing) {
            return 0;
        }

        Msg msg = msgs.get(m);
        String buf = msg.c2a();
        if (buf.isEmpty()) {
            incM();
            writing = false;
            return 0;
        }

        int size = buf.length() - i;
        if (size > 0) {
            av = 0;
            return size;
        }
        av++;
        if (av > 9) {
            Logger.err("Too many available() calls", new StructureException("Too many available() calls !"));
            Logger.err("FAILURE");
            Assertions.fail();
        }
        return size;
    }

    @Override
    public char read() {
        av = 0;
        String buf = msgs.get(m).c2a();
        char c = buf.charAt(i);
        i++;
        if (i == buf.length()) {
            Logger.msg("[" + m + "] All read !");
            incM();
            boolean nextMsgHasNothingToWrite = m < msgs.size() && msgs.get(m).a2c().isEmpty();
            writing = !nextMsgHasNothingToWrite;
        }
        return c;
    }

    private void incM() {
        m++;
        i = 0;
    }

    @Override
    public void write(char c) {
        av = 0;
        Msg msg = msgs.get(m);
        String str = msg.a2c();
        char c0 = str.charAt(i);

        if (c0 == c) {
            i++;
        } else {
            Assertions.fail("[" + m + "] " + c + " instead of " + c0 + " in (" + i + ")" + str);
        }
        if (i == str.length()) {
            Logger.msg("[" + m + "] == Got " + msg + " ==");
            // switch to reading
            i = 0;
            writing = false;
        }
    }

}

record Msg(String a2c, String c2a) {
    public static final String EMPTY_A = "av+aw+ax+ay+az+";
}