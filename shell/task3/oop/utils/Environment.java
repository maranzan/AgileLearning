/*
 *  Copyright (C) Pr. Olivier Gruber <olivier dot gruber at acm dot org>
 *  
 *  This program is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 3 of the License, or
 *  (at your option) any later version.
 *
 *  This program is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *  along with this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 */
package oop.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Environment {

	public Map<String, String> dico = new HashMap<>();

	/*
	 * List the names of all the known variables.
	 */
	public String[] listNames() {
		Set<String> names = dico.keySet();
		String[] liste = names.toArray(new String[0]);
		return liste;
	}

	/*
	 * Gets the value of the variable with the given name
	 */
	public String get(String name) {
		return dico.get(name);

	}

	/*
	 * Delete the variable with the given name
	 */
	public String del(String name) {
		String temp = dico.get(name);
		dico.remove(name);
		return temp;
	}

	/*
	 * Create or update a variable with the given name with the given value.
	 */
	public void put(String name, String val) {
		dico.putIfAbsent(name, val);
		dico.replace(name, val);
	}
}
