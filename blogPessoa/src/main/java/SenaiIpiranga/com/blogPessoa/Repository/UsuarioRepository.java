package SenaiIpiranga.com.blogPessoa.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SenaiIpiranga.com.blogPessoa.model.Usuario;

@Repository
public interface UsuarioRepository  extends JpaRepository<Usuario, Long>{
	public List<Usuario>findALLByNomeContainingIgnoreCase(String nome);
	public Optional<Usuario>findByUsuarioAndSenha(String usuario, String senha);
	public Optional<Usuario>findByUsuario(String Usuario);
}
