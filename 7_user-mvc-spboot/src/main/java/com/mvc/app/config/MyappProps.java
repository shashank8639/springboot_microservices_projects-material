package com.mvc.app.config;

import java.time.Duration;
import java.util.List;

import org.hibernate.annotations.Comment;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@ConfigurationProperties(prefix="myapp")
@Getter
@Setter
@Component
public class MyappProps {

	public static class Server {
		private String host;
		private int port;
		public String getHost() {
			return host;
		}
		public void setHost(String host) {
			this.host = host;
		}
		public int getPort() {
			return port;
		}
		public void setPort(int port) {
			this.port = port;
		}
		
	}
	
	public String name;
	public Duration timeout;
	public int retryCount;
	public List<Server> servers;
}
