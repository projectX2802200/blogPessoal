package SenaiIpiranga.com.blogPessoa.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SenaiIpiranga.com.blogPessoa.model.Tema;

@Repository
public interface TemaRepository extends JpaRepository<Tema, Long> {
	public List<Tema> findALLByDescricaoContainingIgnoreCase(String descricao);
	public List<Tema> findBy(long id);
}
