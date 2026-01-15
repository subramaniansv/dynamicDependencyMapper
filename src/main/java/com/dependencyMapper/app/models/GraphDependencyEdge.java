package com.dependencyMapper.app.models;

public class GraphDependencyEdge {
	private String tenantId;
	private String edgeId;

	private String srcServiceId;
	private String dstServiceId;

	private long firstSeen;
	private long lastSeen;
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
	public long getFirstSeen() {
		return firstSeen;
	}
	public void setFirstSeen(long firstSeen) {
		this.firstSeen = firstSeen;
	}
	public long getLastSeen() {
		return lastSeen;
	}
	public void setLastSeen(long lastSeen) {
		this.lastSeen = lastSeen;
	}
	 
	 
}
