package com.kernotec.chatbootwp.jpa.service;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.common.jpa.service.BaseServiceImpl;
import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.jpa.repository.CompanyRepository;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyService extends BaseServiceImpl<Company, UUID> {

  private final CompanyRepository repository;

  @Override
  protected String resourceName() {
    return "Company";
  }

  @Override
  protected BaseRepository<Company, UUID> repository() {
    return repository;
  }

  public Optional<Company> findByNameOrInitials(String keyword) {
    return repository.findByNameContainingIgnoreCaseOrInitialsContainingIgnoreCase(
      keyword, keyword);
  }
}
