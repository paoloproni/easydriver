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
package org.byteliberi.easydriver;

import java.sql.SQLException;

/**
 * This exception is risen when a problem with the database, or to the query
 * or generally to the application layer has happened
 *
 * @author Paolo Proni
 * @version 1.0
 * @author 1.0
 */
public class DataLayerException extends Exception {
	private static final long serialVersionUID = 3986345522569235022L;

	/**
	 * Empty constructor
	 */
	public DataLayerException() {
		super();
	}

	/**
	 * Creates a new instance of this class for the passed message
	 * @param msg Message describing what has happened
	 */
	public DataLayerException(String msg) {
		super(msg);
	}

	/**
	 * Creates a new instance of this class for the passed exception
	 * @param ex Included exception
	 */
	public DataLayerException(SQLException ex) {
		super(ex);
	}
}

