package controller.api;

import java.util.List;

import model.Classe;
import repository.GestionEcolesRepository.ClasseRepository;

@RestController
@RequestMapping("/api/classes")
public class ClasseController {
    @Autowired
    private ClasseRepository repo;

    @GetMapping
    public List<Classe> getAll() {
        return repo.findAll();
    }
}
