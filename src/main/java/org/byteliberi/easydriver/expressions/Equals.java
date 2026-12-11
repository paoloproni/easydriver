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

/**
 * This is the mathematical operator <pre>=</pre>
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class Equals extends DualOperator {
    private final static String OPERATOR = " = ";
    
    /**
     * Creates a new instance of this class.
     * @param field Field name lays at the left of the operator, a <pre>?</pre>
     * is put at its right.
     */
    public Equals(TableField<?> field) {
    	super(field, OPERATOR);
    }
    
    /**
     * Creates a new instance of this class
     * @param field Field name lays at the left of the operator.
     * @param useCompleteName When true, the query is created using the complete field name, that is
     * the table name, followed by a dot and the field name, otherwise the simple field name is uesed.
     */
    public Equals(final TableField<?> field, final boolean useCompleteName) {
    	super(field, OPERATOR, useCompleteName);
    }

    /**
     * Creates a new instance of this class.
     * @param field Field name lays at the left of the operator.
     * @param right String which lays at the right of the operator.
     */
    public Equals(TableField<?> field, String right) {
        super(field, OPERATOR, right);
    }

    /**
     * Creates a new instance of this class.
     * @param left Field name lays at the left of the operator.
     * @param right String which lays at the right of the operator.
     */
    public Equals(String left, String right) {
        super(left, OPERATOR, right);
    }

    /**
     * Creates a new instance of this class.
     * @param left String which lays at the left of the operator.
     * @param right String which lays at the right of the operator.
     */
    public Equals(ExpressionAPI left, ExpressionAPI right) {
        super(left, OPERATOR, right);
    }
}
