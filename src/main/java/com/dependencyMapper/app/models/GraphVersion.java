package com.dependencyMapper.app.models;

public class GraphVersion {
// class to store version of the graph hostory

	private  String tenantId;
   private String versionId;

   private long timestamp;
   public String getTenantId() {
		return tenantId;
	}

	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}
   
}
