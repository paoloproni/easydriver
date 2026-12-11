/*
 * EasyDriver is a library that let a programmer build queries easier
 * than using plain JDBC.
 * Copyright (C) 2011 Paolo Proni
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
 *
 * SPDX-License-Identifier: Apache-2.0
 */
package org.byteliberi.easydriver.expressions;

import org.byteliberi.easydriver.ExpressionAPI;

/**
 * This is the logical operator <code>OR</code>
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class Or extends DualOperator {
    private final static String OPERATOR = " OR ";

    /**
     * Creates a new instance of this class.
     * @param left Left part of the expression.
     * @param right Right part of the expression.
     */
    public Or(final ExpressionAPI left, final ExpressionAPI right) {
        super(left, OPERATOR, right);
        setParentheses(true);
    }
}
