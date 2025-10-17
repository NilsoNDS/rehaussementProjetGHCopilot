package model;

import jakarta.persistence.*;

@Entity
public class Enseignante {
    @Id @GeneratedValue
    private int id;
    private String nom;

    @ElementCollection(targetClass = Matiere.class)
    @Enumerated(EnumType.STRING)
    private List<Matiere> grade;
    
    @Enumerated(EnumType.STRING)
    private Matiere matiere;

    @ManyToOne
    private Ecole ecole;
  
}
