package com.example.clientsservice.models;


import lombok.*;
import org.apache.catalina.LifecycleState;
import org.springframework.boot.context.properties.bind.DefaultValue;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
//
@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull
    private Long id;
    @Column(columnDefinition = "int default 0", nullable = false)
    @NonNull
    private int amount;
    @Column(nullable = false)
    private LocalDate expiryDate;
    //
    //
    @ManyToMany(mappedBy = "accounts", fetch = FetchType.EAGER) // за связь отвичает  поле accounts внутри clienta
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Client> clients;
}
