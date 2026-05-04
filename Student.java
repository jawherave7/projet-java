package isgb.lig.miniprojet.Model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_student")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student implements Serializable {

    @Id
    @Column(name = "PK_Student")
    private Integer idStudent;

    @Column(name = "cl_name_school")
    private String name;

    @Column(name = "cl_birthdate")
    private Date birthDate;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_PK_ADDRESS")
    private Address address;

    @ManyToOne
    @JoinColumn(name = "school_PK_school")
    @JsonIgnore
    private School school;
}