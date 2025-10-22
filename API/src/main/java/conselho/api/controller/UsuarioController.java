package conselho.api.controller;

import conselho.api.model.dto.specification.UsuarioFiltroDTO;
import conselho.api.model.entity.user.Usuario;
import conselho.api.model.entity.user.UsuarioRoles;
import conselho.api.model.dto.request.UsuarioRequestDTO;
import conselho.api.model.dto.response.user.UsuarioResponseDTO;
import conselho.api.model.entity.SalaChat;
import conselho.api.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@AllArgsConstructor
@Tag (name = "Usuário", description = "Operações relacionadas ao usuário")
public class UsuarioController {

    private final UsuarioService service;

    /**
     * Cadastra um novo usuário no sistema.
     *
     * Este método recebe os dados de um usuário a ser criado, processa as informações e retorna o usuário cadastrado.
     * Caso a criação seja bem-sucedida, ele retorna uma resposta com o status HTTP 201 (Created) e os dados do usuário criado.
     *
     * @param usuarioDTO O objeto contendo os dados do usuário a ser criado.
     * @return ResponseEntity com o status HTTP 201 (Created) e os dados do usuário criado.
     */
    @Operation(summary = "Criar usuário", description = "Cria e retorna um novo usuário")
    @ApiResponse(responseCode = "201", description = "Usuário criado com sucesso", content = @Content(schema = @Schema(implementation = Usuario.class)))
    @ApiResponse (responseCode = "400", description = "Erro na requisição")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    @PostMapping("/criar")
    public ResponseEntity<UsuarioResponseDTO> cadastrarUsuario(@RequestBody @Valid UsuarioRequestDTO usuarioDTO) {
        UsuarioResponseDTO response = service.saveUsuario(usuarioDTO);
        return new ResponseEntity<>(response , HttpStatus.CREATED);
    }

