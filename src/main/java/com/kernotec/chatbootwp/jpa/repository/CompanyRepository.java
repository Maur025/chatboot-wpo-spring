package com.kernotec.chatbootwp.jpa.repository;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.jpa.entity.Company;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyRepository extends BaseRepository<Company, UUID> {

  Optional<Company> findByNameContainingIgnoreCaseOrInitialsContainingIgnoreCase(String name,
    String initials);
}
