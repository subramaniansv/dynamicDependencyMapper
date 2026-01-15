package com.dependencyMapper.app.models;

public class EdgeSnapshot {
	
//	output class getting from window aggregator store in ts db 
	
	private String tenantid ;
	private String edgeId;
	private String windowId;
	
	private long windowStart;
	private long windowEnd;
	
	private long requestCount;
	private long errorCount;
	
	private double p50Latency;
	private double p90Latency;
	private double p99Latency;
	private double avgLatency;
	
	private boolean hasAnomaly;

	public String getTenantid() {
		return tenantid;
	}

	public void setTenantid(String tenantid) {
		this.tenantid = tenantid;
	}

	public String getEdgeId() {
		return edgeId;
	}

	public void setEdgeId(String edgeId) {
		this.edgeId = edgeId;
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

	public double getP50Latency() {
		return p50Latency;
	}

	public void setP50Latency(double p50Latency) {
		this.p50Latency = p50Latency;
	}

	public double getP90Latency() {
		return p90Latency;
	}

	public void setP90Latency(double p90Latency) {
		this.p90Latency = p90Latency;
	}

	public double getP99Latency() {
		return p99Latency;
	}

	public void setP99Latency(double p99Latency) {
		this.p99Latency = p99Latency;
	}

	public double getAvgLatency() {
		return avgLatency;
	}

	public void setAvgLatency(double avgLatency) {
		this.avgLatency = avgLatency;
	}

	public boolean isHasAnomaly() {
		return hasAnomaly;
	}

	public void setHasAnomaly(boolean hasAnomaly) {
		this.hasAnomaly = hasAnomaly;
	}
}
