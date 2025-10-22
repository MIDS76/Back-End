package conselho.api.repository;

import conselho.api.model.entity.conselho.Conselho;
import conselho.api.model.entity.form.CampoFormulario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FormularioRepository extends JpaRepository <CampoFormulario,Long> {

    List<CampoFormulario> findAllByConselho(Conselho conselho);

}
