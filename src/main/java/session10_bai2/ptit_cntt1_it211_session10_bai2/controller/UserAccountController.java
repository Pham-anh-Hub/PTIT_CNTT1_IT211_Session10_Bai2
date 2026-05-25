package session10_bai2.ptit_cntt1_it211_session10_bai2.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.dto.UserAccountDTO;
import session10_bai2.ptit_cntt1_it211_session10_bai2.repository.UserRepository;
import session10_bai2.ptit_cntt1_it211_session10_bai2.service.UserAccountService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user-accounts")
@RequiredArgsConstructor
public class UserAccountController {
    private final UserAccountService userAccountService;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<?> getAllUser (){
        return ResponseEntity.ok(userRepository.findAll());
    }


    // registerUserACcount
    @PostMapping
    public ResponseEntity<?> createUserAccount(
            @Valid @RequestBody UserAccountDTO userAccountDTO,
            BindingResult bindingResult
    ){

        if (bindingResult.hasFieldErrors()){
            Map<String, String> errors = new HashMap<>();
            bindingResult.getFieldErrors().forEach(fe -> {
                errors.put(fe.getField(), fe.getDefaultMessage());
            });
            return ResponseEntity.badRequest().body(errors);
        }
        return userAccountService.createUserAccount(userAccountDTO);
    }
}
