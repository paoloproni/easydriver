/*
 * EasyDriver is a library that let a programmer build queries easier
 * than using plain JDBC.
 * Copyright (C) 2012 Paolo Proni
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
package org.byteliberi.easydriver.postgresql;

import org.byteliberi.easydriver.CustomOperators;
import org.byteliberi.easydriver.ExpressionAPI;
import org.byteliberi.easydriver.expressions.StringExpression;

/**
 * Here are the custom operators for PostgreSQL
 * @author Paolo Proni
 */
public class CustomPGOperators implements CustomOperators {

    /**
     * Returns a case insensitive like operator.
     * @return the <p>ilike</p> operator
     */
    @Override
    public ExpressionAPI iLike() {
        return new StringExpression(" ilike ");
    }
    
    /**
     * Returns an operator that matches the similar strings,
     * as defined in the optional pg_trgm contrib package.
     * @return The %
     */
    @Override
    public ExpressionAPI similar() {
        return new StringExpression(" % ");
    }
}