    /**
     * Busca um usuário no sistema pelo seu ID.
     *
     * Este endpoint recebe o ID de um usuário, procura no sistema e retorna os dados do usuário encontrado.
     * Caso o usuário seja encontrado, ele retorna uma resposta com o status HTTP 200 (OK) e os dados do usuário.
     * Caso contrário, uma exceção será lançada e o usuário não será encontrado.
     *
     * @param id O ID do usuário a ser buscado.
     * @return ResponseEntity com o status HTTP 200 (OK) e os dados do usuário encontrado.
     */
    @Operation(summary = "Buscar usuário por ID",description = "Retorna os detalhes de um usuário específico com base no ID fornecido.")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado com sucesso", content = @Content(schema = @Schema(implementation = Usuario.class)))
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    @GetMapping("/buscar/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarUsuarioPorId(@PathVariable Long id) {
        UsuarioResponseDTO response = service.getUsuarioById(id);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    /**
     * Busca um usuário no sistema pelo seu e-mail.
     *
     * Este endpoint recebe o e-mail de um usuário, procura no sistema e retorna os dados do usuário encontrado.
     * Caso o usuário seja encontrado, ele retorna uma resposta com o status HTTP 200 (OK) e os dados do usuário.
     * Caso contrário, uma exceção será lançada e o usuário não será encontrado.
     *
     * @param email O e-mail do usuário a ser buscado.
     * @return ResponseEntity com o status HTTP 200 (OK) e os dados do usuário encontrado.
     */
    @Operation(summary = "Buscar usuário por e-mail",description = "Retorna os detalhes de um usuário específico com base no e-mail fornecido.")
    @ApiResponse(responseCode = "200", description = "Usuário encontrado com sucesso", content = @Content(schema = @Schema(implementation = Usuario.class)))
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")

    @GetMapping("/buscar-por-email")
    public ResponseEntity<UsuarioResponseDTO> buscarUsuarioPorEmail(@RequestParam String email) {
        UsuarioResponseDTO response = service.getUsuarioByEmail(email);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    /**
     * Atualiza os dados de um usuário no sistema.
     *
     * Este método recebe o ID do usuário e os novos dados a serem atualizados, realiza a atualização e
     * retorna os dados do usuário atualizado. O status HTTP 200 (OK) será retornado caso a operação seja
     * bem-sucedida.
     *
     * @param id O ID do usuário a ser atualizado.
     * @param usuarioDTO O objeto contendo os novos dados do usuário a ser atualizado.
     * @return ResponseEntity com o status HTTP 200 (OK) e os dados do usuário atualizado.
     */
    @Operation(summary = "Atualizar usuário", description = "Atualiza os dados de um usuário existente com base no ID fornecido.")
    @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso", content = @Content(schema = @Schema(implementation = Usuario.class)))
    @ApiResponse(responseCode = "400", description = "Erro na requisição (dados inválidos)")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<UsuarioResponseDTO> atualizarUsuario(@PathVariable Long id, @RequestBody @Valid UsuarioRequestDTO usuarioDTO) {
        UsuarioResponseDTO response = service.updateById(id, usuarioDTO);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }


    /**
     * Atualiza o e-mail de um usuário no sistema.
     *
     * Este método recebe o e-mail atual do usuário e o novo e-mail, realiza a atualização do e-mail
     * no sistema e retorna os dados do usuário com o e-mail atualizado. O status HTTP 200 (OK) será
     * retornado caso a operação seja bem-sucedida.
     *
     * @param emailAtual O e-mail atual do usuário a ser atualizado.
     * @param novoEmail O novo e-mail a ser atribuído ao usuário.
     * @return ResponseEntity com o status HTTP 200 (OK) e os dados do usuário com o e-mail atualizado.
     */
    // Atualizar email do usuário
    @PatchMapping("/atualizar-email")
    @Operation(summary = "Atualizar e-mail do usuário", description = "Atualiza o e-mail de um usuário existente com base no e-mail atual fornecido.")
    @Tag(name = "Usuário", description = "Operações relacionadas ao usuário")
    @ApiResponse(responseCode = "200", description = "E-mail atualizado com sucesso", content = @Content(schema = @Schema(implementation = Usuario.class)))
    @ApiResponse(responseCode = "400", description = "Erro na requisição (dados inválidos)")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    public ResponseEntity<UsuarioResponseDTO> atualizarEmail(
            @RequestParam @Parameter(description = "E-mail atual do usuário") String emailAtual,
            @RequestParam @Parameter(description = "Novo e-mail do usuário") String novoEmail) {
        UsuarioResponseDTO response = service.updateEmail(emailAtual, novoEmail);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    /**
     * Lista todos os usuários do sistema com paginação.
     *
     * Este método retorna uma lista de usuários paginados de acordo com os parâmetros fornecidos
     * no objeto `Pageable`. O status HTTP 200 (OK) será retornado caso a operação seja bem-sucedida.
     *
     * @param pageable Parâmetros de paginação para determinar a página e o tamanho dos resultados.
     * @return ResponseEntity com o status HTTP 200 (OK) e a lista de usuários paginados.
     */
    @Operation(summary = "Listar usuários", description = "Retorna uma lista paginada de usuários cadastrados no sistema.")
    @ApiResponse(responseCode = "200", description = "Lista de usuários retornada com sucesso", content = @Content(schema = @Schema(implementation = Usuario.class)))
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    @GetMapping("/listar")
    public ResponseEntity<Page<UsuarioResponseDTO>> listarUsuarios(@PageableDefault(size = 12) Pageable pageable , @ModelAttribute UsuarioFiltroDTO filtro) {
        Page<UsuarioResponseDTO> usuarios = service.getAll(pageable , filtro);
        return new ResponseEntity<>(usuarios , HttpStatus.OK);
    }

    /**
     * Deleta um usuário do sistema com base no e-mail fornecido.
     *
     * Este método remove o usuário do sistema utilizando o e-mail fornecido como parâmetro.
     * Se a exclusão for bem-sucedida, o status HTTP 204 (No Content) será retornado.
     *
     * @param email O e-mail do usuário a ser deletado.
     * @return ResponseEntity com o status HTTP 204 (No Content) indicando que a exclusão foi bem-sucedida.
     */
    @Operation(summary = "Deletar usuário por e-mail", description = "Deleta um usuário do sistema com base no e-mail fornecido.")
    @ApiResponse(responseCode = "204", description = "Usuário deletado com sucesso", content = @Content(schema = @Schema(implementation = Usuario.class)))
    @ApiResponse(responseCode = "400", description = "Erro na requisição (e-mail inválido)")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")

    @DeleteMapping("/deletar-por-email")
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email) {
        service.deleteByEmail(email);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    /**
     * Deleta um usuário do sistema com base no ID fornecido.
     *
     * Este método remove o usuário do sistema utilizando o ID fornecido como parâmetro.
     * Se a exclusão for bem-sucedida, o status HTTP 204 (No Content) será retornado.
     *
     * @param id O ID do usuário a ser deletado.
     * @return ResponseEntity com o status HTTP 204 (No Content) indicando que a exclusão foi bem-sucedida.
     */
    @Operation(summary = "Deletar usuário por ID", description = "Deleta um usuário do sistema com base no ID fornecido.")
    @ApiResponse(responseCode = "204", description = "Usuário deletado com sucesso", content = @Content(schema = @Schema(implementation = Usuario.class)))
    @ApiResponse(responseCode = "400", description = "Erro na requisição (ID inválido)")
    @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletarUsuarioPorId(@PathVariable Long id) {
        service.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}