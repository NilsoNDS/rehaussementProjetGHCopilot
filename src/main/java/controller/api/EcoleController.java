package controller.api;

import java.util.List;

import model.Ecole;
import repository.GestionEcolesRepository.EcoleRepository;

@RestController
@RequestMapping("/api/ecoles")
public class EcoleController {
    @Autowired
    private EcoleRepository repo;

    @GetMapping
    public List<Ecole> getAll() {
        return repo.findAll();
    }
}
