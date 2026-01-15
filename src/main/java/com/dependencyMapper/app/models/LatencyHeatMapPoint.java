package com.dependencyMapper.app.models;

public class LatencyHeatMapPoint {
	
//	class to hold each point of latency map
  private  String tenantId;

  private  String edgeId;
  private  long timestamp;

  private  double latency;

public String getTenantId() {
	return tenantId;
}

public void setTenantId(String tenantId) {
	this.tenantId = tenantId;
}

public String getEdgeId() {
	return edgeId;
}

public void setEdgeId(String edgeId) {
	this.edgeId = edgeId;
}

public long getTimestamp() {
	return timestamp;
}

public void setTimestamp(long timestamp) {
	this.timestamp = timestamp;
}

public double getLatency() {
	return latency;
}

public void setLatency(double latency) {
	this.latency = latency;
}
  
  
  
}
