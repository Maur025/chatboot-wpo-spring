package com.kernotec.chatbootwp.jpa.mapper;

import com.kernotec.chatbootwp.jpa.entity.CompanyService;
import com.kernotec.chatbootwp.rest.dto.request.CompanyServiceCreateRequest;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper
public interface CompanyServiceEntityMapper {

  CompanyService toEntity(CompanyServiceCreateRequest request);

  List<CompanyService> toEntity(List<CompanyServiceCreateRequest> requestList);
}
