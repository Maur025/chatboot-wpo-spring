package com.kernotec.chatbootwp.service.company;

import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.jpa.service.CompanyService;
import com.kernotec.chatbootwp.rest.mapper.CompanyResponseMapper;
import com.kernotec.chatbootwp.rest.dto.response.CompanyResponse;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyToolServiceImpl implements CompanyToolService {

  private final CompanyService companyService;
  private final CompanyResponseMapper companyResponseMapper;

  @Override
  public CompanyResponse searchCompanyData(String keyword) {
    Optional<Company> companyOptional = companyService.findByNameOrInitials(keyword);
    return companyOptional.map(companyResponseMapper::toResponse)
      .orElse(null);
  }
}
