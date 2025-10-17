package model;

@Entity
public class Eleve {
    @Id @GeneratedValue
    private int id;
    private String name;
    private Date nascence;
    private String serie;

    @ElementCollection(targetClass = Matiere.class)
    @Enumerated(EnumType.STRING)
    private List<Matiere> grade;
}
