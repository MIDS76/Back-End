package conselho.api.model.entity.conselho;

import conselho.api.model.entity.Turma;
import conselho.api.model.entity.user.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;

import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Conselho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Date dataInicio;

    @Column(nullable = false)
    private Date dataFim;

    @ManyToMany( cascade = {CascadeType.PERSIST , CascadeType.MERGE} )
    private List<Usuario> professores;

    @ManyToOne
    private Turma turma;

//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private EtapasConselho etapa = EtapasConselho.NAO_INICIADO;
//
//    @Column(nullable = false)
//    @OneToMany
//    private List<Usuario> alunosConversaParticular;

}
