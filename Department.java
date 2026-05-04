package isgb.lig.miniprojet.Model;



import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_department")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Department implements Serializable {

    @Id
    @Column(name = "pk_department")
    private Integer idDepartment;

    @Column(name = "cl_name")
    private String name;

    @ManyToOne
    @JoinColumn(name = "school_PK_school")
    @JsonIgnore
    private School school;
}