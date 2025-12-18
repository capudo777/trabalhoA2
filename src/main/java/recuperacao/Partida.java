package recuperacao;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Partida {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id_partida;
	private String data;
	private String local;
	private String timeCasa_id;
	private String timeVisitante_id;
	private String placarCasa;
	private String placarVisitante;
	private String status;
	public Long getId_partida() {
		return id_partida;
	}
	public void setId_partida(Long id_partida) {
		this.id_partida = id_partida;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getLocal() {
		return local;
	}
	public void setLocal(String local) {
		this.local = local;
	}
	public String getTimeCasa_id() {
		return timeCasa_id;
	}
	public void setTimeCasa_id(String timeCasa_id) {
		this.timeCasa_id = timeCasa_id;
	}
	public String getTimeVisitante_id() {
		return timeVisitante_id;
	}
	public void setTimeVisitante_id(String timeVisitante_id) {
		this.timeVisitante_id = timeVisitante_id;
	}
	public String getPlacarCasa() {
		return placarCasa;
	}
	public void setPlacarCasa(String placarCasa) {
		this.placarCasa = placarCasa;
	}
	public String getPlacarVisitante() {
		return placarVisitante;
	}
	public void setPlacarVisitante(String placarVisitante) {
		this.placarVisitante = placarVisitante;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	

}
