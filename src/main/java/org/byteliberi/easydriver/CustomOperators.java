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

/**
 * The databases have some proprietary syntax elements, for
 * instance PostgreSQL has the <b>ilike</b> operator.
 * 
 * @author Paolo Proni
 */
public interface CustomOperators {
   
    /**
     * Returns a special <b>like</p> operator which
     * does not make differences between capital and
     * not capital letters.
     * 
     * @return Case insensitive LIKE operator
     */
    public ExpressionAPI iLike();
    
    /**
     * Returns an operator that matches the similar
     * words, by fuzzy logic.
     * @return an operator that finds all the similar
     * occurrencies.
     */
    public ExpressionAPI similar();
}