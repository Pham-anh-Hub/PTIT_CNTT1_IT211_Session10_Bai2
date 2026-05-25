package session10_bai2.ptit_cntt1_it211_session10_bai2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
