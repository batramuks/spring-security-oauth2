package com.batra.controller;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    /**
     * GET /api/public - Public API endpoint
     * @return String message indicating public access
     */
    @GetMapping("/public")
    public String publicApi() {
        return "This is a public API";
    }

    /**
     * GET /api/private - Private API endpoint
     * @param token OAuth2 authentication token
     * @return String message indicating authenticated access
     */
    @GetMapping("/private")
    public String privateApi(OAuth2AuthenticationToken token) {
        return "Authenticated "+token.getPrincipal().getAttribute("email");
    }
}