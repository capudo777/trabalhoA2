package recuperacao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Jogador {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id_jogador;
	private String nome;
	private String posicao;
	private String idade;
	private String id_time;
	
	public Long getId_jogador() {
		return id_jogador;
	}
	public void setId_jogador(Long id_jogador) {
		this.id_jogador = id_jogador;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getPosicao() {
		return posicao;
	}
	public void setPosicao(String posicao) {
		this.posicao = posicao;
	}
	public String getIdade() {
		return idade;
	}
	public void setIdade(String idade) {
		this.idade = idade;
	}
	public String getId_time() {
		return id_time;
	}
	public void setId_time(String id_time) {
		this.id_time = id_time;
	}
	
	
}
