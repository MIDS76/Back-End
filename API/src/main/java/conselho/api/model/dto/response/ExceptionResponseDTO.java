package conselho.api.model.dto.response;

/**
 * Representa a resposta de exceção em formato DTO (Data Transfer Object).
 * <p>
 * Esta classe é usada para encapsular as informações de uma exceção, incluindo uma mensagem descritiva
 * que descreve o motivo ou a causa do erro ocorrido.
 * </p>
 *
 * @param mensagem A mensagem descritiva da exceção ou do erro.
 */
public record ExceptionResponseDTO (String mensagem ){
}
