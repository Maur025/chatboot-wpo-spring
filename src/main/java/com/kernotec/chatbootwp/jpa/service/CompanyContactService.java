package com.kernotec.chatbootwp.jpa.service;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.common.jpa.service.BaseServiceImpl;
import com.kernotec.chatbootwp.jpa.entity.CompanyContact;
import com.kernotec.chatbootwp.jpa.repository.CompanyContactRepository;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyContactService extends BaseServiceImpl<CompanyContact, UUID> {

  private final CompanyContactRepository repository;

  @Override
  protected String resourceName() {
    return "Company Contact";
  }

  @Override
  protected BaseRepository<CompanyContact, UUID> repository() {
    return repository;
  }

  public List<CompanyContact> findByCompanyId(UUID companyId) {
    return repository.findByCompanyId(companyId);
  }
}
