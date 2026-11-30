package com.kernotec.chatbootwp.service.company;

import com.kernotec.chatbootwp.rest.dto.response.CompanyServiceResponse;
import java.util.List;

public interface CompanyServiceToolService {

  List<CompanyServiceResponse> getCompanyServiceData(String keyword);
}
