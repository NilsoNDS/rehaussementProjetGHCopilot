package model;

@Entity
public class Classe {
    @Id @GeneratedValue
    private int id;
    private String nom; // Castor, Hibou, Renard Arctique, Ours, Lynx, Puma

    @ManyToOne
    private Enseignante responsable;
}
