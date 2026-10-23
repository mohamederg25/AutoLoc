package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;
import java.math.*;
import java.time.*;

@Entity
@Table(name = "contrat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;

    private LocalDate dateSignature;

    private BigDecimal montantTotal;

    private boolean valide;

    @OneToMany(mappedBy = "contrat", fetch = FetchType.EAGER)
    @JsonManagedReference("contrat-paiements")
    private Set<Paiement> paiements;

    @OneToOne(mappedBy = "contrat")
    @JsonIgnore
    private Reservation reservation;
}
