package com.dependencyMapper.app.models;

public class GraphServiceNode {
// graph db model which links the main service entity model to get data and also it have basic metadata
	
	
   private  String tenantId;
   private  String serviceId;

   private  String serviceName;
   private  String namespace;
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
public String getServiceName() {
	return serviceName;
}
public void setServiceName(String serviceName) {
	this.serviceName = serviceName;
}
public String getNamespace() {
	return namespace;
}
public void setNamespace(String namespace) {
	this.namespace = namespace;
}
   
   
}
