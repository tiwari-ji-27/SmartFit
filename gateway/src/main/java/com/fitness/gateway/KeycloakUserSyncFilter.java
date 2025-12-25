//package com.fitness.gateway;
//
//import com.fitness.gateway.user.RegisterRequest;
//import com.fitness.gateway.user.UserService;
//import com.nimbusds.jwt.JWTClaimsSet;
//import com.nimbusds.jwt.SignedJWT;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.server.WebFilter;
//import org.springframework.web.server.WebFilterChain;
//import reactor.core.publisher.Mono;
//
//@Component
//@Slf4j
//@RequiredArgsConstructor
//public class KeycloakUserSyncFilter implements WebFilter {
//    private final UserService userService;
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//        String token = exchange.getRequest().getHeaders().getFirst("Authorization");
//        String userId = exchange.getRequest().getHeaders().getFirst("X-User-ID");
//        RegisterRequest registerRequest = getUserDetails(token);
//
//        if (userId == null) {
//            userId = registerRequest.getKeycloakId();
//        }
//
//        if (userId != null && token != null){
//            String finalUserId = userId;
//            return userService.validateUser(userId)
//                    .flatMap(exist -> {
//                        if (!exist) {
//                            // Register User
//
//                            if (registerRequest != null) {
//                                return userService.registerUser(registerRequest)
//                                        .then(Mono.empty());
//                            } else {
//                                return Mono.empty();
//                            }
//                        } else {
//                            log.info("User already exist, Skipping sync.");
//                            return Mono.empty();
//                        }
//                    })
//                    .then(Mono.defer(() -> {
//                        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
//                                .header("X-User-ID", finalUserId)
//                                .build();
//                        return chain.filter(exchange.mutate().request(mutatedRequest).build());
//                    }));
//        }
//        return chain.filter(exchange);
//    }
//
//    private RegisterRequest getUserDetails(String token) {
//        try {
//            String tokenWithoutBearer = token.replace("Bearer ", "").trim();
//            SignedJWT signedJWT = SignedJWT.parse(tokenWithoutBearer);
//            JWTClaimsSet claims = signedJWT.getJWTClaimsSet();
//
//            RegisterRequest registerRequest = new RegisterRequest();
//            registerRequest.setEmail(claims.getStringClaim("email"));
//            registerRequest.setKeycloakId(claims.getStringClaim("sub"));
//            registerRequest.setPassword("dummy@123123");
//            registerRequest.setFirstName(claims.getStringClaim("given_name"));
//            registerRequest.setLastName(claims.getStringClaim("family_name"));
//            return registerRequest;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//}


//package com.fitness.gateway;
//
//import com.fitness.gateway.user.RegisterRequest;
//import com.fitness.gateway.user.UserService;
//import com.nimbusds.jwt.JWTClaimsSet;
//import com.nimbusds.jwt.SignedJWT;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.server.WebFilter;
//import org.springframework.web.server.WebFilterChain;
//import reactor.core.publisher.Mono;
//
//@Component
//@Slf4j
//@RequiredArgsConstructor
//public class KeycloakUserSyncFilter implements WebFilter {
//    private final UserService userService;
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//        String token = exchange.getRequest().getHeaders().getFirst("Authorization");
//        RegisterRequest registerRequest = getUserDetails(token);
//
//        // 1. Determine the initial userId
//        String tempUserId = exchange.getRequest().getHeaders().getFirst("X-User-ID");
//
//        if (tempUserId == null && registerRequest != null) {
//            tempUserId = registerRequest.getKeycloakId();
//        }
//
//        // 2. Fix the error: Create a FINAL variable for use in the lambda
//        final String finalUserId = tempUserId;
//
//        if (finalUserId != null && token != null) {
//            return userService.validateUser(finalUserId)
//                    .flatMap(exist -> {
//                        if (!exist && registerRequest != null) {
//                            return userService.registerUser(registerRequest)
//                                    .onErrorResume(e -> {
//                                        log.error("User registration failed: {}", e.getMessage());
//                                        return Mono.empty();
//                                    })
//                                    .then(Mono.empty());
//                        }
//                        return Mono.empty();
//                    })
//                    .then(Mono.defer(() -> {
//                        // Using finalUserId here is now safe
//                        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
//                                .header("X-User-ID", finalUserId)
//                                .build();
//                        return chain.filter(exchange.mutate().request(mutatedRequest).build());
//                    }));
//        }
//
//        return chain.filter(exchange);
//    }
//
//    private RegisterRequest getUserDetails(String token) {
//        try {
//            String tokenWithoutBearer = token.replace("Bearer ", "").trim();
//            SignedJWT signedJWT = SignedJWT.parse(tokenWithoutBearer);
//            JWTClaimsSet claims = signedJWT.getJWTClaimsSet();
//
//            RegisterRequest registerRequest = new RegisterRequest();
//            registerRequest.setEmail(claims.getStringClaim("email"));
//            registerRequest.setKeycloakId(claims.getStringClaim("sub"));
//            registerRequest.setPassword("dummy@123123");
//            registerRequest.setFirstName(claims.getStringClaim("given_name"));
//            registerRequest.setLastName(claims.getStringClaim("family_name"));
//            return registerRequest;
//        } catch (Exception e) {
//            log.error("Token parsing failed: {}", e.getMessage());
//            return null;
//        }
//    }
//}


