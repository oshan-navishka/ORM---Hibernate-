package lk.my.entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.Order;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "person_table")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    private String name;
    private String address;

    @OneToMany(mappedBy = "person", cascade = CascadeType.PERSIST)
    private List<Orders> orders;
}
