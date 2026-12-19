
package com.growup.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(new HandlerInterceptor() {

            @Override
            public boolean preHandle(
                    HttpServletRequest request,
                    HttpServletResponse response,
                    Object handler) throws Exception {

                String path = request.getRequestURI();

                if (path.equals("/login")
                        || path.equals("/register")
                        || path.startsWith("/css/")
                        || path.startsWith("/js/")
                        || path.startsWith("/images/")
                        || path.equals("/error")
                        || path.equals("/favicon.ico")) {
                    return true;
                }

                HttpSession session = request.getSession(false);

                if (session == null
                        || session.getAttribute("uid") == null) {

                    response.sendRedirect("/login");
                    return false;
                }

                String role = (String) session.getAttribute("role");

                if (path.startsWith("/admin/")
                        && !"ADMIN".equals(role)) {
                    response.sendRedirect("/client/dashboard");
                    return false;
                }

                if (path.startsWith("/client/")
                        && !"CLIENT".equals(role)) {
                    response.sendRedirect("/admin/dashboard");
                    return false;
                }

                return true;
            }
        });

    }
}
