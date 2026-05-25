package session10_bai2.ptit_cntt1_it211_session10_bai2.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.User;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    UserAccount getUserAccountByUser(User user);
}
