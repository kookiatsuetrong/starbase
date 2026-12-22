/**
 * Translation.java
 * 
 */

package star.web;

import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;

public class Translation {
	
	public static String defaultLanguage = "en-us";
	
	static ArrayList<Language> languages = new ArrayList<>();
	
	public static ArrayList<Language>
	listLanguages() { return languages; }
	
	public static HashMap<String, HashMap<String, String>>
	refreshTranslation() {
		
		HashMap<String, HashMap<String, String>> map = new HashMap<>();
		
		try {
			var sql = " select * from translations ";
			var cn = Storage.getConnection();
			var ps = cn.prepareStatement(sql);
			var rs = ps.executeQuery();
			while (rs.next()) {
				String language = rs.getString("language");
				String code     = rs.getString("code");
				String text     = rs.getString("text");
				
				// System.out.println(language + " " + code + " " + text);
				
				HashMap<String,String> m = map.get(language);
				if (m == null) {
					m = new HashMap<>();
					map.put(language, m);
				}
				
				m.put(code, text);
			}
			rs.close(); ps.close(); cn.close();
		} catch (Exception e) { }
		
		return map;
	}
	
	static HashMap<String, HashMap<String, String>> map = new HashMap<>();
	
	public static void
	refresh() {
		Translation.languages.clear();
		
		try {
			var sql = " select * from languages ";
			var cn = Storage.getConnection();
			var ps = cn.prepareStatement(sql);
			var rs = ps.executeQuery();
			while (rs.next()) {
				Language language = new Language();
				language.number   = rs.getLong("number");
				language.name     = rs.getString("name");
				language.alias    = rs.getString("alias");
				Translation.languages.add(language);
			}
			rs.close(); ps.close(); cn.close();
		} catch (Exception e) { }
		
		Translation.languageAlias.clear();
		for (Language lang : Translation.languages) {
			Translation.languageAlias.add(lang.alias);
		}
		
		for (String key : map.keySet()) {
			HashMap<String,String> language = map.get(key);
			language.clear();
		}
		map.clear();
		
		for (Language item : Translation.languages) {
			map.put(item.alias, new HashMap<>() );
		}
		
		map = refreshTranslation();
		
		// Make English be the default language ("en-us")
		var defaultMap = map.get(Translation.defaultLanguage);
		
		for (String language : map.keySet()) {
			var current = map.get(language);
			
			for (String key : defaultMap.keySet()) {
				if (current.containsKey(key)) {
					/*
					System.out.println("Language " + language + 
										" has " + key);
					*/
				}
				if (current.containsKey(key) == false) {
					String value = defaultMap.get(key);
					current.put(key, value);
				}
			}
		}
		
		System.out.println("Translation is ready");

	}
	
	public static HashMap<String, String>
	getTranslation(String alias) {
		HashMap<String, String> language = map.get(alias);
		if (language == null) {
			language = map.get(defaultLanguage);
		}
		return language;
	}
	
	static HashSet<String> languageAlias = new HashSet<>();
	
	public static HashSet<String>
	listLanguageAlias() { return languageAlias; }
	
}
