package br.com.cotiinformatica.configurations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.cotiinformatica.filters.AuthenticationFilter;

@Configuration
public class AuthConfiguration {

	@Value("${jwt.secretkey}")
	private String jwtSecretkey;

	@Bean
	FilterRegistrationBean<AuthenticationFilter> authenticationFilter() {

		// Registrando o filter criado
		FilterRegistrationBean<AuthenticationFilter> registration = new FilterRegistrationBean<>();

		// Configurando a classe filter
		registration.setFilter(new AuthenticationFilter(jwtSecretkey));

		// Configurando os endpoints que serão verificados pelo Filter
		registration.addUrlPatterns("/api/*");

		// retornando o filter
		return registration;
	}

}
