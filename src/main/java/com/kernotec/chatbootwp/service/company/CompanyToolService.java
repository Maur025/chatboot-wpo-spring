package com.kernotec.chatbootwp.service.company;

import com.kernotec.chatbootwp.rest.dto.response.CompanyResponse;

public interface CompanyToolService {

  CompanyResponse searchCompanyData(String keyword);
}
