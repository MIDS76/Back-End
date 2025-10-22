package conselho.api.model.entity.form;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
public class CampoPreConselho extends CampoFormulario {

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String descricao;
}
