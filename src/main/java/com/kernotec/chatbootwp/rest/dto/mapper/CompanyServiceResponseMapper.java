package com.kernotec.chatbootwp.rest.dto.mapper;

import com.kernotec.chatbootwp.jpa.entity.CompanyService;
import com.kernotec.chatbootwp.rest.dto.response.CompanyServiceResponse;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper
public interface CompanyServiceResponseMapper {

  CompanyServiceResponse toResponse(CompanyService companyService);

  List<CompanyServiceResponse> toResponse(List<CompanyService> companyServiceList);
}
