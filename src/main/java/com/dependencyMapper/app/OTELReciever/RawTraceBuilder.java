package com.dependencyMapper.app.OTELReciever;

import org.json.JSONObject;

import com.dependencyMapper.app.models.RawTrace;

public class RawTraceBuilder {
	static RawTrace build(String tenantId , JSONObject resource,JSONObject span ) {
		RawTrace rawTrace = new RawTrace();
		rawTrace.tenantId = tenantId;
		rawTrace.traceId = span.getString("traceID");
		rawTrace.spanId = span.getString("spanId");
		rawTrace.parentSpanId =span.optString("parentSpanId",null);
		rawTrace.startTimeUnixNano = span.getLong("startTimeUnixNano");
		rawTrace.endTimeUnixNano = span.getLong("endTimeUnixNano");
		rawTrace.operationName = span.getString("name");
		
		rawTrace.spanAttributes = span.getJSONArray("attributes");
		rawTrace.resourceAttributes = resource.getJSONArray("attributes");
		return rawTrace;
	}
}
