package com.kernotec.chatbootwp.rest.dto.mapper;

import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.rest.dto.response.CompanyResponse;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper
public interface CompanyResponseMapper {

  CompanyResponse toResponse(Company company);

  List<CompanyResponse> toResponse(List<Company> companyList);
}
