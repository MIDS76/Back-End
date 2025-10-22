package conselho.api.controller;

import conselho.api.model.dto.request.ConselhoRequestDTO;
import conselho.api.model.dto.response.conselho.ConselhoResponseDTO;
import conselho.api.model.entity.conselho.EtapasConselho;
import conselho.api.service.ConselhoService;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.AllArgsConstructor;
import conselho.api.model.entity.conselho.Conselho;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

/**
 * Controller para o recurso de conselho.
 */
@Tag(name = "conselho" , description = "operações relacionadas ao conselho")
@AllArgsConstructor
@RestController
@RequestMapping("/api/conselhos")
public class ConselhoController {

    private final ConselhoService service;

    /**
     * Adiciona um novo conselho.

     * Este método cria um novo conselho baseado no objeto {@link ConselhoRequestDTO} enviado no corpo da requisição.
     * O conselho é processado pelo serviço responsável e, em seguida, é retornado como uma resposta com o status HTTP 201 Created.
     * <p>
     * @param conselhoRequestDTO O DTO contendo os dados do conselho a ser criado.
     * @return Uma resposta {@link ResponseEntity} com o status HTTP 201 Created e o objeto {@link ConselhoResponseDTO}
     *         que contém as informações do conselho recém-criado.
     * @throws IllegalArgumentException Se os dados fornecidos para criar o conselho forem inválidos.
     *
     * @see ConselhoRequestDTO
     * @see ConselhoResponseDTO
     * @see Conselho
     */
    @Operation(summary = "adicionar conselho" , description = "cria um conselho ")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201" , description = "conselho criado com sucesso" , content = @Content (schema = @Schema(implementation = Conselho.class))),
            @ApiResponse(responseCode = "400" , description = "Erro na requisição"),
            @ApiResponse(responseCode = "500" , description = "Erro interno do servidor")
    })
    @PostMapping("/criar")
    public ResponseEntity<ConselhoResponseDTO> addConselho(@RequestBody ConselhoRequestDTO conselhoRequestDTO) {
        return new ResponseEntity<>( service.saveConselho(conselhoRequestDTO) , HttpStatus.CREATED);
    }

    /**
     * Atualiza um conselho existente.
     * <p>
     * Este método atualiza um conselho existente, identificando-o pelo ID fornecido na URL. O DTO {@link ConselhoRequestDTO}
     * enviado no corpo da requisição contém os novos dados que substituirão as informações atuais do conselho.
     *
     * @param id O ID do conselho a ser atualizado.
     * @param conselhoRequestDTO O DTO contendo os dados atualizados do conselho.
     * @return Uma resposta {@link ResponseEntity} com o status HTTP 200 OK e o objeto {@link ConselhoResponseDTO}
     *         que contém as informações do conselho atualizado.
     * @throws NoSuchElementException Se não for encontrado um conselho com o ID fornecido.
     * @throws IllegalArgumentException Se os dados fornecidos para atualizar o conselho forem inválidos.
     *
     * @see ConselhoRequestDTO
     * @see ConselhoResponseDTO
     * @see Conselho
     */
    @Operation(summary = "atualizar conselho" , description = "atualiza um conselho ")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "conselho atualizado com sucesso", content = @Content(schema = @Schema(implementation = Conselho.class))),
            @ApiResponse(responseCode = "400", description = "Erro na requisição"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<ConselhoResponseDTO> updateConselho(
            @Parameter(description = "id do conselho")
            @PathVariable Long id,
            @Parameter(description = "detalhes do conselho" , required = true , content = @Content(schema = @Schema(implementation = Conselho.class)))
            @RequestBody ConselhoRequestDTO conselhoRequestDTO) {
        return new ResponseEntity<>(service.updateConselhoById(id, conselhoRequestDTO) , HttpStatus.OK);
    }

    @PatchMapping("/atualizar/etapa/{id}")
    public ResponseEntity<ConselhoResponseDTO> updateConselhoEtapa(
            @Parameter(description = "id do conselho")
            @PathVariable Long id,
            @Parameter(description = "detalhes do conselho" , required = true , content = @Content(schema = @Schema(implementation = Conselho.class)))
            @RequestParam EtapasConselho etapasConselho) {
        return new ResponseEntity<>(service.updateConselhoEtapa(id, etapasConselho) , HttpStatus.OK);
    }

    /**
     * Deleta um conselho existente.
     * <p>
     * Este método deleta um conselho existente identificado pelo ID fornecido na URL. Após a exclusão, é retornado um status HTTP
     * 204 No Content, indicando que a operação foi bem-sucedida e que não há conteúdo adicional a ser retornado.
     *
     * @param id O ID do conselho a ser deletado.
     * @return Uma resposta {@link ResponseEntity} com status HTTP 204 No Content indicando que a exclusão foi bem-sucedida.
     * @throws NoSuchElementException Se não for encontrado um conselho com o ID fornecido.
     * @throws IllegalArgumentException Se o ID fornecido for inválido para a operação de exclusão.
     *
     * @see Conselho
     */
    @Operation(summary = "deletar conselho" , description = "deleta um conselho ")
    @ApiResponses( value = {
        @ApiResponse(responseCode = "200" , description = "conselho deletado com sucesso" , content = @Content (schema = @Schema(implementation = Conselho.class))),
        @ApiResponse(responseCode = "400" , description = "Erro na requisição"),
        @ApiResponse(responseCode = "500" , description = "Erro interno do servidor")
    })

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deleteConselho(@PathVariable Long id) {
        service.deleteConselhoById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    /**
     * Recupera um conselho pelo ID fornecido.
     * <p>
     * Este método retorna o conselho correspondente ao ID fornecido na URL. Se o conselho for encontrado, é retornado com status HTTP 200 OK.
     * Caso contrário, uma exceção será lançada. Este método é utilizado para obter os detalhes de um conselho específico.
     *
     * @param id O ID do conselho a ser recuperado.
     * @return Uma resposta {@link ResponseEntity} com status HTTP 200 OK e o conselho encontrado.
     * @throws NoSuchElementException Se o conselho com o ID fornecido não for encontrado.
     *
     * @see Conselho
     */
    @Operation(summary = "buscar conselho por id" , description = "busca um conselho pelo id e retorna o mesmo")
    @ApiResponse(responseCode = "200" , description = "conselho encontrado com sucesso" , content = @Content (schema = @Schema(implementation = Conselho.class)))
    @ApiResponse(responseCode = "400" , description = "Erro na requisição")
    @ApiResponse(responseCode = "500" , description = "Erro interno do servidor")
    @GetMapping("/buscar/{id}")
    public ResponseEntity<ConselhoResponseDTO> getConselhoById(@PathVariable @Parameter(description = "id do conselho a ser procurado" , required = true)
                                                                   Long id) {
        return new ResponseEntity<>(service.getConselhoById(id) , HttpStatus.OK);
    }

    /**
     * Recupera uma lista paginada de todos os conselhos.
     *<p>
     * Este método retorna uma página de conselhos com base na solicitação de paginação fornecida. Ele é útil para recuperar grandes quantidades de dados de conselhos de forma eficiente, segmentando-os em várias páginas.
     *
     * @param pageable A solicitação de paginação que contém informações como número da página e tamanho da página.
     * @return Uma resposta {@link ResponseEntity} com status HTTP 200 OK e a lista paginada de conselhos.
     *
     * @see ConselhoResponseDTO
     */
    @Operation(summary = "buscar todos os conselhos" , description = "busca todos os conselhos e retorna-os")
    @ApiResponses( value = {
    @ApiResponse(responseCode = "201" , description = "conselho encontrado com sucesso" , content = @Content (schema = @Schema(implementation = Conselho.class))),
    @ApiResponse(responseCode = "400" , description = "Erro na requisição"),
    @ApiResponse(responseCode = "500" , description = "Erro interno do servidor")})
    @GetMapping("/listar")
    public ResponseEntity<Page<ConselhoResponseDTO>> getAllConselhos(Pageable pageable) {
        return new ResponseEntity<>(service.getAllConselhos(pageable), HttpStatus.OK);
    }

}