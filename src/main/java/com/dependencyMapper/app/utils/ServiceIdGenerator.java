package com.dependencyMapper.app.utils;

public class ServiceIdGenerator {
	public	static String idGenerator(String tenantId,String serviceName) {
	return tenantId+"::"+serviceName;
}
}
