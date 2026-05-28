package com.ecohome.product_service.product;

import com.ecohome.product_service.product.dto.ProductDTO;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProdcutController {

    private final ProductService productService;

    /**
     * CreateProducts
     *
     * @param productIn
     * @return
     */
    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody ProductDTO productIn) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String role = auth.getAuthorities().iterator().next().getAuthority();
        if (!"ROLE_ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Usuario no atorizado");
        }
        try {
            validation(productIn);
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
        String email = auth.getName();
        productService.saveProduct(productIn, email);
        return ResponseEntity.status(201).body("Producto creado con exito");
    }

    /**
     * getAll
     *
     * @param request
     * @return
     */
    @GetMapping
    public List<ProductDTO> getAllProducts(HttpServletRequest request) {
        return productService.getAll();
    }

    /**
     * getProductoId
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<ProductDTO> productOpt = productService.getProductById(id);
        if (productOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Producto no disponible...");
        }
        return ResponseEntity.ok(productOpt.get());
    }

    /**
     * modifyProduct
     *
     * @param id
     * @param product
     * @return
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> modifyProductById(@PathVariable Long id, @RequestBody ProductDTO product) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String role = auth.getAuthorities().iterator().next().getAuthority();
        if (!"ROLE_ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Usuario no atorizado para ejecutar la operacion");
        }
        try {
            validation(product);
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
        Boolean isUpdatedProduct = productService.modifyProductById(id, product);
        if (isUpdatedProduct)
            return ResponseEntity.ok(204);
        else
            return ResponseEntity.status(404).body("No se puede actualizar el producto");
    }

    /**
     * deleteById
     *
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProductById(@PathVariable Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String role = auth.getAuthorities().iterator().next().getAuthority();
        if (!"ROLE_ADMIN".equals(role)) {
            return ResponseEntity.status(403).body("Usuario no atorizado para ejecutar la operacion");
        }
        Boolean isDeletedProduct = productService.deleteProductById(id);
        if (isDeletedProduct)
            return ResponseEntity.ok(204);
        else
            return ResponseEntity.status(404).body("No se puede eliminar el producto");
    }

    private void validation(ProductDTO product) {

        if (product.getName() == null || product.getName().isBlank()) {
            throw new RuntimeException("Nombre no puede ser vacío");
        }
        if (product.getPrice() == null || product.getPrice() <= 0) {
            throw new RuntimeException("El precio debe ser mayor a 0");
        }
    }
}
