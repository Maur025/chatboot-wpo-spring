package com.kernotec.chatbootwp.tools;

import com.kernotec.chatbootwp.rest.dto.response.CompanyServiceResponse;
import com.kernotec.chatbootwp.service.company.CompanyServiceToolService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CompanyServiceResponseTool {

  private final CompanyServiceToolService companyServiceToolService;

  @Tool(
    description = "Busca los servicios registrados para la empresa. Usar cuando el usuario pregunte por información relacionada a los servicios que ofrecen, o quiera conocer mas al respecto sobre los sevicios.")
  public List<CompanyServiceResponse> getCompanyServiceData(@ToolParam(
    description = "Palabra clave para la busqueda, acepta el nombre o la sigla de la empresa") String keyword)
  {
    log.info("Searching for company service data with keyword: {}", keyword);

    return companyServiceToolService.getCompanyServiceData(keyword);
  }
}
