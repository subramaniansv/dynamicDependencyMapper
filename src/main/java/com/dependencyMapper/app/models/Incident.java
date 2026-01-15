package com.dependencyMapper.app.models;

public class Incident {
   private String incidentId;
   private String tenantId;

   private String type;     // LATENCY, ERROR, DEP_CHANGE
   private String entityId; // serviceId or edgeId

   private long startTime;
   private long detectedAt;

   private String severity;
   private String description;

   private boolean active;

public String getIncidentId() {
	return incidentId;
}

public void setIncidentId(String incidentId) {
	this.incidentId = incidentId;
}

public String getTenantId() {
	return tenantId;
}

public void setTenantId(String tenantId) {
	this.tenantId = tenantId;
}

public String getType() {
	return type;
}

public void setType(String type) {
	this.type = type;
}

public String getEntityId() {
	return entityId;
}

public void setEntityId(String entityId) {
	this.entityId = entityId;
}

public long getStartTime() {
	return startTime;
}

public void setStartTime(long startTime) {
	this.startTime = startTime;
}

public long getDetectedAt() {
	return detectedAt;
}

public void setDetectedAt(long detectedAt) {
	this.detectedAt = detectedAt;
}

public String getSeverity() {
	return severity;
}

public void setSeverity(String severity) {
	this.severity = severity;
}

public String getDescription() {
	return description;
}

public void setDescription(String description) {
	this.description = description;
}

public boolean isActive() {
	return active;
}

public void setActive(boolean active) {
	this.active = active;
}
   
   
   
}
