package com.example.myapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * 配置密码编码器
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 配置内存用户
     */
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }

    /**
     * 配置安全过滤器链
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 禁用CSRF保护（仅用于测试，生产环境需要开启）
            .csrf(csrf -> csrf.disable())
            
            // 配置授权规则
            .authorizeHttpRequests(authz -> authz
                // 登录页面不需要认证
                .requestMatchers("/login").permitAll()
                // 静态资源不需要认证（可选）
                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                // 其他所有请求都需要认证
                .anyRequest().authenticated()
            )
            
            // 配置表单登录
            .formLogin(form -> form
                // 设置登录页面URL
                .loginPage("/login")
                // 设置登录处理URL
                .loginProcessingUrl("/login")
                // 设置默认成功URL
                .defaultSuccessUrl("/", true)
                // 设置登录失败URL
                .failureUrl("/login?error=true")
                // 设置用户名参数名
                .usernameParameter("username")
                // 设置密码参数名
                .passwordParameter("password")
                // 允许所有人访问登录页面
                .permitAll()
            )
            
            // 配置登出
            .logout(logout -> logout
                // 设置登出URL
                .logoutUrl("/logout")
                // 设置登出成功URL
                .logoutSuccessUrl("/login?logout=true")
                // 设置登出后清除会话
                .invalidateHttpSession(true)
                // 设置登出后清除认证信息
                .clearAuthentication(true)
                // 设置登出后删除cookies
                .deleteCookies("JSESSIONID")
                // 允许所有人访问登出功能
                .permitAll()
            )
            
            // 配置会话管理
            .sessionManagement(session -> session
                // 设置最大会话数
                .maximumSessions(1)
                // 设置会话超时时间（秒）
                .maxSessionsPreventsLogin(false)
            );

        return http.build();
    }
}
