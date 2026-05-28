package com.ecohome.product_service.user;

import com.ecohome.product_service.product.ProductRepository;
import com.ecohome.product_service.user.dto.UserStatsDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @GetMapping("/me/stats")
    public UserStatsDTO getMyStats(
            Authentication auth) {

        String email = auth.getName();

        UserEntity user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        Long totalProducts =
                productRepository
                        .countProductsByUserId(
                                user.getId());

        return UserStatsDTO.builder()
                .username(
                        user.getUsername())
                .productCount(
                        totalProducts)
                .build();
    }
}
