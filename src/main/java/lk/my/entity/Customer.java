package lk.my.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "customer_table")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder  // builder design pattern

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    @Column(name = "cus_name", nullable = false)

    private String name;
    private String address;
    private String test;


}
