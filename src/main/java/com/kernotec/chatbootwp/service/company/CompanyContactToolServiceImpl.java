package com.kernotec.chatbootwp.service.company;

import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.jpa.entity.CompanyContact;
import com.kernotec.chatbootwp.jpa.service.CompanyContactService;
import com.kernotec.chatbootwp.jpa.service.CompanyService;
import com.kernotec.chatbootwp.rest.dto.response.CompanyContactResponse;
import com.kernotec.chatbootwp.rest.mapper.CompanyContactResponseMapper;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyContactToolServiceImpl implements CompanyContactToolService {

  private final CompanyService companyService;
  private final CompanyContactService companyContactService;
  private final CompanyContactResponseMapper companyContactResponseMapper;

  @Override
  public List<CompanyContactResponse> getCompanyContactData(String keyword) {
    Optional<Company> companyOptional = companyService.findByNameOrInitials(keyword);

    if (companyOptional.isEmpty()) {
      return List.of();
    }

    List<CompanyContact> companyContactList = companyContactService.findByCompanyId(
      companyOptional.get()
        .getId());

    return companyContactResponseMapper.toResponse(companyContactList);
  }
}
