package com.kernotec.chatbootwp.jpa.mapper;

import com.kernotec.chatbootwp.jpa.entity.CompanyContact;
import com.kernotec.chatbootwp.rest.dto.request.CompanyContactCreateRequest;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper
public interface CompanyContactEntityMapper {

  CompanyContact toEntity(CompanyContactCreateRequest request);

  List<CompanyContact> toEntity(List<CompanyContactCreateRequest> requestList);
}
