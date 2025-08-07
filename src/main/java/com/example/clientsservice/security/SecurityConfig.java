package com.example.clientsservice.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import static com.example.clientsservice.models.User.Role.ADMIN;
import static com.example.clientsservice.models.User.Role.USER;

@Configuration
public class SecurityConfig {
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //@Bean
    public InMemoryUserDetailsManager inMemory(BCryptPasswordEncoder encoder) { // важен возращаемый тип, авторизация из памяти

        return new InMemoryUserDetailsManager( //набор юзеров
                User.builder()
                        .passwordEncoder(encoder::encode)
                        .username("u")
                        .password("u")
                        .roles(USER.name()) //имя enum
                        .build(),
                User.builder()
                        .passwordEncoder(encoder::encode)
                        .username("a")
                        .password("a")
                        .roles(ADMIN.name()) //имя enum
                        .build()
        );
    }

    @Bean
    public AuthenticationManager authManager(
       HttpSecurity security, //обект настроек http бесозопасности
       BCryptPasswordEncoder encoder,
       UserDetailsService userDetailsService //сервис, получать юзера из какого источника
    ) throws Exception{
        System.err.println("authManager start");
        return security
                .getSharedObject(AuthenticationManagerBuilder.class)//какой AuthenticationManagerбилдер будет использовать обект http
                .userDetailsService(userDetailsService) //npl, передаем в обект настроек
                .passwordEncoder(encoder)
                .and() //заканчивает блок
                .build();
    }//передаем user в security
    //разришить определенные страницы, запросы
    public WebSecurityCustomizer securityCustomizer(){
        return customizer ->
            customizer.debug(false) //выводить в консоль при переходе на страничку
                    .ignoring() //игноривать безопасность какие-то настройки
                    //.anyRequest() ;//  после игнор, выключим безопасность
                    .antMatchers("/css/**") //разрешаем доступ к файла и всем вложиним каталогам, раз. стили
                    .antMatchers("/")//разрешить доступ к страница, разрешаем, позволяет указать адрес, ресурсов
                    .mvcMatchers(HttpMethod.POST, "/registration"); // указаывает на метод
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity security) throws Exception{
        security
                //.csrf().disable() /*- отключить токен*/
                .authorizeRequests()
                .antMatchers(
                        "/error",
                        "/registration"
                )//filter
                .permitAll() //любой доступ
                .antMatchers(
                        "/clients"
                )
                .authenticated() //доступ к клиентам только к аунтиф. польз.
                .antMatchers("/users",
                        "/userUpdate"
                )
               /* .hasAnyAuthority( //по логике могут заходить только админы
                        ADMIN.name()
                )*/
                .hasAuthority( //по логике могут заходить только админы
                        ADMIN.name()
                )
               /* .mvcMatchers(
                       HttpMethod.POST, "/rest/addClientForm"
                )
                .authenticated()*/
                .and()//новый раздел(конец блока)
                .formLogin() //описание формы авторизации
                .loginPage(
                        "/authorization"//страница входа
                )
                .and()
                .logout()
               /* .logoutUrl(
                        "j_spring_security_logout" //стандартная страница спринг
                )*/
                .logoutSuccessUrl(
                        "/authorization"
                ); //адрес при успешном выходе
        return security.build();
    }
}
