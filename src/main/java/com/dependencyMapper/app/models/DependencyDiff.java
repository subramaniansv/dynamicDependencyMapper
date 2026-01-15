package com.dependencyMapper.app.models;

import java.util.List;

public class DependencyDiff {
	
//	class going to produced dependendcy analyser 
	private String tenantId;
	
	private long fromTime;
	private long toTime;
	
	List<String>addedEdges ;
	List <String> removedEdges ;
	List<String> changedEdges ;
	public String getTenantId() {
		return tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}
	public long getFromTime() {
		return fromTime;
	}
	public void setFromTime(long fromTime) {
		this.fromTime = fromTime;
	}
	public long getToTime() {
		return toTime;
	}
	public void setToTime(long toTime) {
		this.toTime = toTime;
	}
	public List<String> getAddedEdges() {
		return addedEdges;
	}
	public void setAddedEdges(List<String> addedEdges) {
		this.addedEdges = addedEdges;
	}
	public List<String> getRemovedEdges() {
		return removedEdges;
	}
	public void setRemovedEdges(List<String> removedEdges) {
		this.removedEdges = removedEdges;
	}
	public List<String> getChangedEdges() {
		return changedEdges;
	}
	public void setChangedEdges(List<String> changedEdges) {
		this.changedEdges = changedEdges;
	}
	
	
}
