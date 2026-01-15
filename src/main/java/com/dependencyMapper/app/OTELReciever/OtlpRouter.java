package com.dependencyMapper.app.OTELReciever;

import org.json.JSONObject;

class OtlpRouter{
	public static void route(JSONObject jsonObj) {
		if(jsonObj.has("resourceSpans")) {
			TracePipeline.parse(jsonObj);
		}
	}
}