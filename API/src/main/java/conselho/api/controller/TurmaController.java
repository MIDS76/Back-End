package conselho.api.controller;

import conselho.api.model.dto.request.TurmaRequestDTO;
import conselho.api.model.dto.response.turma.TurmaResponseDTO;
import conselho.api.model.dto.specification.TurmaFiltroDTO;
import conselho.api.model.entity.Turma;
import conselho.api.service.TurmaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/turmas")
@AllArgsConstructor
public class TurmaController {

    private final TurmaService turmaService;

    /**
     * Cria uma nova turma com os dados fornecidos.
     * <p>
     * Este método recebe os dados de uma nova turma, valida os dados do request
     * e, em seguida, chama o serviço para criar a turma no sistema. O resultado
     * da criação é retornado com status HTTP 201 (Criado).
     *
     * @param dto Objeto contendo os dados necessários para criar a turma.
     * @return ResponseEntity com o DTO da turma criada e o status HTTP 201 (Criado).
     */
    @Operation(summary = "Criar turma", description = "Cria uma nova turma no sistema com os dados fornecidos.")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Turma criada com sucesso", content = @Content(schema = @Schema(implementation = Turma.class))),
            @ApiResponse(responseCode = "400", description = "Erro na requisição (dados inválidos)"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @PostMapping("/criar")
    public ResponseEntity<TurmaResponseDTO> criarTurma(@Valid @RequestBody TurmaRequestDTO dto) {
        return new ResponseEntity<>(turmaService.saveTurma(dto), HttpStatus.CREATED);

    }

    /**
     * Exclui a turma com o ID fornecido.
     * <p>
     * Este método recebe o ID da turma a ser excluída e chama o serviço para
     * remover a turma do sistema. O retorno é um status HTTP 204 (Sem Conteúdo),
     * indicando que a operação foi bem-sucedida e não há resposta a ser enviada.
     *
     * @param id O ID da turma a ser excluída.
     * @return ResponseEntity com o status HTTP 204 (Sem Conteúdo) após a exclusão bem-sucedida.
     */

    @Operation(summary = "Excluir turma", description = "Exclui uma turma do sistema com base no ID fornecido.")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "204", description = "Turma excluída com sucesso", content = @Content(schema = @Schema(implementation = Turma.class))),
            @ApiResponse(responseCode = "400", description = "Erro na requisição (ID inválido)"),
            @ApiResponse(responseCode = "404", description = "Turma não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<Void> deletarTurma(@PathVariable Long id) {
        turmaService.deleteTurmaById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    /**
     * Retorna os dados de uma turma com o ID fornecido.
     *
     * Este método recebe o ID de uma turma e retorna as informações da turma correspondente.
     * Se a turma não for encontrada, será lançada uma exceção apropriada.
     * O retorno é um status HTTP 200 (OK) com os dados da turma.
     *
     * @param id O ID da turma a ser buscada.
     * @return ResponseEntity com o status HTTP 200 (OK) e os dados da turma.
     */

    @Operation(summary = "Buscar turma por ID", description = "Busca uma turma no sistema com base no ID fornecido.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Turma encontrada com sucesso", content = @Content(schema = @Schema(implementation = Turma.class))),
            @ApiResponse(responseCode = "400", description = "Erro na requisição (ID inválido)"),
            @ApiResponse(responseCode = "404", description = "Turma não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })

    @GetMapping("/buscar/{id}")
    public ResponseEntity<TurmaResponseDTO> buscarTurma(@PathVariable Long id) {
        return new ResponseEntity<>(turmaService.getTurmaById(id), HttpStatus.OK);
    }

    /**
     * Retorna uma lista paginada de todas as turmas.
     *<p>
     * Utiliza a paginação fornecida nos parâmetros para retornar uma lista de turmas,
     * onde cada página contém um número definido de turmas. O tamanho da página pode ser alterado
     * com o parâmetro `size`, que tem um valor padrão de 12.
     *
     * @param pageable Os parâmetros de paginação (tamanho da página, número da página, etc.).
     * @return ResponseEntity com o status HTTP 200 (OK) e uma página de turmas.
     */
    @Operation(summary = "Buscar todas as turmas", description = "Busca todas as turmas no sistema com suporte a paginação.")
    @ApiResponse(responseCode = "200", description = "Turmas encontradas com sucesso", content = @Content(schema = @Schema(implementation = Turma.class)))
    @ApiResponse(responseCode = "400", description = "Erro na requisição (parâmetros de paginação inválidos)")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")

    @GetMapping("/listar")
        public ResponseEntity<Page<TurmaResponseDTO>> buscarTodasTurmas(Pageable pageable , @ModelAttribute TurmaFiltroDTO filtro) {
        return new ResponseEntity<>(turmaService.getAll(pageable , filtro), HttpStatus.OK);
    }

    /**
     * Atualiza os dados de uma turma existente.
     *
     * Este endpoint recebe o ID de uma turma e os novos dados para atualizá-la. O corpo da solicitação deve
     * conter os novos dados da turma a serem atualizados. Irá retornar os dados atualizados da turma.
     *
     * @param id O ID da turma a ser atualizada.
     * @param dto O objeto contendo os novos dados da turma.
     * @return ResponseEntity com o status HTTP 200 (OK) e os dados atualizados da turma.
     */
    @Operation(summary = "Atualizar turma", description = "Atualiza os dados de uma turma no sistema com base no ID fornecido.")
    @ApiResponse(responseCode = "200", description = "Turma atualizada com sucesso", content = @Content(schema = @Schema(implementation = Turma.class)))
    @ApiResponse(responseCode = "400", description = "Erro na requisição (dados inválidos ou ID inválido)")
    @ApiResponse(responseCode = "404", description = "Turma não encontrada")
    @ApiResponse(responseCode = "500", description = "Erro interno do servidor")

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<TurmaResponseDTO> atualizarTurma(@PathVariable Long id, @Valid @RequestBody TurmaRequestDTO dto) {
        return new ResponseEntity<>(turmaService.updateTurmaById(id, dto), HttpStatus.OK);
    }
}
