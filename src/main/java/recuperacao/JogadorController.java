package recuperacao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/jogadores")
public class JogadorController {
	@Autowired
	JogadorRepository jogadorRepository;
	
	@PutMapping("/{id}")
	public Jogador atualizarJogador (@PathVariable Long id, @RequestBody Jogador jogador) {
		Optional<Jogador> oJogador = jogadorRepository.findById(id);
		if(oJogador.isPresent()) {
		Jogador a = oJogador.get();
		a.setNome(jogador.getNome());
		a.setIdade(jogador.getIdade());
		return jogadorRepository.save(a);
		}
		return null;
		}
	
	
	@GetMapping
	public List<Jogador> listarJogador() {
		return jogadorRepository.findAll();
		
	}
	
	@PostMapping
	public Jogador criarJogador(@RequestBody Jogador jogador) {
		return jogadorRepository.save(jogador);
	}
	
	@DeleteMapping("/{id}")
	public void excluirJogador(@PathVariable Long id) {
		jogadorRepository.deleteById(id);
	}

}
