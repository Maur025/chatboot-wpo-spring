package com.kernotec.chatbootwp.jpa.service;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.common.jpa.service.BaseServiceImpl;
import com.kernotec.chatbootwp.jpa.entity.CompanyService;
import com.kernotec.chatbootwp.jpa.repository.CompanyServiceRepository;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyServiceService extends BaseServiceImpl<CompanyService, UUID> {

  private final CompanyServiceRepository repository;

  @Override
  protected String resourceName() {
    return "Company Service";
  }

  @Override
  protected BaseRepository<CompanyService, UUID> repository() {
    return repository;
  }

  public List<CompanyService> findByCompanyId(UUID companyId) {
    return repository.findByCompanyId(companyId);
  }
}
