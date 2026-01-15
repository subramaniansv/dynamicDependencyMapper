package com.dependencyMapper.app.OTELReciever;

import com.dependencyMapper.app.models.NormalizedSpan;
import com.dependencyMapper.app.models.RawTrace;
import com.dependencyMapper.app.utils.AttributeUtil;
import com.dependencyMapper.app.utils.ServiceIdGenerator;

public class NormalizedTraceParser {
	static NormalizedSpan build(RawTrace raw) {
		NormalizedSpan normalizedSpan = new NormalizedSpan();
		
		normalizedSpan.setTenantId( raw.tenantId);
		normalizedSpan.setTraceId(raw.traceId);
		normalizedSpan.setSpanId(raw.spanId);
		normalizedSpan.setLatencyMs((raw.endTimeUnixNano - raw.startTimeUnixNano)/1_000_000 );
		
		normalizedSpan.setDstServiceName(AttributeUtil.first(raw.spanAttributes, "peer.service","http.host","db.name"));
		normalizedSpan.setSrcServiceName(AttributeUtil.get(raw.resourceAttributes, "service.name"));
		normalizedSpan.setMethod(AttributeUtil.get(raw.spanAttributes, "http.method"));
		normalizedSpan.setRoute(AttributeUtil.get(raw.spanAttributes, "http.url"));
		normalizedSpan.setStatuscode(AttributeUtil.get(raw.spanAttributes, "http.status_code"));
		normalizedSpan.setStartTime(raw.startTimeUnixNano);
		normalizedSpan.setEndTime(raw.endTimeUnixNano);
		normalizedSpan.setError(AttributeUtil.has(raw.spanAttributes,"error"));
		normalizedSpan.setDstServiceId(ServiceIdGenerator.idGenerator(normalizedSpan.getTenantId(), normalizedSpan.getDstServiceName()));
		normalizedSpan.setSrcServiceId(ServiceIdGenerator.idGenerator(normalizedSpan.getTenantId(), normalizedSpan.getSrcServiceName()));
			return normalizedSpan;
	}
}
