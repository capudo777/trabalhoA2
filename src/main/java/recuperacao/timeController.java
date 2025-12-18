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
@RequestMapping("/api/times")
public class timeController {
	
		@Autowired
		TimeRepository timeRepository;
		
		@PutMapping("/{id}")
		public Time atualizarTime (@PathVariable Long id, @RequestBody Time time) {
			Optional<Time> oTime = timeRepository.findById(id);
			if(oTime.isPresent()) {
			Time i = oTime.get();
			i.setCidade(time.getCidade());
			i.setAno_de_fundacao(time.getAno_de_fundacao());
			i.setNome(time.getNome());
			return timeRepository.save(i);
			}
			return null;
		    }
		
		@GetMapping
		public List<Time> listarTime() {
			return timeRepository.findAll();
		}
		
		@PostMapping
		public Time criarInstrutor(@RequestBody Time time) {
			return timeRepository.save(time);
		}
		
		@DeleteMapping("/{id}")
		public void excluirTime(@PathVariable Long id) {
			timeRepository.deleteById(id);
		}
	

}
