package com.dependencyMapper.app.models;

public class AlertEvent {
//carries incident to the user
	
  private  String tenantId;
  private  String incidentId;

    
  private  String payload;

  private  long sentAt;

public String getTenantId() {
	return tenantId;
}

public void setTenantId(String tenantId) {
	this.tenantId = tenantId;
}

public String getIncidentId() {
	return incidentId;
}

public void setIncidentId(String incidentId) {
	this.incidentId = incidentId;
}

public String getPayload() {
	return payload;
}

public void setPayload(String payload) {
	this.payload = payload;
}

public long getSentAt() {
	return sentAt;
}

public void setSentAt(long sentAt) {
	this.sentAt = sentAt;
}
  
  
}
