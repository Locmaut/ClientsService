package com.example.clientsservice.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Table(name = "addresses")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NonNull
    private Integer id;
    @Column(nullable = false)
    @NonNull
    private String region; //область
    @Column(nullable = false)
    @NonNull
    private String district; //район
    @Column(nullable = false)
    @NonNull
    private String city; //город
    @Column(nullable = false)
    @NonNull
    private String street; //улица
    @Column(nullable = false)
    @NonNull
    private String house; //номер дома
    @NonNull
    private String apartment; //квартира
    //
    @OneToOne(mappedBy = "address", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(foreignKey = @ForeignKey(name = "FK_addresses_clients"))
   /* @OneToOne(mappedBy = "address", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "client_id", referencedColumnName = "id")*/
/*  @OneToOne(mappedBy = "address", fetch = FetchType.LAZY, cascade = CascadeType.ALL)*/
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    private Client client;


}
