package session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "orders")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userId")
    private User user;
    @Column(name = "total-amount")
    private Double totalAmount;
    private String status;
}
