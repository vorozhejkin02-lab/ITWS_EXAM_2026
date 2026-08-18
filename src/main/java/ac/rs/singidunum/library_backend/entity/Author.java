package ac.rs.singidunum.library_backend.entity; 
import jakarta.persistence.*; 
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity(name = "author")
public class Author { 
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "author_id")
    private Integer id;

    @Column(name = "name",  nullable = false)
    private String name;

    @Column(name = "country")
    private String country;

    @Column(name = "birth_year")
    private Integer birthYear;
}