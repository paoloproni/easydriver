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
package org.byteliberi.easydriver.manager;

import org.byteliberi.easydriver.DataLayerException;

/**
 * A manager class can read, write, update and delete records in a table or in a
 * updatable view.
 * 
 * @author Paolo Proni
 * 
 * @param K class of the primary key
 * @param T value object of the found records
 */
public interface FullManagedTable<K, T> extends ReadOnlyTable<K, T> {
    
    /**
     * Inserts a new record
     * @param newRecord Object which maps a new record to be inserted
     * @throws DataLayerException A problem occurred with the persistence layer.
     */
    public void insert(T newRecord) throws DataLayerException;
    
    /**
     * Delete an existing record
     * @param key Primary key value of an existing record.
     * @throws DataLayerException A problem occurred with the persistence layer.
     */
    public void delete(K key) throws DataLayerException;
    
    /**
     * Update and existing record with the values of the passed object.
     * @param key Primary key value of the existing record.
     * @param record New values of a record to be updated
     * @throws DataLayerException A problem occurred with the persistence layer.
     */
    public void update(K key, T record) throws DataLayerException;
}
