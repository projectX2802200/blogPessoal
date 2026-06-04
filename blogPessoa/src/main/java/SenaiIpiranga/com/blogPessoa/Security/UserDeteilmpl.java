package SenaiIpiranga.com.blogPessoa.Security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import SenaiIpiranga.com.blogPessoa.model.Usuario;

public class UserDeteilmpl implements UserDetails {
	private static final long serialVersionID = 1L;
	
	private String userName;
	private String passWord;
	private List<GrantedAuthority> authorities;
	
	public UserDeteilmpl(Usuario user) {
		this.userName = user.getUsuario();
		this.passWord = user.getSenha();
	}
	
	public UserDeteilmpl() {} 
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		return null;
	}
	@Override
	public String getPassword() {
	
		return null;
	}
	@Override
	public String getUsername() {
		
		return null;
	}
	
	

}
