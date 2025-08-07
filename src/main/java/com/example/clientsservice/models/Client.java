package com.example.clientsservice.models;

import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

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
@Table(name = "clients")
public class Client {
    public enum Gender {
        NONE, MALE, FEMALE
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull
    private Integer id;
    @Column(length = 50, nullable = false)
    @NonNull
    private String surname;
    @Column(length = 50, nullable = false)
    @NonNull
    private String name;
    @Column(length = 50, nullable = false)
    @NonNull
    private String patronymic;
    @Column(columnDefinition = "date")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NonNull
    private LocalDate birthDate;
    @Column(nullable = false, columnDefinition = "int(1) default 0")
    @NonNull
    private Gender gender;
    @Column(length = 50, nullable = false, unique = true)
    @NonNull
    private String email;
    //////
    @OneToOne(
            fetch = FetchType.EAGER, // иницилизироваться зависимые поля когда обращаешься к нему нужно транзакция,
            cascade = CascadeType.ALL
    )
    @JoinColumn(
            //foreignKey = @ForeignKey(name = "fk_addresses_id")
            columnDefinition = "address_id int "
    )
    /*@OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id") */
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Address address;

    @OneToMany(mappedBy = "client", fetch = FetchType.LAZY, cascade = CascadeType.ALL)  //один клиент несколько телефонов
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private Set<Phone> phones;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "clients_accounts",
            joinColumns = @JoinColumn( // структура таблицы связи
                    name = "client_id",
                    nullable = false,
                    //referencedColumnName = "id", //ссылаемся на столбец
                    foreignKey = @ForeignKey(name = "FK_clients")
            ),
            inverseJoinColumns = @JoinColumn(
                    //table = "accounts",
                    name = "account_id",
                    nullable = false,
                    //referencedColumnName = "id",
                    foreignKey = @ForeignKey(name = "FK_accounts")
            )
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Account> accounts;
}
