package session10_bai2.ptit_cntt1_it211_session10_bai2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto.OrderDTO;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto.PaidOrderDTO;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto.UserAccountDTO;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.Order;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.User;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.UserAccount;
import session10_bai2.ptit_cntt1_it211_session10_bai2.repository.OrderRepository;
import session10_bai2.ptit_cntt1_it211_session10_bai2.repository.UserAccountRepository;
import session10_bai2.ptit_cntt1_it211_session10_bai2.repository.UserRepository;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserAccountService {
    private final UserRepository userRepository;
    private final UserAccountRepository userAccountRepository;
    private final OrderRepository orderRepository;

    public void checkUserExist(Long userId){
        Optional<User> targetUser = userRepository.getUserById(userId);
        if (targetUser.isEmpty()) {
            log.warn("Không tìm thấy người dùng có id {}", userId);
        }
    }


    // Khởi tạo tài khoản thanh toán (UserAccount) cho người dùng.
    public ResponseEntity<?> createUserAccount(UserAccountDTO userAccountDTO) {
        Optional<User> targetUser = userRepository.getUserById(userAccountDTO.getUserId());
        if (targetUser.isEmpty()) {
            checkUserExist(userAccountDTO.getUserId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID người dùng chưa tồn tại, vui lòng kiểm tra lại");
        }
        UserAccount accountExist = userAccountRepository.getUserAccountByUser(targetUser.get());
        if (accountExist != null){
            log.warn("Tạo mới tài khoản không thành công vì người dùng {} đã đăng ký trước đó ", targetUser.get().getUsername());
            return ResponseEntity.unprocessableContent().body("Tài khoản người dùng " + targetUser.get().getUsername() + " đã tồn tại");
        }
        UserAccount userAccountCreated = userAccountRepository.save(new UserAccount(null, targetUser.get(), userAccountDTO.getBalance()));
        log.info("Tạo mới tài khoản thành công với mã người dùng {} và số dư {}", userAccountDTO.getUserId(), userAccountDTO.getBalance());
        return ResponseEntity.status(HttpStatus.CREATED).body(userAccountCreated);
    }

    // Tạo mới một đơn hàng ở trạng thái PENDING.
    public ResponseEntity<?> createNewOrder(OrderDTO orderDTO) {
        Optional<User> targetUser = userRepository.getUserById(orderDTO.getUserId());

        if (targetUser.isEmpty()) {
            checkUserExist(orderDTO.getUserId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID người dùng chưa tồn tại, vui lòng kiểm tra lại");
        }
        Order newOrder = Order.builder().id(null).user(targetUser.get()).totalAmount(orderDTO.getTotalAmount()).status("PENDING").build();
        orderRepository.save(newOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(newOrder);
    }

    // Xử lý trừ tiền và cập nhật đơn hàng
    // Xử lý logic trừ tiền tài khoản và cập nhật trạng thái đơn hàng.
    @Transactional
    public ResponseEntity<?> updateOrderAndPaid(PaidOrderDTO paidOrderDTO){
        Optional<User> targetUser = userRepository.getUserById(paidOrderDTO.getUserId());
        if (targetUser.isEmpty()){
            checkUserExist(paidOrderDTO.getUserId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID người dùng chưa tồn tại, vui lòng kiểm tra lại");
        }
        UserAccount userAccount = userAccountRepository.getUserAccountByUser(targetUser.get());
        if (userAccount == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Người dùng không tồn tại, vui lòng kiểm tra lại");
        }
        if (userAccount.getBalance() < paidOrderDTO.getAmount() || userAccount.getBalance() <= 0){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Số dư không đủ để thanh toán đơn hàng");
        }

        try{
            if (paidOrderDTO.getAmount() == 9999){
                throw new RuntimeException("Đứt kết nối DB");
            }
            Order targetOrder = orderRepository.getReferenceById(paidOrderDTO.getOrderId());
            if (targetOrder.getStatus().equals("PAID")){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Đơn hàng đã được thanh toán trước đó");
            }
            userAccount.setBalance(userAccount.getBalance() - paidOrderDTO.getAmount());
            targetOrder.setTotalAmount(targetOrder.getTotalAmount() - paidOrderDTO.getAmount());
            targetOrder.setStatus("PAID");
            userAccountRepository.save(userAccount);
            orderRepository.save(targetOrder);
            log.info("Thanh toán thành công");
        } catch (RuntimeException e) {
            log.error("Lỗi: Có lỗi khi thanh toán - {}", e.getMessage() );
            return ResponseEntity.badRequest().body("Lỗi: Có lỗi khi thanh toán - " + e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.OK).body("Thanh toán thành công");
    }


}
