package com.dependencyMapper.app.models;

import java.util.List;

public class BlastRadiusResult {
	
	
//	blast radius result for each services
   private String tenantId;
   private String serviceId;

   private int impactedServiceCount;
   private List<String> impactedServices;

   private int severityScore;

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

public int getImpactedServiceCount() {
	return impactedServiceCount;
}

public void setImpactedServiceCount(int impactedServiceCount) {
	this.impactedServiceCount = impactedServiceCount;
}

public List<String> getImpactedServices() {
	return impactedServices;
}

public void setImpactedServices(List<String> impactedServices) {
	this.impactedServices = impactedServices;
}

public int getSeverityScore() {
	return severityScore;
}

public void setSeverityScore(int severityScore) {
	this.severityScore = severityScore;
}
   
   
   
}
