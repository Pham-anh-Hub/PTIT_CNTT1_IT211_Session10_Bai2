package session10_bai2.ptit_cntt1_it211_session10_bai2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import session10_bai2.ptit_cntt1_it211_session10_bai2.model.entity.User;
import session10_bai2.ptit_cntt1_it211_session10_bai2.repository.UserRepository;

import java.util.ArrayList;
import java.util.Arrays;

@SpringBootApplication
public class PtitCntt1It211Session10Bai2Application {

    public static void main(String[] args) {
        SpringApplication.run(PtitCntt1It211Session10Bai2Application.class, args);
    }

    @Bean
    public CommandLineRunner runner(UserRepository userRepository){
        return args -> {
            userRepository.saveAll(
                    new ArrayList<>(
                            Arrays.asList(
                                    new User(null, "nguyenvana", "nva@gmail.com"),
                                    new User(null, "nguyenthib", "ntb@gmail.com"),
                                    new User(null, "nguyenvanc", "nvc@gmail.com"),
                                    new User(null, "nguyenvand", "nvd@gmail.com")
                            )
                    )
            );
        };
    }

}
