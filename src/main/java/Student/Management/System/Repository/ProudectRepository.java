package Student.Management.System.Repository;

import Student.Management.System.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProudectRepository extends JpaRepository<Product,Long>{


}
