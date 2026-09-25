package com.kernotec.chatbootwp.service.company;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.kernotec.chatbootwp.command.CompanyCreateCmd;
import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.jpa.entity.CompanyContact;
import com.kernotec.chatbootwp.jpa.entity.CompanyService;
import com.kernotec.chatbootwp.jpa.mapper.CompanyContactEntityMapper;
import com.kernotec.chatbootwp.jpa.mapper.CompanyServiceEntityMapper;
import com.kernotec.chatbootwp.jpa.service.CompanyContactService;
import com.kernotec.chatbootwp.jpa.service.CompanyServiceService;
import com.kernotec.chatbootwp.rest.dto.request.CompanyCreateRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompanyHandlerServiceImpl implements CompanyHandlerService {

  private final CompanyCreateCmd companyCreateCmd;

  private final CompanyServiceService companyServiceService;
  private final CompanyContactService companyContactService;

  private final CompanyServiceEntityMapper companyServiceEntityMapper;
  private final CompanyContactEntityMapper companyContactEntityMapper;

  @Override
  @Transactional(propagation = Propagation.REQUIRED)
  public Company create(CompanyCreateRequest request) {
    Company company = companyCreateCmd.execute(
      CompanyCreateCmd.Request.builder()
        .name(request.name())
        .initials(request.initials())
        .whoWeAre(request.whoWeAre())
        .view(request.view())
        .mission(request.mission())
        .ourMotivation(request.ourMotivation())
        .ourValues(request.ourValues())
        .website(request.website())
        .address(request.address())
        .build());

    if (!request.services().isEmpty()) {
      List<CompanyService> companyServiceListToCreate =
        companyServiceEntityMapper.toEntity(request.services());

      companyServiceListToCreate
        .forEach(companyService -> companyService.setCompanyId(company.getId()));

      companyServiceService.saveAll(companyServiceListToCreate);
    }

    if (!request.contacts().isEmpty()) {
      List<CompanyContact> companyContactListToCreate =
        companyContactEntityMapper.toEntity(request.contacts());

      companyContactListToCreate
        .forEach(companyContact -> companyContact.setCompanyId(company.getId()));

      companyContactService.saveAll(companyContactListToCreate);
    }

    return company;
  }
}
