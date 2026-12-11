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
package org.byteliberi.easydriver;

import java.util.List;

/**
 * An <code>Expression</code> is part of a <code>Where</code> clause,
 * it could be a logical or mathematical expression, such as a = ? or b = ?.
 *  
 * @author Paolo Proni
 * @since 1.0
 * @version 1.0
 */
public interface ExpressionAPI {
    /**
     * Creates the query string part which matches this expression.
     * @return part which can be inserted in a query string.
     */
    public String createString();

    /**
     * Get the parameter list.
     * @return Parameter list.
     */
    public List<TableField<?>> getParameters();
}
