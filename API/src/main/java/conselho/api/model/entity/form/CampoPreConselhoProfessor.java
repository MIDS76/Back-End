package conselho.api.model.entity.form;

import conselho.api.model.entity.user.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
public class CampoPreConselhoProfessor extends CampoPreConselhoUsuario {

    @ManyToOne
    @JoinColumn(nullable = false)
    private Usuario professor;

    private String unidadeCurricular;

}
