package conselho.api.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.messaging.converter.DefaultContentTypeResolver;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.converter.MessageConverter;
import org.springframework.messaging.handler.invocation.HandlerMethodArgumentResolver;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.security.messaging.context.AuthenticationPrincipalArgumentResolver;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import java.util.List;

import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON;

@Configuration
@EnableWebSocketMessageBroker
@Order(Ordered.HIGHEST_PRECEDENCE + 99)
@RequiredArgsConstructor
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    /**
     * Configura o broker de mensagens para a comunicação WebSocket.
     *
     * Este método define como as mensagens são enviadas e recebidas entre o servidor e os clientes utilizando WebSockets.
     * Ele configura os prefixos de destino para a comunicação entre o cliente e o servidor, além de habilitar o broker
     * simples para a comunicação broadcast para vários clientes.
     *
     * - O prefixo "/app" é usado para as mensagens enviadas do cliente para o servidor.
     * - O prefixo "/topico" é usado para as mensagens enviadas do servidor para os clientes conectados.
     *
     * @param config O {@link MessageBrokerRegistry} que permite configurar os brokers de mensagens.
     */
    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> argumentResolvers) {
        argumentResolvers.add(new AuthenticationPrincipalArgumentResolver());
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic");
        registry.setApplicationDestinationPrefixes("/app");
    }

    /**
     * Registra os endpoints do WebSocket para a aplicação.
     *
     * Este método configura o ponto de conexão WebSocket para os clientes e permite o fallback utilizando SockJS
     * caso o WebSocket não seja suportado pelo cliente. A configuração também restringe os domínios que podem
     * estabelecer conexões, permitindo conexões apenas de "http://localhost:3000" no momento.
     *
     * - O endpoint "/ws" é onde os clientes irão se conectar via WebSocket.
     * - O fallback com SockJS garante que, caso o WebSocket não seja compatível com o cliente, uma conexão HTTP alternativa
     * será usada.
     *
     * @param registry O {@link StompEndpointRegistry} que permite registrar os endpoints do WebSocket.
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOrigins("http://localhost:3000")
                .withSockJS();
    }

    @Override
    public boolean configureMessageConverters(List<MessageConverter> messageConverters) {
        DefaultContentTypeResolver resolver = new DefaultContentTypeResolver();
        resolver.setDefaultMimeType(APPLICATION_JSON);

        MappingJackson2MessageConverter converter = new MappingJackson2MessageConverter();
        converter.setObjectMapper(new ObjectMapper());
        converter.setContentTypeResolver(resolver);

        messageConverters.add(converter);
        return true;
    }
}
