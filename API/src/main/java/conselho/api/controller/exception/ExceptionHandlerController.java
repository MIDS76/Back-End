package conselho.api.controller.exception;

import conselho.api.model.dto.response.ErrorResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.sql.SQLException;
import java.time.Instant;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

@RestControllerAdvice
public class ExceptionHandlerController {

    /**
     * Manipula exceções do tipo {@link NoResourceFoundException}.
     * Retorna um {@link ResponseEntity} contendo um {@link ErrorResponseDTO}
     * com mensagem de erro, classe da exceção e timestamp.
     *
     *<p>
     *
     * @param exception Exceção capturada do tipo {@link NoResourceFoundException}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP 404 (NOT FOUND).
     */
    @Operation(summary = "Tratamento de exceção para recurso não encontrado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "404", description = "Recurso não encontrado")
    })
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNoResourceFoundException(NoResourceFoundException exception) {
        ErrorResponseDTO e = new ErrorResponseDTO("Recurso não encontrado", exception.getClass(), Instant.now());
        return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
    }

    /**
     * Manipula exceções do tipo {@link NoSuchElementException}.
     * Essa exceção ocorre quando um elemento esperado não é encontrado em uma coleção ou banco de dados.
     * Retorna um {@link ResponseEntity} contendo um {@link ErrorResponseDTO} com detalhes do erro.
     *
     * <p>
     *
     * @param exception Exceção capturada do tipo {@link NoSuchElementException}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP 404 (NOT FOUND).
     */
    @Operation(summary = "Tratamento de exceção para elementos não encontrados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "404", description = "Elemento não encontrado")
    })
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponseDTO> handleNoSuchElementException(NoSuchElementException exception) {
        ErrorResponseDTO e = new ErrorResponseDTO
                        (exception.getMessage(), exception.getClass(), Instant.now());
        return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
    }

    /**
     * Manipula exceções do tipo {@link ResponseStatusException}.
     * Essa exceção é utilizada para representar erros HTTP de forma programática,
     * permitindo definir o código de status e a razão do erro.
     *
     * <p>
     *
     * @param exception Exceção capturada do tipo {@link ResponseStatusException}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP definido na exceção.
     */
    @Operation(summary = "Tratamento de exceções para ResponseStatusException")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "400", description = "Requisição inválida"),
            @ApiResponse(responseCode = "401", description = "Não autorizado"),
            @ApiResponse(responseCode = "403", description = "Proibido"),
            @ApiResponse(responseCode = "404", description = "Recurso não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponseDTO> handleResponseStatusException(ResponseStatusException exception) {
        ErrorResponseDTO e =
                new ErrorResponseDTO
                        (exception.getReason(), exception.getClass(), Instant.now());
        return new ResponseEntity<>(e, exception.getStatusCode());
    }

    /**
     * Manipula exceções do tipo {@link IllegalArgumentException}.
     * Essa exceção ocorre quando um argumento inválido é passado para um método.
     * Retorna um {@link ResponseEntity} contendo um {@link ErrorResponseDTO} com detalhes do erro.
     *
     * <p>
     *
     * @param exception Exceção capturada do tipo {@link IllegalArgumentException}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP 400 (BAD REQUEST).
     */
    @Operation(summary = "Tratamento de exceção para argumentos inválidos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "400", description = "Argumento inválido fornecido")
    })
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDTO> handleIllegalArgumentException(IllegalArgumentException exception) {
            ErrorResponseDTO e =
                    new ErrorResponseDTO
                            (exception.getMessage(), exception.getClass(), Instant.now());
            return new ResponseEntity<>(e, HttpStatus.BAD_REQUEST);
    }

    /**
     * Manipula exceções genéricas do tipo {@link Exception}.
     * Essa exceção cobre qualquer erro inesperado que não seja tratado por handlers específicos.
     * Retorna um {@link ResponseEntity} contendo um {@link ErrorResponseDTO} com detalhes do erro.
     * Além disso, o erro é registrado no console para depuração.
     *
     * <p>
     *
     * @param exception Exceção capturada do tipo {@link Exception}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP 500 (INTERNAL SERVER ERROR).
     */
    @Operation(summary = "Tratamento de exceções genéricas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGenericException(Exception exception) {
        ErrorResponseDTO e =
                new ErrorResponseDTO
                        ("Erro interno do servidor", exception.getClass(), Instant.now());
        System.err.println(exception.getMessage());
        exception.printStackTrace();
        return new ResponseEntity<>(e, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Manipula exceções do tipo {@link TimeoutException}.
     * Essa exceção ocorre quando uma operação ultrapassa o tempo limite esperado.
     * Retorna um {@link ResponseEntity} contendo um {@link ErrorResponseDTO} com detalhes do erro.
     *
     * <p>
     *
     * @param exception Exceção capturada do tipo {@link TimeoutException}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP 408 (REQUEST TIMEOUT).
     */
    @Operation(summary = "Tratamento de exceção para tempo limite excedido")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "408", description = "Tempo de espera esgotado")
    })
    @ExceptionHandler(TimeoutException.class)
    public ResponseEntity<ErrorResponseDTO> handleTimeoutException(TimeoutException exception) {
        ErrorResponseDTO e = new ErrorResponseDTO("Tempo de espera esgotado", exception.getClass(), Instant.now());
        return new ResponseEntity<>(e, HttpStatus.REQUEST_TIMEOUT);
    }

    /**
     * Manipula exceções do tipo {@link MethodArgumentTypeMismatchException}.
     * Essa exceção ocorre quando um argumento de um método não corresponde ao tipo esperado.
     * Retorna um {@link ResponseEntity} contendo um {@link ErrorResponseDTO} com detalhes do erro.
     *
     * <p>
     *
     * @param exception Exceção capturada do tipo {@link MethodArgumentTypeMismatchException}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP 400 (BAD REQUEST).
     */
    @Operation(summary = "Tratamento de exceção para tipo de argumento inválido")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "400", description = "Tipo de argumento inválido fornecido")
    })
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponseDTO> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException exception) {
        ErrorResponseDTO e = new ErrorResponseDTO("Tipo de argumento inválido", exception.getClass(), Instant.now());
        return new ResponseEntity<>(e, HttpStatus.BAD_REQUEST);
    }

    /**
     * Manipula exceções do tipo {@link NoHandlerFoundException}.
     * Essa exceção ocorre quando uma requisição é feita para um recurso que não foi encontrado
     * (ou seja, não existe um manipulador mapeado para o recurso solicitado).
     * Retorna um {@link ResponseEntity} contendo um {@link ErrorResponseDTO} com detalhes do erro.
     *
     * <p>
     *
     * @param exception Exceção capturada do tipo {@link NoHandlerFoundException}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP 404 (NOT FOUND).
     */
    @Operation(summary = "Tratamento de exceção para recurso não encontrado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "404", description = "Recurso não encontrado")
    })
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNoHandlerFoundException(NoHandlerFoundException exception) {
        ErrorResponseDTO e = new ErrorResponseDTO("Recurso não encontrado", exception.getClass(), Instant.now());
        return new ResponseEntity<>(e, HttpStatus.NOT_FOUND);
    }

    /**
     * Manipula exceções do tipo {@link HttpRequestMethodNotSupportedException}.
     * Essa exceção ocorre quando o método HTTP utilizado em uma requisição não é suportado para o recurso solicitado.
     * Retorna um {@link ResponseEntity} contendo um {@link ErrorResponseDTO} com detalhes do erro.
     *
     * <p>
     *
     * @param exception Exceção capturada do tipo {@link HttpRequestMethodNotSupportedException}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP 405 (METHOD NOT ALLOWED).
     */
    @Operation(summary = "Tratamento de exceção para método HTTP inválido")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "405", description = "Método HTTP não permitido para o recurso")
    })
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponseDTO> handleHttpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException exception) {
        ErrorResponseDTO e = new ErrorResponseDTO("Método Http inválido (provavelmente foi requisitado errado)", exception.getClass(), Instant.now());
        return new ResponseEntity<>(e, HttpStatus.METHOD_NOT_ALLOWED);
    }

    /**
     * Manipula exceções do tipo {@link SQLException}.
     * Essa exceção ocorre quando há um erro durante a interação com o banco de dados.
     * Retorna um {@link ResponseEntity} contendo um {@link ErrorResponseDTO} com detalhes do erro.
     *
     * <p>
     *
     * @param exception Exceção capturada do tipo {@link SQLException}.
     * @return ResponseEntity contendo os detalhes do erro e o status HTTP 400 (BAD REQUEST).
     */
    @Operation(summary = "Tratamento de exceção para erros de SQL")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "400", description = "Erro na execução de consulta ao banco de dados")
    })
    @ExceptionHandler(SQLException.class)
    public ResponseEntity<ErrorResponseDTO> handleSQLException(SQLException exception) {
        ErrorResponseDTO e = new ErrorResponseDTO(exception.getMessage(), exception.getClass(), Instant.now());
        return new ResponseEntity<>(e, HttpStatus.BAD_REQUEST);
    }

}
