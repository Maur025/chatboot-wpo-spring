package com.kernotec.chatbootwp.rest.mapper;

import com.kernotec.chatbootwp.jpa.entity.CompanyContact;
import com.kernotec.chatbootwp.rest.dto.response.CompanyContactResponse;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper
public interface CompanyContactResponseMapper {

  CompanyContactResponse toResponse(CompanyContact companyContact);

  List<CompanyContactResponse> toResponse(List<CompanyContact> companyContactList);
}
