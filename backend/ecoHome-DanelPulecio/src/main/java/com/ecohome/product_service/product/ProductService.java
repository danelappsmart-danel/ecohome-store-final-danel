package com.ecohome.product_service.product;

import com.ecohome.product_service.product.dto.ProductDTO;
import com.ecohome.product_service.product.mapper.ProductMapper;
import com.ecohome.product_service.user.UserEntity;
import com.ecohome.product_service.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public void saveProduct(ProductDTO request, String email) {

        UserEntity user = userRepository.findByEmail(email).orElseThrow();

        productRepository.save(ProductEntity.builder()
                .id(request.getId())
                .name(request.getName())
                .price(request.getPrice())
                .createdAt(LocalDateTime.now())
                .createdBy(user)
                .build());
    }

    public List<ProductDTO> getAll() {
        return productRepository.findAll().stream().map(ProductMapper::toDto).toList();
    }

    public Optional<ProductDTO> getProductById(Long id) {
        return productRepository.findById(id).map(ProductMapper::toDto);

    }

    public Boolean modifyProductById(Long id, ProductDTO product) {
        Optional<ProductEntity> pe = productRepository.findById(id);
        if (pe.isEmpty())
            return false;

        ProductEntity toUpdate = pe.get();
        toUpdate.setName(product.getName());
        toUpdate.setPrice(product.getPrice());
        toUpdate.setUpdatedAt(LocalDateTime.now());
        productRepository.save(toUpdate);
        return true;

    }

    public Boolean deleteProductById(Long id) {
        Optional<ProductEntity> pe = productRepository.findById(id);
        if (pe.isEmpty())
            return false;
        productRepository.deleteById(id);
        return true;
    }
}
