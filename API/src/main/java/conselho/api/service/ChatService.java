package conselho.api.service;

import conselho.api.model.dto.mapper.SalaChatMapper;
import conselho.api.model.dto.request.SalaChatRequestDTO;
import conselho.api.model.dto.response.SalaChatResponseDTO;
import conselho.api.model.entity.Mensagem;
import conselho.api.model.entity.SalaChat;
import conselho.api.model.entity.user.Usuario;
import conselho.api.repository.MensagemRepository;
import conselho.api.repository.SalaChatRepository;
import conselho.api.model.dto.request.MensagemRequestDTO;
import conselho.api.model.dto.response.MensagemResponseDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * @author artur_hopner
 */
@Service
@AllArgsConstructor
public class ChatService {
    private final SimpMessagingTemplate template;
    private final SalaChatRepository salaChatRepository;
    private final MensagemRepository repository;
    private final UsuarioService usuarioService;
    private final SalaChatMapper salaChatMapper;

    protected void guardarSalaChat(SalaChat salaChat) {
        salaChatRepository.save(salaChat);
    }

    public SalaChatResponseDTO novaSalaChat(SalaChatRequestDTO salaChatRequestDTO) {

        salaChatRepository.findByUsuariosExatamenteDois(
                usuarioService.findByEmail(salaChatRequestDTO.getEmails().get(0)),
                usuarioService.findByEmail(salaChatRequestDTO.getEmails().get(1))).ifPresent( s -> {
                    throw new IllegalArgumentException("Sala de chat já existe"); });

        SalaChat salaChat = salaChatMapper.toEntity(salaChatRequestDTO);
        return salaChatMapper.toResponse(salaChatRepository.save( salaChat ));
    }

    @Transactional
    public ResponseEntity<String> enviarMensagem(MensagemRequestDTO mensagemDTO) {
        System.out.println("OLA");
        Mensagem mensagem = repository.save(converterMensagem(mensagemDTO));
        salaChatRepository.findById(mensagemDTO.getSalaChatId())
                .orElseThrow(() -> new RuntimeException("Sala de chat não encontrada"));

        template.convertAndSend(
                "/topic/chat-room/" + mensagem.getSalaChat().getId(),
                toResponse(mensagem)
        );
        return new ResponseEntity<>("Mensagem enviada com sucesso", HttpStatus.OK);
    }

    public SalaChatResponseDTO getOuCriarSala(String email1, String email2) {

        List<Usuario> usuarios = List.of(usuarioService.findByEmail(email2), usuarioService.findByEmail(email1));
        SalaChat salaChat = salaChatRepository.findByUsuariosExatamenteDois(usuarios.getFirst(), usuarios.get(1)).orElse(null);
        if (salaChat == null) {
            salaChat = new SalaChat();
            salaChat.setUsuarios(usuarios);
        }

        return salaChatMapper.toResponse(salaChatRepository.save(salaChat));
    }

    public SalaChat findSalaChat(Long id) {
        return salaChatRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Sala de chat nao encontrada"));
    }

    public SalaChatResponseDTO getSalaChat(Long id) {
        SalaChat salaChat = findSalaChat(id);
        return salaChatMapper.toResponse(salaChat);
    }

    public List<SalaChat> findTodasSalasChat(String email) {
        return salaChatRepository.findAllByUsuariosIn(List.of(usuarioService.findByEmail(email)));
    }

    public List<SalaChatResponseDTO> getTodasSalasChat(String email ) {
        return salaChatMapper.toResponse(findTodasSalasChat(email));
    }

    public Mensagem converterMensagem(MensagemRequestDTO mensagemDTO) {
        SalaChat salaChat = findSalaChat(mensagemDTO.getSalaChatId());
        Usuario remetente = usuarioService.findById(mensagemDTO.getRemetenteId());
        Usuario destinatario = usuarioService.findById(mensagemDTO.getDestinatarioId());

        return Mensagem.builder().salaChat(salaChat).remetente(remetente).
                destinatario(destinatario).conteudo(mensagemDTO.getConteudo()).
                dataEnvio(LocalDateTime.now()).build();
    }

    public static MensagemResponseDTO toResponse(Mensagem mensagem) {
        return MensagemResponseDTO.builder().id(mensagem.getId()).
                remetenteId(mensagem.getRemetente().getId()).
                destinatarioId(mensagem.getDestinatario().getId()).conteudo(mensagem.getConteudo()).
                dataEnvio(mensagem.getDataEnvio().toString()).build();
    }

    public void deleteSalaChatById(Long id) {
        findSalaChat(id);
        salaChatRepository.deleteById(id);
    }
}
