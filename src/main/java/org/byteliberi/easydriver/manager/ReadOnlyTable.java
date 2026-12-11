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

import java.util.List;
import org.byteliberi.easydriver.DataLayerException;

/**
 * A readonly manager can read data, but it cannot not update,insert or delete.
 * @author Paolo Proni
 * 
 * @param K class of the primary key
 * @param T value object of the found records
 */
public interface ReadOnlyTable<K,T> {
    
    /**
     * Finds a record that matches the given key value
     * @return Object which maps to the found record or null if no record matches.
     * @throws DataLayerException A problem occurred with the persistence layer.
     */
    public T findById(K key) throws DataLayerException;
    
    /**
     * Reads all the records of the managed table or view.
     * Watch out as this operation could be slow.
     * @return Objects which map to the found records or empty list if no records
     * have been found.
     * @throws DataLayerException A problem occurred with the persistence layer.
     */
    public List<T> readAll() throws DataLayerException;
    
    /**
     * Reads all the records of the managed table or view and returns only the 
     * portion that starts for the offset index and ends at no more than
     * offset + pageSize index.
     * 
     * @param offset Number of row to skip
     * @param pageSize Max size of the page.
     * @return Objects which map to the found records or empty list if no records
     * have been found.
     * @throws DataLayerException A problem occurred with the persistence layer.
     */
    public List<T> readPage(int offset, int pageSize) throws DataLayerException;       
}
