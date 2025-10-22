package conselho.api.model.dto.mapper;

import conselho.api.model.dto.request.TurmaRequestDTO;
import conselho.api.model.dto.response.turma.TurmaResponseDTO;
import conselho.api.model.entity.Turma;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class TurmaMapper {

    private ModelMapper mapper;

    /**
     * Converte uma instância da entidade {@link Turma} para um objeto {@link TurmaResponseDTO}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados da entidade {@link Turma} para o DTO {@link TurmaResponseDTO}.
     * </p>
     *
     * @param turma a instância da entidade {@link Turma} que será convertida para o DTO {@link TurmaResponseDTO}.
     * @return o objeto {@link TurmaResponseDTO} mapeado a partir da entidade fornecida.
     */
    public TurmaResponseDTO toResponse(Turma turma ) {
        return mapper.map(turma, TurmaResponseDTO.class);
    }


    /**
     * Converte um objeto {@link TurmaRequestDTO} para uma instância da entidade {@link Turma}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados do DTO {@link TurmaRequestDTO} para a entidade {@link Turma}.
     * </p>
     *
     * @param turma o objeto {@link TurmaRequestDTO} que será convertido para a entidade {@link Turma}.
     * @return a instância da entidade {@link Turma} mapeada a partir do DTO fornecido.
     *//**
     * Converte um objeto {@link TurmaRequestDTO} para uma instância da entidade {@link Turma}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados do DTO {@link TurmaRequestDTO} para a entidade {@link Turma}.
     * </p>
     *
     * @param turma o objeto {@link TurmaRequestDTO} que será convertido para a entidade {@link Turma}.
     * @return a instância da entidade {@link Turma} mapeada a partir do DTO fornecido.
     */
    public Turma toTurma(TurmaRequestDTO turma) {
        return mapper.map( turma, Turma.class );
    }

    /**
     * Converte uma página de entidades {@link Turma} para uma página de objetos {@link TurmaResponseDTO}.
     * <p>
     * Este método mapeia cada instância de {@link Turma} na página de entrada para um {@link TurmaResponseDTO}
     * e retorna uma nova página contendo os DTOs.
     * </p>
     *
     * @param conselhos a página de entidades {@link Turma} que será convertida para uma página de DTOs {@link TurmaResponseDTO}.
     * @return uma página de {@link TurmaResponseDTO} mapeada a partir da página de entidades fornecida.
     */
    public Page<TurmaResponseDTO> toResponse(Page<Turma> conselhos ) {

        List<TurmaResponseDTO> conselhosDtoList = conselhos.getContent().stream()
                .map(this::toResponse).toList();

        return new PageImpl<>(conselhosDtoList, conselhos.getPageable(), conselhos.getTotalElements());

    }
}
