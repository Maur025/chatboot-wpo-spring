package com.kernotec.chatbootwp.service.company;

import com.kernotec.chatbootwp.command.CompanyCreateCmd;
import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.jpa.entity.CompanyService;
import com.kernotec.chatbootwp.jpa.mapper.CompanyServiceEntityMapper;
import com.kernotec.chatbootwp.jpa.service.CompanyServiceService;
import com.kernotec.chatbootwp.rest.dto.request.CompanyCreateRequest;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CompanyHandlerServiceImpl implements CompanyHandlerService {

  private final CompanyCreateCmd companyCreateCmd;
  private final CompanyServiceEntityMapper companyServiceEntityMapper;
  private final CompanyServiceService companyServiceService;

  @Override
  @Transactional(propagation = Propagation.REQUIRED)
  public Company create(CompanyCreateRequest request) {
    Company company = companyCreateCmd.execute(CompanyCreateCmd.Request.builder()
      .name(request.name())
      .initials(request.initials())
      .whoWeAre(request.whoWeAre())
      .view(request.view())
      .mission(request.mission())
      .ourMotivation(request.ourMotivation())
      .ourValues(request.ourValues())
      .website(request.website())
      .email(request.email())
      .phone(request.phone())
      .address(request.address())
      .otherSocialLinks(request.otherSocialLinks())
      .build());

    List<CompanyService> companyServiceListToCreate = companyServiceEntityMapper.toEntity(
      request.services());

    companyServiceListToCreate.forEach(
      companyService -> companyService.setCompanyId(company.getId()));

    companyServiceService.saveAll(companyServiceListToCreate);

    return company;
  }
}
