package com.kernotec.chatbootwp.jpa.mapper;

import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.rest.dto.request.CompanyCreateRequest;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper
public interface CompanyEntityMapper {

  Company toEntity(CompanyCreateRequest request);

  List<Company> toEntity(List<CompanyCreateRequest> requestList);
}
