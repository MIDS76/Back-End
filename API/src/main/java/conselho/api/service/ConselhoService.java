package conselho.api.service;

import conselho.api.model.dto.mapper.ConselhoMapper;
import conselho.api.model.dto.request.ConselhoRequestDTO;
import conselho.api.model.dto.response.conselho.ConselhoResponseDTO;
import conselho.api.model.entity.conselho.Conselho;
import conselho.api.model.entity.conselho.EtapasConselho;
import conselho.api.repository.ConselhoRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@AllArgsConstructor
@Service
public class ConselhoService {

    private ConselhoRepository repository;
    private ConselhoMapper mapper;
    private UsuarioService usuarioService;

    public ConselhoResponseDTO saveConselho(ConselhoRequestDTO conselho) {
        return mapper.toResponse(repository.save(mapper.toConselho(conselho)));
    }

    public void deleteConselhoById(Long id) {
        Conselho conselho = findConselhoById(id);
        repository.delete(conselho);
    }

    public ConselhoResponseDTO getConselhoById(Long id) {
        return mapper.toResponse(findConselhoById(id));
    }

    public Conselho findConselhoById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Conselho nao encontrado"));

    }

    public ConselhoResponseDTO addConselho(ConselhoRequestDTO conselho) {
        return mapper.toResponse(repository.save(mapper.toConselho(conselho)));
    }

    public void delete(Long id) {
        Conselho conselho = findById(id);
        repository.delete(conselho);
    }

    public Conselho findById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new NoSuchElementException("Conselho não encontado"));
    }

    public ConselhoResponseDTO updateConselhoById(Long id, ConselhoRequestDTO conselho) {
        getConselhoById(id);
        Conselho conselhoExistente = mapper.toConselho(conselho);
        conselhoExistente.setId(id);
        return mapper.toResponse(repository.save(conselhoExistente));
    }

    public Page<ConselhoResponseDTO> getAllConselhos(Pageable pageable) {
        return mapper.toResponse(repository.findAll(pageable));
    }

    public ConselhoResponseDTO updateConselhoEtapa(Long id, EtapasConselho etapasConselho) {
        if (etapasConselho.name().equals(EtapasConselho.RESULTADO.name())) {
            findConselhoById(id);
        }
        Conselho conselho = findConselhoById(id);
//        conselho.setEtapa(etapasConselho);
        return mapper.toResponse(repository.save(conselho));
    }
}