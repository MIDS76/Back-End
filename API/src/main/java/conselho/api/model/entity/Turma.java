package conselho.api.model.entity;

import conselho.api.model.entity.conselho.Conselho;
import conselho.api.model.entity.user.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Turma {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String codigoTurma;

    @Column(nullable = false)
    private String nomeCurso;

    @ManyToMany (mappedBy = "turmas" , cascade = {CascadeType.PERSIST , CascadeType.MERGE})
    private List<Usuario> usuarios;

    @OneToMany(mappedBy = "turma" , orphanRemoval = true , cascade = {CascadeType.PERSIST , CascadeType.MERGE})
    private List<Conselho> conselhos;

}
