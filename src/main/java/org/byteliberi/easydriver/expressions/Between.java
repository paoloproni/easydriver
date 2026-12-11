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
import org.byteliberi.easydriver.TableField;

import java.util.LinkedList;
import java.util.List;

/**
 * This is the logical operator <pre>BETWEEN AND</bre>
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class Between implements ExpressionAPI {
    private final static String PARAM_PLACEHOLDER = "?";
    private final static String BETWEEN = " BETWEEN ";
    private final static String AND = " AND ";
    
    /**
     * This is the list of parameters which are going to receive the values later
     */
    private List<TableField<?>> parameters = new LinkedList<TableField<?>>();

    /**
     * What lays at the left of the word <pre>BETWEEN</pre>
     */
    private String field;
    
    /**
     * String version of the first parameter
     */
    private String first;
    
    /**
     * String version of the second parameter
     */
    private String second;

    /**
     * Creates a new instance of this class
     * @param field What lays at the left of the word <pre>BETWEEN</pre>
     * @param first String version of the first parameter,
     * it follows <pre>BETWEEN</pre> and stays before <pre>AND</pre>
     * @param second String version of the second parameter, 
     * it follows <pre>AND</pre>
     */
    public Between(final String field,
                   final String first,
                   final String second) {

        this.field = field;
        this.first = first;
        this.second = second;
    }

    /**
     * Creates a new instance of this class
     * @param field What lays at the left of the word <pre>BETWEEN</pre>
     * @param first First parameter, it follows <pre>BETWEEN</pre> and stays before <pre>AND</pre>
     * @param second Second parameter, it follows <pre>AND</pre>
     */
    public Between(final TableField<?> field,
                   final TableField<?> first,
                   final TableField<?> second) {

        this.field = field.getCompleteName();

        this.first = PARAM_PLACEHOLDER;
        this.parameters.add(first);

        this.second = PARAM_PLACEHOLDER;
        this.parameters.add(second);
    }

    @Override
    public String createString() {
        final StringBuilder sb = new StringBuilder(field.length() + first.length() + second.length()
                                     + BETWEEN.length() + AND.length());
        sb.append(field).append(BETWEEN).append(first).append(AND).append(second);
        return sb.toString();
    }

    @Override
    public List<TableField<?>> getParameters() {
        return this.parameters;
    }
    
    
}
