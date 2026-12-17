package co.istad.spring_datajpa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "students")
public class Student {
    @Id
    @Column(nullable = false,unique = true)
    private String user_id;
    @Column
    private String biography;
    @Column
    private  String facebook_link;
    @Column
    private String git_link;
    @Column
    private String major;
    @Column
    private String phone_num;
    @Column
    private String university;
}
