package recuperacao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

public class PartidaService {@Autowired
	private PartidaRepository PartidaRepository;
	
	public List<Partida> listarPartida(){
		return PartidaRepository.findAll();
	}

}
