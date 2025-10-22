package conselho.api.model.entity.form;

import conselho.api.model.entity.conselho.Conselho;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class CampoFormulario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false , columnDefinition = "TEXT")
    private String pontosFortes;

    @Column(nullable = false , columnDefinition = "TEXT")
    private String oportunidadesMelhoria;

    @Column(nullable = false , columnDefinition = "TEXT")
    private String sugestoes;

    @ManyToOne
    @JoinColumn(name = "conselho_id", nullable = false)
    private Conselho conselho;

}
