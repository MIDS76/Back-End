package conselho.api.service;

import conselho.api.model.dto.FormularioMapper;
import conselho.api.model.dto.response.form.CampoFormularioResponseDTO;
import conselho.api.model.entity.form.CampoFormulario;
import conselho.api.model.entity.form.CampoPreConselhoProfessor;
import conselho.api.model.entity.form.CampoPreConselhoUsuario;
import conselho.api.repository.FormularioRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@AllArgsConstructor
@Service
public class FormularioConselhoService {

    private final FormularioRepository repository;
    private final ConselhoService conselhoService;
    private final FormularioMapper mapper;

    public CampoFormularioResponseDTO registrarCampo(CampoFormulario camposFormulario) {
        CampoFormulario cf = findCampoExemplo(camposFormulario);
        if (cf != null) {
            camposFormulario.setId(cf.getId());
        }
        return mapper.toResponse(repository.save(camposFormulario));
    }

    public CampoFormularioResponseDTO getCampoUsuario(CampoFormulario camposFormulario) {
        CampoFormulario campoFormulario = findCampoExemplo(camposFormulario);
        if (campoFormulario == null) {
            throw new NoSuchElementException("Campo de formulario nao encontrado");
        }
        return mapper.toResponse(campoFormulario);
    }

    public CampoFormulario findCampoExemplo(CampoFormulario camposFormulario) {
        if (!(camposFormulario instanceof CampoPreConselhoUsuario original)) {
            return null;
        }

        CampoPreConselhoUsuario novo;
        if (original instanceof CampoPreConselhoProfessor originalProfessor) {
            CampoPreConselhoProfessor novoProfessor = new CampoPreConselhoProfessor();
            novoProfessor.setProfessor(originalProfessor.getProfessor());
            novoProfessor.setUnidadeCurricular(originalProfessor.getUnidadeCurricular());
            novo = novoProfessor;
        } else {
            novo = new CampoPreConselhoUsuario();
        }

        novo.setUsuario(original.getUsuario());
        novo.setConselho(original.getConselho());

        return repository.findBy(
                Example.of(novo),
                query -> query.sortBy(Sort.by(Sort.Direction.DESC, "id")).first()
        ).orElse(null);
    }

    public List<CampoFormularioResponseDTO> getAllCamposFormularioByConselho(Long conselhoId) {
        List<CampoFormulario> campos = repository.findAllByConselho(conselhoService.findConselhoById(conselhoId));
        return mapper.toResponse(campos);
    }

    public CampoFormulario findCampoFormularioById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Campo de formulario nao encontrado"));
    }

    public CampoFormularioResponseDTO getCampoFormularioById(Long id) {
        return mapper.toResponse(findCampoFormularioById(id));
    }

    public void deleteCampoFormularioById(Long id) {
        CampoFormulario campo = findCampoFormularioById(id);
        repository.delete(campo);
    }

    public CampoFormularioResponseDTO updateCampoFormularioById(Long id, CampoFormulario campo) {
        findCampoFormularioById(id);
        campo.setId(id);
        return mapper.toResponse(repository.save(campo));
    }
}
