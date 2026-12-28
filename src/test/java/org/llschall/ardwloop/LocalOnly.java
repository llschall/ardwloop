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

import org.junit.jupiter.api.Assumptions;

import java.io.File;

public class LocalOnly {

    private final boolean isGitHub;
    private final static LocalOnly INSTANCE = new LocalOnly();

    private LocalOnly() {
        this.isGitHub = new File("/home/runner").exists();
    }

    public static LocalOnly get() {
        return INSTANCE;
    }

    public void skipOnGitHub() {
        Assumptions.assumeFalse(isGitHub);
    }
}
