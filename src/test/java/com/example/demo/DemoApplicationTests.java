package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class DemoApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void givenNoAuthentication_whenCallingTest_thenUnauthorized(ApplicationContext context) {
		RestTestClient client = RestTestClient.bindToApplicationContext((WebApplicationContext) context)
			.baseUrl("http://localhost:8080/test")
			.build();

		client.get()
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isUnauthorized();
	}

	@Test
	@WithAnonymousUser
	void givenAnonymousUser_whenCallingTest_thenUnauthorized(ApplicationContext context) {
		RestTestClient client = RestTestClient.bindToApplicationContext((WebApplicationContext) context)
			.baseUrl("http://localhost:8080/test")
			.build();

		client.get()
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isUnauthorized();
	}

	@Test
    @WithMockUser(roles = {"ADMIN"})
	void givenAdminRRole_whenCallingTest_thenOk(ApplicationContext context) {
		RestTestClient client = RestTestClient.bindToApplicationContext((WebApplicationContext) context)
			.baseUrl("http://localhost:8080/test")
			.build();

		client.get()
			.accept(MediaType.APPLICATION_JSON)
			.exchange()
			.expectStatus().isOk();
	}
}
