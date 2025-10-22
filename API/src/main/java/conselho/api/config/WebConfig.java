package conselho.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * Configura o CORS (Cross-Origin Resource Sharing) para a aplicação.
     *
     * Este método define as permissões de CORS para permitir que o front-end, que está sendo executado
     * em "http://localhost:3000", faça requisições para a API backend. Ele configura quais métodos HTTP,
     * cabeçalhos e origens são permitidos para acessar os recursos da API. Além disso, habilita o suporte
     * para credenciais, permitindo que cookies e cabeçalhos de autenticação sejam enviados junto com as requisições.
     *
     * @param registry O {@link CorsRegistry} que permite configurar as regras de CORS.
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}
