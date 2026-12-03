package com.networkinventorytask.nisfrontend.controller;

import com.networkinventorytask.nisfrontend.Service.BackEndApi;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

@Controller
public class AuthController {

    private final BackEndApi backendApiClient;
    private final SecurityContextRepository securityContextRepository;

    public AuthController(
            BackEndApi backendApiClient,
            SecurityContextRepository securityContextRepository) {

        this.backendApiClient = backendApiClient;
        this.securityContextRepository = securityContextRepository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/sites";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String authenticate(
            @RequestParam String username,
            @RequestParam String password,
            HttpServletRequest request,
            HttpServletResponse response,
            Model model) {

        try {

            backendApiClient.authenticate(username, password);

            HttpSession session = request.getSession(true);

            session.setAttribute("BACKEND_USERNAME", username);
            session.setAttribute("BACKEND_PASSWORD", password);

            // Create frontend authentication.
            UsernamePasswordAuthenticationToken authentication =
                    UsernamePasswordAuthenticationToken.authenticated(
                            username,
                            null,
                            AuthorityUtils.NO_AUTHORITIES
                    );

            SecurityContext context =
                    SecurityContextHolder.createEmptyContext();

            context.setAuthentication(authentication);
            SecurityContextHolder.setContext(context);

            securityContextRepository.saveContext(
                    context, request, response);

            return "redirect:/sites";

        } catch (HttpClientErrorException.Unauthorized ex) {

            SecurityContextHolder.clearContext();
            model.addAttribute("error", "Invalid username or password.");

            return "login";

        } catch (HttpClientErrorException ex) {

            SecurityContextHolder.clearContext();
            model.addAttribute(
                    "error",
                    "Backend rejected the authentication request."
            );

            return "login";

        } catch (RestClientException ex) {

            SecurityContextHolder.clearContext();
            model.addAttribute(
                    "error",
                    "Unable to connect to the backend."
            );

            return "login";
        }
    }
}