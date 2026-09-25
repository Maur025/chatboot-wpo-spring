package com.kernotec.chatbootwp.service.company;

import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.jpa.service.CompanyService;
import com.kernotec.chatbootwp.jpa.service.CompanyServiceService;
import com.kernotec.chatbootwp.rest.dto.response.CompanyServiceResponse;
import com.kernotec.chatbootwp.rest.mapper.CompanyServiceResponseMapper;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyServiceToolServiceImpl implements CompanyServiceToolService {

  private final CompanyService companyService;
  private final CompanyServiceService companyServiceService;
  private final CompanyServiceResponseMapper companyServiceResponseMapper;

  @Override
  public List<CompanyServiceResponse> getCompanyServiceData(String keyword) {
    Optional<Company> companyOptional = companyService.findByNameOrInitials(keyword);

    if (companyOptional.isEmpty()) {
      return List.of();
    }

    List<com.kernotec.chatbootwp.jpa.entity.CompanyService> companyServiceList = companyServiceService.findByCompanyId(
      companyOptional.get()
        .getId());

    return companyServiceResponseMapper.toResponse(companyServiceList);
  }
}
