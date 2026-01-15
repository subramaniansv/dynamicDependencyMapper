package com.dependencyMapper.app.models;

import java.util.Map;

import org.json.JSONArray;

public class RawTrace {
	  public String tenantId;

	  public String traceId;
	  public String spanId;
	  public String parentSpanId;

	  public String serviceName;
	  public String operationName;

	  public long startTimeUnixNano;
	  public long endTimeUnixNano;

	  public JSONArray spanAttributes;
	  public JSONArray resourceAttributes;

	  public  String spanKind;
	  public  String status;

}
