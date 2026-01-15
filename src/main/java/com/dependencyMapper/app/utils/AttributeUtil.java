package com.dependencyMapper.app.utils;

import org.json.JSONArray;
import org.json.JSONObject;

public class AttributeUtil {

    private AttributeUtil() {}

    // Get attribute value as String
    public static String get(JSONArray attributes, String key) {
        if (attributes == null) return null;

        for (int i = 0; i < attributes.length(); i++) {
            JSONObject attr = attributes.getJSONObject(i);
            if (key.equals(attr.getString("key"))) {
                return extractValue(attr.getJSONObject("value"));
            }
        }
        return null;
    }

    // First non-null value from multiple keys
    public static String first(JSONArray attributes, String... keys) {
        for (String key : keys) {
            String val = get(attributes, key);
            if (val != null) return val;
        }
        return null;
    }

    // Check existence
    public static boolean has(JSONArray attributes, String key) {
        return get(attributes, key) != null;
    }

    // Extract OTEL value type safely
    private static String extractValue(JSONObject valueObj) {

        if (valueObj.has("stringValue"))
            return valueObj.getString("stringValue");

        if (valueObj.has("intValue"))
            return String.valueOf(valueObj.getLong("intValue"));

        if (valueObj.has("boolValue"))
            return String.valueOf(valueObj.getBoolean("boolValue"));

        if (valueObj.has("doubleValue"))
            return String.valueOf(valueObj.getDouble("doubleValue"));

        return null;
    }
}
