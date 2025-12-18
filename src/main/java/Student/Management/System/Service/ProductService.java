package Student.Management.System.Service;

import Student.Management.System.Entity.Product;
import Student.Management.System.DTO.ProductDto.ProductRequest;
import Student.Management.System.Repository.ProudectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProudectRepository proudectRepository;

    public Product addProduct(ProductRequest productRequest) {
        Product product1 = new Product();
        product1.setId(productRequest.getId());
        product1.setName(productRequest.getName());
        product1.setDescription(productRequest.getDescription());
        product1.setPrice(productRequest.getPrice());
        return proudectRepository.save(product1);
    }

    public List<Product> getAllProducts() {
        return proudectRepository.findAll();
    }


    public Product updateProduct(Long id, ProductRequest productRequest) {
        Product product1 = proudectRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        product1.setName(productRequest.getName());
        product1.setDescription(productRequest.getDescription());
        product1.setPrice(productRequest.getPrice());
        return proudectRepository.save(product1);
    }


    public Product deleteProduct(Long id) {
        Product product = proudectRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        proudectRepository.delete(product);
        return product;
    }

}




