package SenaiIpiranga.com.blogPessoa.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SenaiIpiranga.com.blogPessoa.model.Postagem;

@Repository
public interface PostagemRepository extends JpaRepository<Postagem, Long> {
	public List<Postagem> findByTituloContainingIgnoreCase(String Titulo);
	
}
