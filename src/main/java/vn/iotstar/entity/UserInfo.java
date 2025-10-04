package vn.iotstar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // username để đăng nhập
    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 150)
    private String email;

    @Column(nullable = false, length = 200)
    private String password;

    // Ví dụ: "ROLE_ADMIN,ROLE_USER"
    @Column(nullable = false, length = 200)
    private String roles;
}
