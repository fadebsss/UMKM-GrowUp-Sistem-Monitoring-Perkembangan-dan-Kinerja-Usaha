package com.growup.repo;
import com.growup.model.Business; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
import java.util.Optional;
public interface BusinessRepo extends JpaRepository<Business,Long>{
    List<Business> findByOwnerId(Long id);
    Optional<Business> findByName(String name);
}