package conselho.api.repository;

import conselho.api.model.entity.SalaChat;
import conselho.api.model.entity.user.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SalaChatRepository extends JpaRepository<SalaChat, Long> {
    @Query("SELECT s FROM SalaChat s WHERE size(s.usuarios) = 2 AND :usuario1 MEMBER OF s.usuarios AND :usuario2 MEMBER OF s.usuarios")
    Optional<SalaChat> findByUsuariosExatamenteDois(@Param("usuario1") Usuario usuario1, @Param("usuario2") Usuario usuario2);

    List<SalaChat> findAllByUsuariosIn(List<Usuario> usuarios);
}
