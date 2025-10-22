package conselho.api.model.entity.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import conselho.api.model.entity.Mensagem;
import conselho.api.model.entity.SalaChat;
import conselho.api.model.entity.Turma;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.List;

@Builder
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UsuarioRoles role;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @ManyToMany
    private List<Turma> turmas;

    @OneToMany(mappedBy = "remetente" , orphanRemoval = true , cascade = {CascadeType.DETACH})
    @JsonIgnore
    @ToString.Exclude
    private List<Mensagem> mensagensEnviadas;

    @OneToMany(mappedBy = "destinatario" , orphanRemoval = true , cascade = {CascadeType.DETACH})
    @JsonIgnore
    @ToString.Exclude
    private List<Mensagem> mensagensRecebidas;


    @ManyToMany(mappedBy = "usuarios" , cascade = CascadeType.ALL)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JsonIgnore
    @ToString.Exclude
    private List<SalaChat> salasChat;

}
