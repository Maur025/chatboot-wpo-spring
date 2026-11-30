package com.kernotec.chatbootwp.service.company;

import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.rest.dto.request.CompanyCreateRequest;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;

@Validated
public interface CompanyHandlerService {

  Company create(@Valid CompanyCreateRequest request);
}
