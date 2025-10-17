package controller.api;

import java.util.List;

import model.Eleve;
import repository.GestionEcolesRepository.EleveRepository;

@RestController
@RequestMapping("/api/eleves")
public class EleveController {
    @Autowired
    private EleveRepository repo;

    @GetMapping
    public List<Eleve> getAll() {
        return repo.findAll();
    }
}
