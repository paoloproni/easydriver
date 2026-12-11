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
import java.util.List;

import org.byteliberi.easydriver.TableField;

/**
 * This is the logical operator <code>NOT</code>
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class Not implements ExpressionAPI {
    private final static String NOT = " NOT ";
    
    /**
     * This expression is what this class has to logically negate.
     */
    private ExpressionAPI expression;

    /**
     * Creates a new instance of this class
     * @param expression what this class has to logically negate.
     */
    public Not(ExpressionAPI expression) {
        this.expression = expression;
    }

    @Override
    public String createString() {
        final String expStr = this.expression.createString();
        final StringBuilder sb = new StringBuilder(NOT.length() + expStr.length() + 2);
        sb.append(NOT).append('(').append(expStr).append(')');
        return sb.toString();
    }

    @Override
    public List<TableField<?>> getParameters() {
        return this.expression.getParameters();
    }
}
