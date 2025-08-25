package searchengine.model;

import javax.persistence.*;

@Entity
@Table(name = "index_table") // "index" — зарезервировано в SQL
public class Index {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "page_id")
    private Page page;

    @ManyToOne(optional = false)
    @JoinColumn(name = "lemma_id")
    private Lemma lemma;

    @Column(nullable = false)
    private float rank;

    // Геттеры и сеттеры...
}