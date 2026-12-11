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
package org.byteliberi.easydriver.generator;

import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;

/**
 * This interface is implemented by the class or enum generators
 * @author Paolo Proni
 */
public interface GenerationAPI {
	public final static String OBJECT_MODEL = "ObjectModel";
	
	/**
	 * This method generates the class.
	 * @param dirPath Directory where to write the file
	 * @throws UnsupportedEncodingException This platform cannot write UTF-8 file.
	 * @throws FileNotFoundException A problem occurred with the filesystem while
	 * creating the directories.
	 */	
	public void generate(final String dirPath) throws FileNotFoundException, UnsupportedEncodingException;
}
