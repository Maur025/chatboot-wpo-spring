package com.kernotec.chatbootwp.command;

import com.kernotec.chatbootwp.common.command.AbstractTransactionalRequiredCommand;
import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.jpa.service.CompanyService;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CompanyCreateCmd extends
  AbstractTransactionalRequiredCommand<CompanyCreateCmd.Request, Company>
{

  private final CompanyService companyService;

  @Override
  protected Company run(Request request) {
    var company = new Company();

    company.setName(request.name());
    company.setInitials(request.initials());
    company.setWhoWeAre(request.whoWeAre());
    company.setView(request.view());
    company.setMission(request.mission());
    company.setOurMotivation(request.ourMotivation());
    company.setOurValues(request.ourValues());
    company.setWebsite(request.website());
    company.setEmail(request.email());
    company.setPhone(request.phone());
    company.setAddress(request.address());
    company.setOtherSocialLinks(request.otherSocialLinks());

    return companyService.save(company);
  }

  @Builder
  public record Request(@NotNull String name, @NotNull String initials, String whoWeAre,
                        String view, String mission, String ourMotivation, String ourValues,
                        String website, String email, String phone, String address,
                        String otherSocialLinks)
  {

  }
}