package recuperacao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;


public class JogadorService {
	
	@Autowired
	private JogadorRepository JogadorRepository;
	
	public List<Jogador> listarJogadores(){
		return JogadorRepository.findAll();
	}

}
