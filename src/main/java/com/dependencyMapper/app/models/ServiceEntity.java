package com.dependencyMapper.app.models;

public class ServiceEntity {

	private	String tenantId ;  //main org id
	private String serviceId ; //service id unique for each services
	private String serviceName; //service name detect from envoy
	private String nameSpace; //service given by user 
	private String version; //service's version
	private String runtime; //py,java , go run time in which this is running
	private String environment; //production or development
	private long firstSeen; //first time service get active
	private long lastSeen; // last time service get used
	
	public String getTenantId() {
		return tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}
	public String getServiceId() {
		return serviceId;
	}
	public void setServiceId(String serviceIdString) {
		this.serviceId = serviceIdString;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getNameSpace() {
		return nameSpace;
	}
	public void setNameSpace(String nameSpace) {
		this.nameSpace = nameSpace;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	public String getruntime() {
		return runtime;
	}
	public void setruntime(String runtime) {
		this.runtime = runtime;
	}
	public String getEnvironment() {
		return environment;
	}
	public void setEnvironment(String environment) {
		this.environment = environment;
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
