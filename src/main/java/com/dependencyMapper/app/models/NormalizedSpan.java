package com.dependencyMapper.app.models;

public class NormalizedSpan {
//	it is goping to be generated from oteldataRecier servlet 
//	inital and most important class
	private String tenantId;
	private String traceId ;
	private String spanId;
	private String parentSpanId;
	private String srcServiceId;
	private String dstServiceId;
	private String srcServiceName;
	private String dstServiceName;
	

	private String method;
	private String route;
	private String statuscode;
	
	private long startTime;
	private long endTime;
	private long latencyMs;
	
	private boolean error;

	public String getTenantId() {
		return tenantId;
	}

	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}
	public String getSrcServiceName() {
		return srcServiceName;
	}

	public void setSrcServiceName(String srcServiceName) {
		this.srcServiceName = srcServiceName;
	}

	public String getDstServiceName() {
		return dstServiceName;
	}

	public void setDstServiceName(String dstServiceName) {
		this.dstServiceName = dstServiceName;
	}
	public String getTraceId() {
		return traceId;
	}

	public void setTraceId(String traceId) {
		this.traceId = traceId;
	}

	public String getSpanId() {
		return spanId;
	}

	public void setSpanId(String spanId) {
		this.spanId = spanId;
	}

	public String getParentSpanId() {
		return parentSpanId;
	}

	public void setParentSpanId(String parentSpanId) {
		this.parentSpanId = parentSpanId;
	}

	public String getSrcServiceId() {
		return srcServiceId;
	}

	public void setSrcServiceId(String srcServiceId) {
		this.srcServiceId = srcServiceId;
	}

	public String getDstServiceId() {
		return dstServiceId;
	}

	public void setDstServiceId(String dstServiceId) {
		this.dstServiceId = dstServiceId;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public String getRoute() {
		return route;
	}

	public void setRoute(String route) {
		this.route = route;
	}

	public String getStatuscode() {
		return statuscode;
	}

	public void setStatuscode(String statuscode) {
		this.statuscode = statuscode;
	}

	public long getStartTime() {
		return startTime;
	}

	public void setStartTime(long startTime) {
		this.startTime = startTime;
	}

	public long getEndTime() {
		return endTime;
	}

	public void setEndTime(long endTime) {
		this.endTime = endTime;
	}

	public long getLatencyMs() {
		return latencyMs;
	}

	public void setLatencyMs(long latencyMs) {
		this.latencyMs = latencyMs;
	}

	public boolean isError() {
		return error;
	}

	public void setError(boolean error) {
		this.error = error;
	}
	
	
}
