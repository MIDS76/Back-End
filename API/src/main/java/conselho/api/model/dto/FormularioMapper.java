package conselho.api.model.dto;

import conselho.api.model.dto.response.form.CampoFormularioResponseDTO;
import conselho.api.model.dto.response.form.CampoPreConselhoProfessorResponseDTO;
import conselho.api.model.dto.response.form.CampoPreConselhoResponseDTO;
import conselho.api.model.dto.response.form.CampoPreConselhoUsuarioResponseDTO;
import conselho.api.model.dto.response.user.UsuarioSemTurmaDTO;
import conselho.api.model.entity.form.CampoFormulario;
import conselho.api.model.entity.form.CampoPreConselho;
import conselho.api.model.entity.form.CampoPreConselhoProfessor;
import conselho.api.model.entity.form.CampoPreConselhoUsuario;
import conselho.api.model.entity.user.Usuario;
import conselho.api.service.FormularioConselhoService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@AllArgsConstructor
@Component
public class FormularioMapper {

    private ModelMapper modelMapper;

    public CampoFormularioResponseDTO toResponse(CampoFormulario campo) {

        if (campo instanceof CampoPreConselho) {
            return modelMapper.map(campo, CampoPreConselhoResponseDTO.class);
        }
        modelMapper.typeMap(Usuario.class, UsuarioSemTurmaDTO.class);

        if (campo instanceof CampoPreConselhoUsuario) {
            return modelMapper.map(campo, CampoPreConselhoUsuarioResponseDTO.class);
        }

        return modelMapper.map(campo, CampoPreConselhoProfessorResponseDTO.class);
        }

    public List<CampoFormularioResponseDTO> toResponse(List<CampoFormulario> campos) {
        return campos.stream().map(this::toResponse).toList();
    }
}
