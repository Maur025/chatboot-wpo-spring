package com.kernotec.chatbootwp.tools;

import com.kernotec.chatbootwp.rest.dto.response.CompanyResponse;
import com.kernotec.chatbootwp.service.company.CompanyToolService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CompanyResponseTool {

  private final CompanyToolService companyToolService;

  @Tool(
    description = "Busca los datos de la empresa por nombre o sigla. Usar cuando el usuario pregunte por información de la empresa, como nombre, dirección, objetivos, vision, mision.")
  public CompanyResponse searchCompanyData(@ToolParam(
    description = "palabra clave para la busqueda, acepta el nombre o la sigla de la empresa") String keyword)
  {
    log.info("Searching for company data with keyword: {}", keyword);

    return companyToolService.searchCompanyData(keyword);
  }
}
