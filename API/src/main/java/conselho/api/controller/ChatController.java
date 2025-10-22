package conselho.api.controller;


import conselho.api.model.entity.Mensagem;
import conselho.api.model.entity.SalaChat;
import conselho.api.model.dto.request.MensagemRequestDTO;
import conselho.api.model.dto.request.SalaChatRequestDTO;
import conselho.api.model.dto.response.SalaChatResponseDTO;
import conselho.api.service.ChatService;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
/**
 * Controlador para a criação e envio de mensagens em uma sala de chat.
 */
@Tag(name = "chat", description = "endpoints relacionados ao chat")
@RestController
@RequestMapping("/api/chat")
@AllArgsConstructor
public class ChatController {

    private final ChatService chatService;

    /**
     * Cria uma nova sala de chat.
     * <p>
     * Este endpoint cria uma nova sala de chat com base nos IDs dos usuários fornecidos na solicitação.
     * A sala de chat é gerada no backend, associando os usuários conforme os IDs passados.
     * Após a criação, a resposta contém os dados da sala de chat recém-criada.
     *
     * @param salaChatRequestDTO O objeto de solicitação que contém os IDs dos usuários que serão associados à sala de chat.
     * @return Uma resposta {@link ResponseEntity} contendo a sala de chat criada com sucesso, mapeada para o DTO de resposta.
     * @throws IllegalArgumentException Se algum dos IDs de usuários fornecidos não for válido ou se a criação da sala de chat falhar.
     * @see SalaChatRequestDTO
     * @see SalaChatResponseDTO
     * @see SalaChat
     */
    @Operation(summary = "criar sala de chat", description = "cria  uma sala de chat")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "chat criado com sucesso", content = @Content(schema = @Schema(implementation = SalaChat.class))),
            @ApiResponse(responseCode = "400", description = "Erro na requisição"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })

    @PostMapping("/criar-sala")
    public ResponseEntity<SalaChatResponseDTO> criarSalaChat(@RequestBody SalaChatRequestDTO salaChatRequestDTO) {
        return new ResponseEntity<>(chatService.novaSalaChat(salaChatRequestDTO), HttpStatus.CREATED);
    }

    /**
     * Envia uma mensagem para a sala de chat.
     * <p>
     * Este método recebe uma mensagem de um usuário e a envia para a sala de chat correspondente.
     * A mensagem é processada e transmitida para os destinatários na sala de chat. Caso o envio seja bem-sucedido,
     * uma confirmação de sucesso é retornada.
     *
     * @param mensagemDTO O objeto de solicitação que contém os dados da mensagem a ser enviada, incluindo o conteúdo da mensagem e a sala de destino.
     * @return Uma resposta {@link ResponseEntity} com uma mensagem de sucesso ("Mensagem enviada com sucesso") caso a mensagem seja enviada corretamente.
     * @throws IllegalArgumentException Se os dados da mensagem forem inválidos ou a operação falhar.
     * @see MensagemRequestDTO
     * @see Mensagem
     */
    @Operation(summary = "enviar mensagem", description = "envia uma mensagem ")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Mensagem enviada com sucesso", content = @Content(schema = @Schema(implementation = Mensagem.class))),
            @ApiResponse(responseCode = "400", description = "Erro na requisição"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @MessageMapping("/chat/sendMessage") // /app/chat.sendMessage
    public ResponseEntity<String> sendMessage(MensagemRequestDTO mensagemDTO) {
        return chatService.enviarMensagem(mensagemDTO);

    }

    /**
     * Obtém a sala de chat entre dois usuários, identificados pelos seus e-mails.
     * <p>
     * Este método busca uma sala de chat existente entre dois usuários, ou cria uma nova sala caso não exista.
     * Ele recebe os e-mails dos dois participantes como parâmetros e retorna os detalhes da sala de chat
     * correspondente, incluindo os participantes e as mensagens associadas.
     *
     * @param email1 O e-mail de um dos participantes da sala de chat.
     * @param email2 O e-mail do outro participante da sala de chat.
     * @return Uma resposta {@link ResponseEntity} com os detalhes da sala de chat.
     * O corpo da resposta contém um objeto {@link SalaChatResponseDTO} com as informações da sala de chat.
     * @throws NoSuchElementException Se a sala de chat não puder ser criada ou recuperada com sucesso.
     * @see SalaChatResponseDTO
     * @see SalaChat
     */
    @Operation(summary = "buscar sala", description = "busca e retorna uma sala de chat, se não existir cria uma")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "sala encontrada com sucesso", content = @Content(schema = @Schema(implementation = SalaChat.class))),
            @ApiResponse(responseCode = "400", description = "Erro na requisição"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/historico")
    public ResponseEntity<SalaChatResponseDTO> obterSalaChat(
            @Email @RequestParam @Parameter(description = "email de um dos participantes do chat", required = true, content = @Content(schema = @Schema(implementation = SalaChat.class))) String email1,
            @Email @RequestParam @Parameter(description = "email de um dos participantes do chat", required = true, content = @Content(schema = @Schema(implementation = SalaChat.class))) String email2
    ) {

        return new ResponseEntity<>(chatService.getOuCriarSala(email1, email2), HttpStatus.OK);
    }

    /**
     * Obtém a sala de chat entre dois usuários, identificados pelos seus e-mails.
     *      * <p>
     * Este método busca uma sala de chat existente entre dois usuários.
     * Ele recebe o id da sala de chat retorna os detalhes da sala de chat
     * correspondente, incluindo os participantes e as mensagens associadas.
     *
     * @param id O id da sala de chat
     * @return Uma resposta {@link ResponseEntity} com os detalhes da sala de chat.
     * O corpo da resposta contém um objeto {@link SalaChatResponseDTO} com as informações da sala de chat.
     * @throws NoSuchElementException Se a sala de chat nao puder ser encontrada.
     * @see SalaChatResponseDTO
     * @see SalaChat
     */
    @Operation(summary = "buscar sala", description = "busca e retorna uma sala de chat")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "sala encontrada com sucesso", content = @Content(schema = @Schema(implementation = SalaChat.class))),
            @ApiResponse(responseCode = "400", description = "Erro na requisição"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/buscar/{id}")
    public ResponseEntity<SalaChatResponseDTO> buscarSalaChat(@PathVariable Long id) {
        return new ResponseEntity<>(chatService.getSalaChat(id), HttpStatus.OK);
    }

    /**
     * Obtém todas as salas de chat de um usuário, identificado pelo seu e-mail.
     * Este método busca e retorna todas as salas de chat de um usuário, identificado pelo seu e-mail.
     * Ele recebe o e-mail do usuário como parâmetro e retorna uma lista de todas as salas de chat associadas ao usuário.
     * @param email O e-mail do usuário
     * @return Uma resposta {@link ResponseEntity} com a lista de todas as salas de chat de um usuário.
     * O corpo da resposta contém uma lista de objetos {@link SalaChatResponseDTO} com as informações das salas de chat.
     * @throws NoSuchElementException Se a sala de chat nao puder ser encontrada.
     * @see SalaChatResponseDTO
     * @see SalaChat
     */
    @Operation(summary = "buscar todas as salas de chat", description = "busca e retorna todas as salas de chat pelo email de um dos participantes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "salas encontradas com sucesso", content = @Content(schema = @Schema(implementation = SalaChat.class))),
            @ApiResponse(responseCode = "400", description = "Erro na requisição"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })

    @Deprecated //alterar depois com o security
    @GetMapping("/buscar-salas-por-usuario")
    public ResponseEntity<List<SalaChatResponseDTO>> buscarTodasSalasChat(@RequestParam String email) {
        return new ResponseEntity<>(chatService.getTodasSalasChat(email), HttpStatus.OK);
    }

    /**
     * Deleta uma sala de chat pelo seu id.
     * Este método deleta uma sala de chat pelo seu id.
     * Ele recebe o id da sala de chat como parâmetro e deleta a sala de chat correspondente.
     * @param id O id da sala de chat
     * @return Uma resposta {@link ResponseEntity} com o status {@link HttpStatus#NO_CONTENT}.
     * @throws NoSuchElementException Se a sala de chat nao puder ser encontrada.
     * @see SalaChatResponseDTO
     * @see SalaChat
     */
    @Operation(summary = "deletar sala de chat", description = "deleta uma sala de chat pelo id")

    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "sala deletada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro na requisição"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor"),
    })

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletarSalaChat(@PathVariable Long id) {
        chatService.deleteSalaChatById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

