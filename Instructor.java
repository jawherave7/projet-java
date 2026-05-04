package isgb.lig.miniprojet.Model;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_instructor")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Instructor implements Serializable {

    @Id
    @Column(name = "pk_Instructor")
    private Integer idInstructor;

    @Column(name = "name_Instructor")
    private String name;

    @ManyToOne
    @JoinColumn(name = "school_PK_school")
    @JsonIgnore
    private School school;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "t_instructor_t_course",
            joinColumns = @JoinColumn(name = "instructors_pk_Instructor"),
            inverseJoinColumns = @JoinColumn(name = "courses_pk_course")
    )
    private List<Course> courses;
}