package conselho.api.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AppConfig {

    /**
     * Cria e configura um bean {@link ModelMapper} para mapeamento de objetos.
     *
     * Este método define um bean do tipo {@link ModelMapper}, que é uma biblioteca
     * utilizada para mapear objetos de um tipo para outro, facilitando a conversão
     * entre diferentes modelos de dados (por exemplo, de entidades para DTOs). O
     * {@link ModelMapper} permite mapear propriedades com o mesmo nome de forma automática,
     * e é útil para simplificar a manipulação de dados em aplicações que lidam com diferentes camadas.
     *
     * @return Um novo objeto {@link ModelMapper} configurado para ser usado em toda a aplicação.
     */
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
