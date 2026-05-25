package session10_bai2.ptit_cntt1_it211_session10_bai2.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto.OrderDTO;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto.PaidOrderDTO;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto.UserAccountDTO;
import session10_bai2.ptit_cntt1_it211_session10_bai2.repository.OrderRepository;
import session10_bai2.ptit_cntt1_it211_session10_bai2.repository.UserRepository;
import session10_bai2.ptit_cntt1_it211_session10_bai2.service.UserAccountService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final UserAccountService userAccountService;
    private final OrderRepository orderRepository;

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(
            @PathVariable Long id
    ){
        return ResponseEntity.ok(orderRepository.getReferenceById(id));

    }

    // Tạo mới 1 đơn hàng
    @PostMapping
    public ResponseEntity<?> createANewOrder(
            @Valid @RequestBody OrderDTO orderDTO,
            BindingResult bindingResult
            ){
        if (bindingResult.hasFieldErrors()){
            Map<String, String> errors = new HashMap<>();
            bindingResult.getFieldErrors().forEach(fe -> {
                errors.put(fe.getField(), fe.getDefaultMessage());
            });
            return ResponseEntity.badRequest().body(errors);
        }
        return userAccountService.createNewOrder(orderDTO);
    }

    @PutMapping
    public ResponseEntity<?> updateOrder(
            @Valid @RequestBody PaidOrderDTO paidOrderDTO,
            BindingResult bindingResult
            ){
        if (bindingResult.hasFieldErrors()){
            Map<String, String> errors = new HashMap<>();
            bindingResult.getFieldErrors().forEach(fe -> {
                errors.put(fe.getField(), fe.getDefaultMessage());
            });
            return ResponseEntity.badRequest().body(errors);
        }
        return userAccountService.updateOrderAndPaid(paidOrderDTO);

    }
}
