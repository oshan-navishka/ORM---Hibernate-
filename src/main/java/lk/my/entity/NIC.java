package lk.my.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "nic_table")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class NIC {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nicNumber;

    @OneToOne
    private User user;
}
