package com.gateway.server.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.context.NoOpServerSecurityContextRepository;

@Configuration
public class SecurityConfig {

	@Bean
	SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) throws Exception {

		return http.authorizeExchange(authz -> {
			authz.pathMatchers("/authorized", "/logout").permitAll()
					.pathMatchers(HttpMethod.GET, "/api/items/**", "/api/products/**", "/api/users/**")
					.hasAnyAuthority("SCOPE_write", "SCOPE_read")
					.anyExchange().authenticated();
		}).csrf(crsf -> crsf.disable()).securityContextRepository(NoOpServerSecurityContextRepository.getInstance())
				.oauth2Login(Customizer.withDefaults()).oauth2Client(Customizer.withDefaults())
				.oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults())).build();
	}
}
