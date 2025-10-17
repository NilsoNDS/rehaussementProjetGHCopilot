package controller.api;

import java.util.List;

import model.Enseignante;
import repository.GestionEcolesRepository.EnseignanteRepository;

@RestController
@RequestMapping("/api/enseignantes")
public class EnseignanteController {
    @Autowired
    private EnseignanteRepository repo;

    @GetMapping
    public List<Enseignante> getAll() {
        return repo.findAll();
    }
}