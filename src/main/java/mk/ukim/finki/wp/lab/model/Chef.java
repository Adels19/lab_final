package mk.ukim.finki.wp.lab.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;

import java.util.List;


@Entity //JPA entitet
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Chef {

    @Id //primaren kluc
    @GeneratedValue(strategy = GenerationType.IDENTITY)     //id avtomatski
    private Long id;
    private String firstName;
    private String lastName;
    private String bio;

    // relacija (1 shef poveke dish)
    // koga ke povikam shef, avtomatski se vcituvaat i site Dish i site operacii se primenuvaat i na Dish
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Dish> dishes;
    private String gender;


    public Chef(Long id, String firstName, String lastName, String bio, String gender) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.bio = bio;
        this.gender = gender;
    }

    public Chef(String firstName, String lastName, String bio, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.bio = bio;
        this.gender = gender;
    }

}
