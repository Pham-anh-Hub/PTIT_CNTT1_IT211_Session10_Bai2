package session10_bai2.ptit_cntt1_it211_session10_bai2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> getUserById(Long id);
}