package com.fitness.gateway;

import com.fitness.gateway.user.RegisterRequest;
import com.fitness.gateway.user.UserService;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
@Slf4j
@RequiredArgsConstructor
public class KeycloakUserSyncFilter implements WebFilter {
    private final UserService userService;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String token = exchange.getRequest().getHeaders().getFirst("Authorization");

        // Skip filter if no valid token is present
        if (token == null || !token.startsWith("Bearer ")) {
            return chain.filter(exchange);
        }

        RegisterRequest registerRequest = getUserDetails(token);
        String headerUserId = exchange.getRequest().getHeaders().getFirst("X-User-ID");

        // Logic to determine the ID to use
        String determinedId = headerUserId;
        if (determinedId == null && registerRequest != null) {
            determinedId = registerRequest.getKeycloakId();
        }

        // Fix: Assign to an effectively final variable before use in lambda
        final String finalUserId = determinedId;

        if (finalUserId != null) {
            return userService.validateUser(finalUserId)
                    .flatMap(exist -> {
                        if (!exist && registerRequest != null) {
                            log.info("User {} not found, triggering registration sync", finalUserId);
                            return userService.registerUser(registerRequest)
                                    .onErrorResume(e -> {
                                        log.error("Background sync failed for user {}: {}", finalUserId, e.getMessage());
                                        return Mono.empty(); // Continue even if registration sync fails
                                    })
                                    .then(Mono.empty());
                        }
                        return Mono.empty();
                    })
                    .then(Mono.defer(() -> {
                        // Mutate request to ensure X-User-ID is passed to downstream services
                        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                                .header("X-User-ID", finalUserId)
                                .build();
                        return chain.filter(exchange.mutate().request(mutatedRequest).build());
                    }));
        }

        return chain.filter(exchange);
    }

    private RegisterRequest getUserDetails(String token) {
        try {
            String tokenWithoutBearer = token.replace("Bearer ", "").trim();
            SignedJWT signedJWT = SignedJWT.parse(tokenWithoutBearer);
            JWTClaimsSet claims = signedJWT.getJWTClaimsSet();

            RegisterRequest registerRequest = new RegisterRequest();
            registerRequest.setEmail(claims.getStringClaim("email"));
            registerRequest.setKeycloakId(claims.getStringClaim("sub"));
            registerRequest.setPassword("dummy@123123");
            registerRequest.setFirstName(claims.getStringClaim("given_name"));
            registerRequest.setLastName(claims.getStringClaim("family_name"));
            return registerRequest;
        } catch (Exception e) {
            log.error("Failed to parse JWT token: {}", e.getMessage());
            return null;
        }
    }
}