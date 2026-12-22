/**
 * Public Web Service
 * 
 */

package star.web;

import java.util.TreeMap;
import java.util.ArrayList;
import java.util.HashMap;
import web.framework.Context;

class WebService {
	
	static void 
	refresh() {
		languageBuffer.clear();
		ArrayList<Language> items = Translation.listLanguages();
		for (Language lang : items) {
			TreeMap<String, Object> item = new TreeMap<>();
			item.put("number", lang.number);
			item.put("name",   lang.name);
			item.put("alias",  lang.alias);
			languageBuffer.add(item);
		}
	}
	
	static ArrayList<TreeMap<String,Object>>
		languageBuffer = new ArrayList<>();
	
	// GET /service-list-languages
	static Object
	listLanguages(Context context) {
		TreeMap<String, Object> result = new TreeMap<>();
		result.put("result", "OK");		
		result.put("data", languageBuffer);
		
		return result;
	}
	
	// GET /service-get-user-status
	static Object
	getUserStatus(Context context) {
		String signature = context.getParameter("signature");
		
		String status = Storage.getUserStatus(signature);

		TreeMap<String, Object> result = new TreeMap<>();
		result.put("result", "OK");
		result.put("status", status);
		result.put("signature", signature);
		return result;
	}
	
	// GET /service-translate
	static Object
	translate(Context context) {
		String code = context.getParameter("code");
		String language = context.getParameter("language");

		TreeMap<String, Object> result = new TreeMap<>();
		result.put("result",   "OK");
		result.put("code",     code);
		result.put("language", language);
		result.put("text", "");
		
		HashMap<String, String> list = Translation.map.get(language);
		if (list == null) return result;
		String text = list.get(code);
		if (text == null) text = "";
		result.put("text", text);
		
		System.out.println(result);
		
		return result;
	}
	
}
