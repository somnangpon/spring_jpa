package co.istad.spring_datajpa.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@NoArgsConstructor
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer id;
    private String count_rating;
    private LocalDateTime createdAt;
    private String description;
    private Float discountPercent;
    private  Boolean is_Deleted;
    private Boolean is_Published;
    private String keyword;
    private  String level;
    @Column(precision = 38,scale = 2)
    private BigDecimal price;
    private  String slug;
    private Float starRating;
    private String thumbnail;
    private String title;
    private Float totalHours;
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;
}
