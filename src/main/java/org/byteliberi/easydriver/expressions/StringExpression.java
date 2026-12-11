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
package org.byteliberi.easydriver.expressions;

import java.util.Collections;
import java.util.List;
import org.byteliberi.easydriver.ExpressionAPI;
import org.byteliberi.easydriver.TableField;

/**
 * This is a simple wrapper for a String which is in the
 * query <p>where</p> part of a query.
 * 
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public class StringExpression implements ExpressionAPI { 
    private String exp = "";
    
    public StringExpression(final String exp) {
        this.exp = exp;
    }   

    @Override
    public String createString() {
        return this.exp;
    }

    @Override
    public List<TableField<?>> getParameters() {
        return Collections.<TableField<?>>emptyList();
    }    
}
