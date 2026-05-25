package session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder // Giúp khởi tạo đối tượng theo cú pháp linh hoạt
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String email;
}
