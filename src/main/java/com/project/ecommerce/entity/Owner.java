package com.project.ecommerce.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name="owner")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="owner_id")
    private Integer id;

    @Column(name="owner_name")
    private String Name;

    @Column(name="age")
    private Integer age;

    @OneToOne(mappedBy = "owner", fetch = FetchType.EAGER)
    @JsonIgnore
    private Company company;

}
