package model;

@Entity
public class Ecole {
    @Id @GeneratedValue
    private int id;
    private String nom;
    private String adresse;

    @OneToMany
    private List<Enseignante> enseignantes;

    @OneToMany
    private List<Eleve> eleves;

    @OneToMany
    private List<Classe> classes;
}

