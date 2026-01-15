package com.dependencyMapper.app.utils;

import org.json.JSONArray;
import org.json.JSONObject;


public class TenantExtractor {
public	static String extract(JSONObject resource) {
		if(!resource.has("attribute")) {
			return null;
		}
		JSONArray attrs = resource.getJSONArray("attributes");
		for(int i =0; i<attrs.length() ; i++ ) {
			JSONObject attr = attrs.getJSONObject(i);
			  if ("tenant.id".equals(attr.getString("key"))) {
	                return attr.getJSONObject("value").getString("stringValue");
	            }
		}
		return null;
	}
}
