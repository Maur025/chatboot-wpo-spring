package com.kernotec.chatbootwp.service.company;

import com.kernotec.chatbootwp.rest.dto.response.CompanyContactResponse;
import java.util.List;

public interface CompanyContactToolService {

  List<CompanyContactResponse> getCompanyContactData(String keyword);
}
