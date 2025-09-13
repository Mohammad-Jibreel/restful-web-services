package com.in28minutes.restfull_web.restful_web_services.security;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfiguration {

	@Bean
	public DefaultSecurityFilterChain SecurityFilterChain(HttpSecurity http) throws Exception {
	    	http.authorizeHttpRequests().anyRequest().authenticated();
	    	http.httpBasic(withDefaults());
	    	http.csrf().disable();
		return http.build();
	}
}
