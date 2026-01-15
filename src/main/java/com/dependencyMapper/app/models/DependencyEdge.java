package com.dependencyMapper.app.models;

public class DependencyEdge {
//	it is going to be store data in graph 
	private String tenantId;
	private String edgeId ;
	private String srcServiceId ;
	private String dstServiceId ;
	private String protocal;
	private boolean isExternal;
	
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
	public String getProtocal() {
		return protocal;
	}
	public void setProtocal(String protocal) {
		this.protocal = protocal;
	}
	public boolean isExternal() {
		return isExternal;
	}
	public void setExternal(boolean isExternal) {
		this.isExternal = isExternal;
	}
}
