package conselho.api.model.dto.response;
import java.time.Instant;

/**
    * Representa a resposta de erro em formato DTO (Data Transfer Object).
    * <p>
    * Esta classe é usada para encapsular as informações sobre um erro ocorrido em uma aplicação,
    * incluindo uma mensagem descritiva, o tipo da exceção ou erro, e o instante em que o erro ocorreu.
    * </p>
    *
    * @param mensagem A mensagem descritiva do erro.
    * @param aClass A classe do erro ou exceção que foi gerada.
    * @param instant O instante (timestamp) em que o erro ocorreu.
    */
public record ErrorResponseDTO(String mensagem, Class aClass, Instant instant) {
}
