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
package org.byteliberi.easydriver.impl;

import java.sql.SQLException;
import java.util.List;
import org.byteliberi.easydriver.TableField;

/**
 * This interface is implemented by the query which 
 * can return some value object, such as select, union etc...
 * 
 * @author Paolo Proni
 * @version 1.0
 * @since 1.0
 *
 * @param <T> Class of the value objects that are created by this class.
 */
public interface ReadQueryAPI<T> {

    /**
     * Getter of the fields which are part of the <code>SELECT</code> query.
     * @return Fields that appear in the select part of the query.
     */
    public TableField<?>[] getSelectFields();

    /**     
     * Get a single record, obtained by executing the query.
     * @return Single Value Object or null if no rows have been found.
     * @throws SQLException A problem occurred with the query or the database.
     */
    public T getSingleResult() throws SQLException;

    /**
     * Get a list of records, obtained by executing the query.
     * @return List of Value Object or an emtpy list if no rows have been found.
     * @throws SQLException A problem occurred with the query or the database.
     */
    public List<T> getResultList() throws SQLException;

    /**
     * Get a single record, obtained by executing the query, then closes
     * the prepared statement.
     * @return Single Value Object or null if no rows have been found.
     * @throws SQLException A problem occurred with the query or the database.
     */
    public T getSingleResultAndClose() throws SQLException;

    /**
     * Get a list of records, obtained by executing the query, then closes
     * the prepared statement.
     * @return List of Value Object or an emtpy list if no rows have been found.
     * @throws SQLException A problem occurred with the query or the database.
     */
    public List<T> getResultAndClose() throws SQLException;
}
