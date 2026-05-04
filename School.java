package isgb.lig.miniprojet.Model;


import java.io.Serializable;
import java.util.List;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_school")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class School implements Serializable {

    @Id
    @Column(name = "PK_school")
    private Integer idSchool;

    @Column(name = "cl_name_school")
    private String name;

    @Transient
    private Integer phone;

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL)
    private List<Department> departments;

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL)
    private List<Student> students;

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL)
    private List<Instructor> instructors;
}