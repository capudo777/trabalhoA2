package recuperacao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

public class TimeService {
	
	@Autowired
	private TimeRepository instrutorRepository;
	
	public List<Time> listarInstrutor() {
		return instrutorRepository.findAll();
	}

}
