package lk.my.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_table")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    private String name;
    private String email;
    private String username;
    private String password;

    @OneToOne(mappedBy = "user", cascade = CascadeType.PERSIST)
    //ALL - seratama podu
    //PERSIST - data save ekedi
    //UPDATE - update
    //REMOVE - remove
    //mappedBy - send foreign key to other table
    private NIC nic;
}
