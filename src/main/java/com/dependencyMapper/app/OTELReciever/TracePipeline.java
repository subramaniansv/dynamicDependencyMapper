package com.dependencyMapper.app.OTELReciever;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import com.dependencyMapper.app.models.NormalizedSpan;
import com.dependencyMapper.app.models.RawTrace;
import com.dependencyMapper.app.utils.TenantExtractor;
import com.mysql.cj.xdevapi.JsonArray;

public class TracePipeline {
	
	public static void parse(JSONObject otlpJson){
		JSONArray resourceSpans = otlpJson.getJSONArray("resourceSpans");
		
		
		for(int i =0; i< resourceSpans.length();i++) {
			JSONObject resourceSpan = resourceSpans.getJSONObject(i);
			JSONObject resource = resourceSpan.getJSONObject("resource");
			JSONArray scopeSpans = resourceSpan.getJSONArray("scopeSpans");
			
			String tenantId = TenantExtractor.extract(resource);
			if(tenantId == null) {
				continue ; 
			}
			
			for(int j=0; j<scopeSpans.length();j++) {
				JSONArray spans = scopeSpans
                        .getJSONObject(j)
                        .getJSONArray("spans");
				
				 for (int k = 0; k < spans.length(); k++) {
	                    JSONObject spanJson = spans.getJSONObject(k);

	                    RawTrace raw = RawTraceBuilder.build(
	                            tenantId,
	                            resource,
	                            spanJson
	                    );
	                    
//	                want to write the logic for storing in db    
	                    
	                    NormalizedSpan normalizedSpan = NormalizedTraceParser.build(raw);
				 }
			}
		
		}
	}
}
