package session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.User;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserAccountDTO {
    private Long id;
    @NotNull(message = "Vui lòng không để trống thông tin người dùng")
    private Long userId;
    @NotNull(message = "Vui lòng không để trống số dư")
    @Min(value = 10000, message = "Vui lòng nạp ít nhất 10.000")
    private Double balance;
}
