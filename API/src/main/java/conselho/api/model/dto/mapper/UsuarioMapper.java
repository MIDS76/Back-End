package conselho.api.model.dto.mapper;

import conselho.api.model.dto.request.UsuarioRequestDTO;
import conselho.api.model.dto.response.user.UsuarioResponseDTO;
import conselho.api.model.entity.user.Usuario;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class UsuarioMapper {

    private ModelMapper mapper;

    /**
     * Converte uma instância de {@link Usuario} para um objeto {@link UsuarioResponseDTO}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados da entidade {@link Usuario}
     * para o DTO {@link UsuarioResponseDTO}.
     * </p>
     *
     * @param usuario a instância da entidade {@link Usuario} que será convertida para o DTO {@link UsuarioResponseDTO}.
     * @return a instância do DTO {@link UsuarioResponseDTO} mapeada a partir da entidade fornecida.
     */
    public UsuarioResponseDTO toResponse(Usuario usuario) {
        return mapper.map(usuario, UsuarioResponseDTO.class);
    }

    /**
     * Converte um objeto {@link UsuarioRequestDTO} para uma instância da entidade {@link Usuario}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados do DTO {@link UsuarioRequestDTO}
     * para a entidade {@link Usuario}.
     * </p>
     *
     * @param usuario o objeto DTO {@link UsuarioRequestDTO} que será convertido para a entidade {@link Usuario}.
     * @return a instância da entidade {@link Usuario} mapeada a partir do DTO fornecido.
     */
    public Usuario toUsuario(UsuarioRequestDTO usuario) {
        return mapper.map( usuario, Usuario.class );
    }


    /**
     * Converte uma página de entidades {@link Usuario} para uma página de objetos {@link UsuarioResponseDTO}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados das entidades {@link Usuario}
     * para os DTOs {@link UsuarioResponseDTO} e retorna uma página com os DTOs mapeados.
     * </p>
     *
     * @param usuarios a página de entidades {@link Usuario} que será convertida para uma página de DTOs {@link UsuarioResponseDTO}.
     * @return uma página de DTOs {@link UsuarioResponseDTO} mapeados a partir das entidades fornecidas.
     */
    public Page<UsuarioResponseDTO> toResponse( Page<Usuario> usuarios ) {

        List<UsuarioResponseDTO> usuariosDtoList = usuarios.getContent().stream()
                .map(this::toResponse).toList();

        return new PageImpl<>(usuariosDtoList, usuarios.getPageable(), usuarios.getTotalElements());
    }

    /**
     * Converte uma lista de entidades {@link Usuario} para uma lista de objetos {@link UsuarioResponseDTO}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados das entidades {@link Usuario}
     * para os DTOs {@link UsuarioResponseDTO} e retorna uma lista com os DTOs mapeados.
     * </p>
     *
     * @param usuarios a lista de entidades {@link Usuario} que será convertida para uma lista de DTOs {@link UsuarioResponseDTO}.
     * @return uma lista de DTOs {@link UsuarioResponseDTO} mapeados a partir das entidades fornecidas.
     */
    public List<UsuarioResponseDTO> toResponse( List<Usuario> usuarios ) {
        return usuarios.stream().map( this::toResponse ).toList();
    }
}
