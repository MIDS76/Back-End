package conselho.api.controller;


import conselho.api.model.dto.response.form.CampoFormularioResponseDTO;
import conselho.api.model.entity.form.CampoPreConselhoProfessor;
import conselho.api.model.entity.form.CampoPreConselhoUsuario;
import conselho.api.service.FormularioConselhoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

/**
 * Controlador para manipulação de formulários de conselho.
 */
@RequestMapping("/api/formularios")
@AllArgsConstructor
@RestController
public class FormularioConselhoController {

    private final FormularioConselhoService formularioConselhoService;

    /**
     * Cria um novo formulário de conselho para o usuário.
     * A requisição espera um objeto {@link CampoPreConselhoUsuario} com os campos do formulário.
     * Retorna o formulário criado no corpo da resposta com status HTTP 201 (CREATED).
     *<br>
     * @param camposFormulario O objeto contendo os campos do formulário a serem criados.
     * @return ResponseEntity contendo o formulário criado e status HTTP 201 (CREATED).
     */
    @Operation(summary = "Criação de formulário de conselho")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Formulário criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida")
    })
    @PostMapping("/criar/usuario")
    public ResponseEntity<CampoFormularioResponseDTO> criarFormularioConselho(
            @RequestBody CampoPreConselhoUsuario camposFormulario) {
        return new ResponseEntity<>(formularioConselhoService.registrarCampo(camposFormulario) , HttpStatus.CREATED);
    }

    /**
     * Cria um novo formulário de conselho para o professor.
     * A requisição espera um objeto {@link CampoPreConselhoProfessor} com os campos do formulário.
     * Retorna o formulário criado no corpo da resposta com status HTTP 201 (CREATED).
     *<br>
     * @param camposFormulario O objeto contendo os campos do formulário a serem criados.
     * @return ResponseEntity contendo o formulário criado e status HTTP 201 (CREATED).
     */
    @PostMapping("/criar/professor")
    public ResponseEntity<CampoFormularioResponseDTO> criarFormularioConselhoProfessor(
            @RequestBody CampoPreConselhoProfessor camposFormulario) {
        return new ResponseEntity<>(formularioConselhoService.registrarCampo(camposFormulario) , HttpStatus.CREATED);
    }

    /**
     * Lista todos os campos de formulário associados a um conselho específico.
     * A requisição espera um parâmetro {@link Long} correspondente ao ID do conselho.
     * Retorna a lista de campos de formulário no corpo da resposta com status HTTP 200 (OK).
     *<br>
     * @param id O ID do conselho para o qual os campos do formulário serão recuperados.
     * @return ResponseEntity contendo a lista de campos de formulário e status HTTP 200 (OK).
     */
    @Operation(summary = "Listar campos de formulário para um conselho")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Campos de formulário listados com sucesso"),
            @ApiResponse(responseCode = "404", description = "Conselho não encontrado")
    })
    @GetMapping("/listar/{id}")
    public ResponseEntity<List<CampoFormularioResponseDTO>> listarCamposFormulario(@PathVariable Long id) {
        return new ResponseEntity<>
                (formularioConselhoService.getAllCamposFormularioByConselho(id) , HttpStatus.OK);
    }

    /**
     * Busca um campo de formulário específico a partir do ID fornecido.
     * A requisição espera um parâmetro {@link Long} como ID do campo de formulário.
     * Retorna o campo de formulário correspondente no corpo da resposta com status HTTP 200 (OK).
     *<br>
     * @param id O ID do campo de formulário a ser buscado.
     * @return ResponseEntity contendo o campo de formulário encontrado e status HTTP 200 (OK).
     */
    @Operation(summary = "Buscar campo de formulário por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Campo de formulário encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Campo de formulário não encontrado")
    })
    @GetMapping("/buscar/{id}")
    public ResponseEntity<CampoFormularioResponseDTO> buscarCampoFormulario(@PathVariable Long id) {
        return new ResponseEntity<>(formularioConselhoService.getCampoFormularioById(id) , HttpStatus.OK);
    }

    /**
     * Busca um campo de formulário específico a partir do exemplo fornecido.
     * A requisição espera um parâmetro {@link CampoPreConselhoUsuario} com o exemplo do campo de formulário.
     * Retorna o campo de formulário correspondente no corpo da resposta com status HTTP 200 (OK).
     *<br>
     * @param camposFormulario O objeto contendo o exemplo do campo de formulário a ser buscado.
     * @return ResponseEntity contendo o campo de formulário encontrado e status HTTP 200 (OK).
     * */
    @Operation(summary = "Buscar campo de formulário por exemplo")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Campo de formulário encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Campo de formulário não encontrado")
    })
    @PutMapping("/buscar/usuario")
    public ResponseEntity<CampoFormularioResponseDTO> buscarCampoFormularioByUsuario( @RequestBody CampoPreConselhoUsuario camposFormulario) {
        return new ResponseEntity<>(formularioConselhoService.getCampoUsuario(camposFormulario), HttpStatus.OK);
    }

    @PutMapping("/buscar/professor")
    public ResponseEntity<CampoFormularioResponseDTO> buscarCampoFormularioByProfessor( @RequestBody CampoPreConselhoProfessor camposFormulario) {
        return new ResponseEntity<>(formularioConselhoService.getCampoUsuario(camposFormulario), HttpStatus.OK);
    }
    /**
     * Atualiza um campo de formulário específico com base no ID fornecido.
     * A requisição espera um parâmetro {@link Long} correspondente ao ID do campo de formulário e um objeto
     * {@link CampoPreConselhoUsuario} com os novos dados para atualização.
     * Retorna o campo de formulário atualizado no corpo da resposta com status HTTP 200 (OK).
     *<br>
     * @param id O ID do campo de formulário a ser atualizado.
     * @param camposFormulario O objeto com os dados atualizados do formulário.
     * @return ResponseEntity contendo o campo de formulário atualizado e status HTTP 200 (OK).
     */
    @Operation(summary = "Atualizar campo de formulário por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Campo de formulário atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Requisição inválida"),
            @ApiResponse(responseCode = "404", description = "Campo de formulário não encontrado")
    })
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<CampoFormularioResponseDTO>
    atualizarCampoFormulario(@PathVariable Long id, @RequestBody CampoPreConselhoUsuario camposFormulario) {
        return new ResponseEntity<>(formularioConselhoService.updateCampoFormularioById(id, camposFormulario) , HttpStatus.OK);
    }

    /**
     * Exclui um campo de formulário específico com base no ID fornecido.
     * A requisição espera um parâmetro {@link Long} correspondente ao ID do campo de formulário a ser excluído.
     * Retorna uma resposta HTTP 204 (NO CONTENT) caso a exclusão seja bem-sucedida.
     *<br>
     * @param id O ID do campo de formulário a ser excluído.
     * @return ResponseEntity com status HTTP 204 (NO CONTENT), indicando que a exclusão foi bem-sucedida.
     */
    @Operation(summary = "Excluir campo de formulário por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Campo de formulário excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Campo de formulário não encontrado")
    })
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletarCampoFormulario(@PathVariable Long id) {
        formularioConselhoService.deleteCampoFormularioById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
