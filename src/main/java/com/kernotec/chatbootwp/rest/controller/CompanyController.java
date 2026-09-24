package com.kernotec.chatbootwp.rest.controller;

import com.kernotec.chatbootwp.jpa.entity.Company;
import com.kernotec.chatbootwp.rest.ApiSpec.CompanySpec;
import com.kernotec.chatbootwp.rest.dto.mapper.CompanyResponseMapper;
import com.kernotec.chatbootwp.rest.dto.request.CompanyCreateRequest;
import com.kernotec.chatbootwp.rest.dto.response.CompanyResponse;
import com.kernotec.chatbootwp.service.company.CompanyHandlerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(path = CompanySpec.BASE_PATH)
@RestController
@RequiredArgsConstructor
public class CompanyController {

  private final CompanyHandlerService companyHandlerService;
  private final CompanyResponseMapper companyResponseMapper;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<CompanyResponse> createCompany(
    @RequestBody @Valid CompanyCreateRequest request)
  {
    Company company = companyHandlerService.create(request);

    return ResponseEntity.status(HttpStatus.CREATED)
      .body(companyResponseMapper.toResponse(company));
  }
}
