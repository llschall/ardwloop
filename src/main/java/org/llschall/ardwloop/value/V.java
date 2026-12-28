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
package org.llschall.ardwloop.value;

import org.llschall.ardwloop.structure.StructureException;

/**
 * The V class represents a structure with five integer values: v, w, x, y, and z.
 */
public class V {

    /**
     * The integer value of v.
     */
    public int v;

    /**
     * The integer value of w.
     */
    public int w;

    /**
     * The integer value of x.
     */
    public int x;

    /**
     * The integer value of y.
     */
    public int y;

    /**
     * The integer value of z.
     */
    public int z;

    /**
     * Default constructor for V. Initializes all fields to zero.
     */
    public V() {
        v = 0;
        w = 0;
        x = 0;
        y = 0;
        z = 0;
    }

    /**
     * Sets the value of the specified field (v, w, x, y, or z) to the given integer.
     *
     * @param c the character representing the field ('v', 'w', 'x', 'y', or 'z')
     * @param i the integer value to set
     * @throws StructureException if the character is not one of the valid fields
     */
    public void fromChar(char c, int i) {
        switch (c) {
            case 'v' -> v = i;
            case 'w' -> w = i;
            case 'x' -> x = i;
            case 'y' -> y = i;
            case 'z' -> z = i;
            default ->
                    throw new StructureException("Unexpected character: " + c);
        }
    }
}
