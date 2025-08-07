package com.example.clientsservice.models;

import lombok.*;

import javax.persistence.*;

@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
//
@Entity
@Table(name = "users")
public class User {
    public enum Status {CREATED, ACTIVE, BLOCKED}

    public enum Role {USER, ADMIN}
    {
        status = Status.CREATED;
        role = Role.USER; // инициализатор для БД
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull
    private Integer id;
    @Column(length = 50, nullable = false, unique = true)
    @NonNull
    private String username;
    @NonNull
    @Column(nullable = false)
    private String password;
    @Column(nullable = false, unique = true)
    @NonNull
    private String email;
    @Column(nullable = false,
            columnDefinition = "int(1) default 0"
    )
    private Status status;
    @Column(nullable = false,
            //columnDefinition = "enum ('USER', 'ADMIN') default 'USER'"
            columnDefinition = "int(1) default 0"
    )
    private Role role;
}
