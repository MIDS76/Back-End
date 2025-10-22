package conselho.api.service;

import conselho.api.model.dto.specification.UsuarioFiltroDTO;
import conselho.api.model.entity.SalaChat;
import conselho.api.model.entity.user.UsuarioRoles;
import conselho.api.model.dto.mapper.UsuarioMapper;
import conselho.api.model.dto.request.UsuarioRequestDTO;
import conselho.api.model.dto.response.user.UsuarioResponseDTO;
import conselho.api.model.entity.user.Usuario;
import conselho.api.repository.UsuarioRepository;
import conselho.api.service.specification.UsuarioSpecification;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    public UsuarioResponseDTO saveUsuario(UsuarioRequestDTO dto) {
        if (existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        Usuario usuario = mapper.toUsuario(dto);
        Usuario savedUsuario = repository.save(usuario);

        return mapper.toResponse(savedUsuario);
    }

    public UsuarioResponseDTO getUsuarioById(Long id) {
        return mapper.toResponse(findById(id));
    }

    public Usuario findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Usuário não encontrado"));
    }

    public UsuarioResponseDTO getUsuarioByEmail(String email) {
        return mapper.toResponse(findByEmail(email));
    }

    public Usuario findByEmail(String email) {
        return repository.findByEmail(email).
                orElseThrow(() -> new NoSuchElementException
                        ("Usuário com e-mail " + email + " não encontrado"));
    }

    public Usuario getByEmail(String email) {
        Optional<Usuario> usuario = repository.findByEmail(email);
        return usuario.orElseThrow(() -> new NoSuchElementException("Usuário com e-mail " + email + " não encontrado"));
    }

    public UsuarioResponseDTO updateById(Long id, UsuarioRequestDTO dto) {
        Usuario existente = findById(id);
        Usuario atualizado = mapper.toUsuario(dto);
        atualizado.setId(id);
        atualizado.setEmail(existente.getEmail());

        atualizado = repository.save(atualizado);

        return mapper.toResponse(atualizado);
    }

    public UsuarioResponseDTO updateByEmail(UsuarioRequestDTO dto) {
        Usuario existente = findByEmail(dto.getEmail());
        return updateById(existente.getId(), dto);
    }

    public UsuarioResponseDTO updateEmail(String atual, String novo) {
        Usuario usuario = getByEmail(atual);

        if (existsByEmail(novo)) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        usuario.setEmail(novo);

        return mapper.toResponse(repository.save(usuario));
    }

    public Page<UsuarioResponseDTO> getAll(Pageable pageable , UsuarioFiltroDTO filtro) {
        return mapper.toResponse(repository.findAll( UsuarioSpecification.filtrar(filtro) ,  pageable  ));
    }


    public Page<UsuarioResponseDTO> getAll(Pageable pageable) {
        return mapper.toResponse(repository.findAll(pageable));
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public void deleteByEmail(String email) {
        Usuario usuario = findByEmail(email);
        repository.delete(usuario);
    }

//    @Transactional
    public void delete(Long id) {
        Usuario usuario = findById(id);
        repository.delete(usuario);
    }

    public Usuario findByRole(UsuarioRoles role, Long usuarioId) {
        return repository.findByRoleAndId(role, usuarioId);
    }
}
