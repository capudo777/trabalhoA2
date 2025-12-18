package recuperacao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Time {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id_time;
	private String nome;
	private String cidade;
	private String ano_de_fundacao;
	
	public Long getId_time() {
		return id_time;
	}
	public void setId_time(Long id_time) {
		this.id_time = id_time;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCidade() {
		return cidade;
	}
	public void setCidade(String cidade) {
		this.cidade = cidade;
	}
	public String getAno_de_fundacao() {
		return ano_de_fundacao;
	}
	public void setAno_de_fundacao(String ano_de_fundacao) {
		this.ano_de_fundacao = ano_de_fundacao;
	}
	

	
	

}
