package com.example.biometrics.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {

	@Value("${app.api-key}")
	private String expectedApiKey;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String apiKey = request.getHeader("X-API-KEY");
		if (request.getRequestURI().startsWith("/swagger") || request.getRequestURI().startsWith("/v3/api-docs")
				|| request.getRequestURI().startsWith("/h2-console")) {
			filterChain.doFilter(request, response);
			return;
		}
		if (expectedApiKey == null || !expectedApiKey.equals(apiKey)) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			response.getWriter().write("{\"error\":\"Unauthorized\",\"message\":\"Missing or invalid X-API-KEY\"}");
			return;
		}
		filterChain.doFilter(request, response);
	}
}
