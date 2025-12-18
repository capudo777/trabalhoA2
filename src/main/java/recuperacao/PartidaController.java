package recuperacao;

import java.util.List;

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
@RequestMapping("/api/partidas")
public class PartidaController {
	@Autowired
	PartidaRepository partidaRepository;
	
	@PutMapping("/{id}")
	public Partida atualizarPartida (@PathVariable Long id, @RequestBody Partida partida) {
		Optional<Partida> oPartida = partidaRepository.findById(id);
		if(oPartida.isPresent()) {
		Partida a = oPartida.get();
		a.setData(partida.getData());
		a.setLocal(partida.getLocal());
		return partidaRepository.save(a);
		}
		return null;
		}
	
	
	
	
	@GetMapping
	public List<Partida> listarPartida() {
		return partidaRepository.findAll();
		
	}
	
	@PostMapping
	public Partida criarPartida(@RequestBody Partida partida) {
		return partidaRepository.save(partida);
	}
	
	@DeleteMapping("/{id}")
	public void excluirPartida(@PathVariable Long id) {
		partidaRepository.deleteById(id);
	}

}



