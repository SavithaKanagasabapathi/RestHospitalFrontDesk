package com.admassessment.resthospitalfrontdesk.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "hospital")
public class HospitalFrontDeskConfiguration {
	private int port;
	private String host;

	public int getPort() {
		return port;
	}

	public void setPort(int port) {
		this.port = port;
	}

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	@Override
	public String toString() {
		return "HospitalFrontDeskConfiguration [port=" + port + ", host=" + host + ", getPort()=" + getPort()
				+ ", getHost()=" + getHost() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}

	public HospitalFrontDeskConfiguration(int port, String host) {
		super();
		this.port = port;
		this.host = host;
	}

	public HospitalFrontDeskConfiguration() {
		super();
	}
}
