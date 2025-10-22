package conselho.api.service;

import conselho.api.model.dto.mapper.TurmaMapper;
import conselho.api.model.dto.request.TurmaRequestDTO;
import conselho.api.model.dto.response.turma.TurmaResponseDTO;
import conselho.api.model.dto.specification.TurmaFiltroDTO;
import conselho.api.model.entity.Turma;
import conselho.api.repository.TurmaRepository;
import conselho.api.service.specification.TurmaSpecification;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class TurmaService {

    private final TurmaRepository turmaRepository;
    private final TurmaMapper mapper;

    public TurmaResponseDTO saveTurma(TurmaRequestDTO dto) {
        Turma turma = mapper.toTurma(dto);
        turma = turmaRepository.save(turma);
        return mapper.toResponse(turma);
    }

    public Turma buscarTurma(Long id) {
        return turmaRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Turma não encontrada"));
    }

    public TurmaResponseDTO updateTurmaById(Long id, TurmaRequestDTO dto) {
        Turma turmaExistente = buscarTurma(id);
        Turma turmaAtualizada = mapper.toTurma(dto);
        turmaAtualizada.setId(turmaExistente.getId());
        turmaAtualizada = turmaRepository.save(turmaAtualizada);
        return mapper.toResponse(turmaAtualizada);
    }

    public TurmaResponseDTO getTurmaById(Long id) {
        Turma turma = buscarTurma(id);
        return mapper.toResponse(turma);
    }

    public Page<TurmaResponseDTO> getAll(Pageable pageable, TurmaFiltroDTO filtro) {
        return mapper.toResponse(turmaRepository.findAll( TurmaSpecification.filtrar(filtro) , pageable));
    }

    public void deleteTurmaById(Long id) {
        //Arrumar isso talvez, não tá padronizado
        if (!turmaRepository.existsById(id)) {
            throw new NoSuchElementException("Turma não encontrada para deletar");
        }
        turmaRepository.deleteById(id);
    }
}
