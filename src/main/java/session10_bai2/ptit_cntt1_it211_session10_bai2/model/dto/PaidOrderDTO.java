package session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PaidOrderDTO {
    @NotNull(message = "Không để trốnng mã đơn hàng, vui lòng kiểm tra lại")
    private Long orderId;
    @NotNull(message = "Vui lòng không để trống mã người dùng")
    private Long userId;
    @NotNull(message = "Không để trống số tiền thanh toán")
    private Double amount;
}
