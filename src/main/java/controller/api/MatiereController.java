package controller.api;

import java.util.List;

import model.Matiere;

@RestController
@RequestMapping("/api/matieres")
public class MatiereController {
    @Autowired
    private MatiereRepository repo;

    @GetMapping
    public List<Matiere> getAll() {
        return repo.findAll();
    }
}
