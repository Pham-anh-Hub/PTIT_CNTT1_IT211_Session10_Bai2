package session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.User;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderDTO {
    private Long id;
    @NotNull(message = "Vui lòng không để trống thông tin người dùng")
    private Long userId;

    @NotNull(message = "Vui lòng không để trống tổng thành tiền")
    @Min(value = 1)
    private Double totalAmount;
    @NotBlank(message = "Vui lòng không để trống trang thái (Khởi tạo = PENDING)")
    private String status;
}
