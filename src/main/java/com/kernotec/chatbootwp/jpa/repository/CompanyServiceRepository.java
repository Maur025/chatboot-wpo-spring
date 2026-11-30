package com.kernotec.chatbootwp.jpa.repository;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.jpa.entity.CompanyService;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyServiceRepository extends BaseRepository<CompanyService, UUID> {

  List<CompanyService> findByCompanyId(UUID companyId);
}
