package com.dependencyMapper.app.models;

public class ServiceSnapshot {
//	data produced from service aggregator used for storing details about service
	
    String tenantId;
    String serviceId;
    String windowId;

    long windowStart;
    long windowEnd;

    long requestCount;
    long errorCount;

    double avgLatency;

	public String getTenantId() {
		return tenantId;
	}

	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	public String getWindowId() {
		return windowId;
	}

	public void setWindowId(String windowId) {
		this.windowId = windowId;
	}

	public long getWindowStart() {
		return windowStart;
	}

	public void setWindowStart(long windowStart) {
		this.windowStart = windowStart;
	}

	public long getWindowEnd() {
		return windowEnd;
	}

	public void setWindowEnd(long windowEnd) {
		this.windowEnd = windowEnd;
	}

	public long getRequestCount() {
		return requestCount;
	}

	public void setRequestCount(long requestCount) {
		this.requestCount = requestCount;
	}

	public long getErrorCount() {
		return errorCount;
	}

	public void setErrorCount(long errorCount) {
		this.errorCount = errorCount;
	}

	public double getAvgLatency() {
		return avgLatency;
	}

	public void setAvgLatency(double avgLatency) {
		this.avgLatency = avgLatency;
	}
    
    
}
