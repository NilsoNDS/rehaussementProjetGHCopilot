package repository;

public class GestionEcolesRepository {
	public interface EleveRepository extends JpaRepository<Eleve, Integer> {}
	public interface EnseignanteRepository extends JpaRepository<Enseignante, Integer> {}
	public interface ClasseRepository extends JpaRepository<Classe, Integer> {}
	public interface EcoleRepository extends JpaRepository<Ecole, Integer> {}
}
