package conselho.api.model.dto.mapper;

import conselho.api.model.dto.request.SalaChatRequestDTO;
import conselho.api.model.dto.response.SalaChatResponseDTO;
import conselho.api.model.entity.SalaChat;
import conselho.api.service.ChatService;
import conselho.api.service.UsuarioService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class SalaChatMapper {

    private final UsuarioMapper usuarioMapper;
    private final ModelMapper modelMapper;
    private final UsuarioService usuarioService;

    /**
     * Converte um objeto {@link SalaChatRequestDTO} em uma instância da entidade {@link SalaChat}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados do DTO para a entidade {@link SalaChat}.
     * </p>
     *
     * @param dto o objeto {@link SalaChatRequestDTO} que será convertido para a entidade {@link SalaChat}.
     * @return a instância da entidade {@link SalaChat} mapeada a partir do DTO fornecido.
     */
    public SalaChat toEntity(SalaChatRequestDTO dto) {
        SalaChat salaChat = new SalaChat();
        salaChat.setUsuarios(dto.getEmails().stream().map(usuarioService::findByEmail).toList());
        return salaChat;
    }

    /**
     * Converte uma instância da entidade {@link SalaChat} para um objeto {@link SalaChatResponseDTO}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados da entidade {@link SalaChat} para o DTO {@link SalaChatResponseDTO}.
     * </p>
     *
     * @param salaChat a instância da entidade {@link SalaChat} que será convertida para o DTO {@link SalaChatResponseDTO}.
     * @return o objeto {@link SalaChatResponseDTO} mapeado a partir da entidade fornecida.
     */
    public SalaChatResponseDTO toResponse(SalaChat salaChat) {
        modelMapper.addConverter(obj -> salaChat.getUsuarios().stream().map(usuarioMapper::toResponse).toList());
        modelMapper.addConverter(obj -> salaChat.getMensagens().stream().map(ChatService::toResponse).toList());
        return modelMapper.map(salaChat, SalaChatResponseDTO.class);
    }

    public List<SalaChatResponseDTO> toResponse(List<SalaChat> salaChats) {
        return salaChats.stream().map(this::toResponse).toList();
    }
}
