package conselho.api.model.dto.mapper;

import conselho.api.model.dto.request.ConselhoRequestDTO;
import conselho.api.model.dto.response.conselho.ConselhoResponseDTO;
import conselho.api.model.entity.conselho.Conselho;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class ConselhoMapper {

    private ModelMapper mapper;


    /**
     * Converte uma instância de {@link Conselho} para um {@link ConselhoResponseDTO}.
     * <p>
     * Este método é utilizado para mapear os dados de um objeto {@link Conselho} para um DTO
     * {@link ConselhoResponseDTO}, que pode ser utilizado como resposta em uma requisição.
     * </p>
     *
     * @param conselho o objeto do tipo {@link Conselho} a ser convertido.
     * @return um objeto do tipo {@link ConselhoResponseDTO} com os dados mapeados do objeto {@link Conselho}.
     */
    public ConselhoResponseDTO toResponse(Conselho conselho ) {
        return mapper.map(conselho, ConselhoResponseDTO.class);
    }


    /**
     * Converte uma instância de {@link ConselhoRequestDTO} para um {@link Conselho}.
     * <p>
     * Este método é utilizado para mapear os dados de um objeto {@link ConselhoRequestDTO} para um objeto de domínio
     * {@link Conselho}, permitindo que os dados recebidos em uma requisição sejam transformados em uma instância de domínio.
     * </p>
     *
     * @param conselho o objeto do tipo {@link ConselhoRequestDTO} a ser convertido.
     * @return um objeto do tipo {@link Conselho} com os dados mapeados do objeto {@link ConselhoRequestDTO}.
     */
    public Conselho toConselho(ConselhoRequestDTO conselho) {
        return mapper.map( conselho, Conselho.class );
    }


    /**
     * Converte uma página de instâncias de {@link Conselho} para uma página de instâncias de {@link ConselhoResponseDTO}.
     * <p>
     * Este método recebe uma página de objetos {@link Conselho}, mapeia cada objeto para um {@link ConselhoResponseDTO}
     * e retorna uma nova página contendo os DTOs mapeados.
     * </p>
     *
     * @param conselhos a página de objetos do tipo {@link Conselho} a ser convertida.
     * @return uma página de objetos do tipo {@link ConselhoResponseDTO} com os dados mapeados da página de {@link Conselho}.
     */
    public Page<ConselhoResponseDTO> toResponse(Page<Conselho> conselhos ) {

        List<ConselhoResponseDTO> conselhosDtoList = conselhos.getContent().stream()
                .map(this::toResponse).toList();

        return new PageImpl<>(conselhosDtoList, conselhos.getPageable(), conselhos.getTotalPages());
    }

}
