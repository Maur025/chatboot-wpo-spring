package com.kernotec.chatbootwp.tools;

import com.kernotec.chatbootwp.rest.dto.response.CompanyContactResponse;
import com.kernotec.chatbootwp.service.company.CompanyContactToolService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CompanyContactResponseTool {

  private final CompanyContactToolService companyContactToolService;

  @Tool(
    description = "Busca los contactos y redes sociales registrados para una empresa. Usar cuando el usuario pregunte por información de contacto o solicite el enlace/dirección de alguna red social.")
  public List<CompanyContactResponse> getCompanyContactData(@ToolParam(
    description = "Palabra clave para la busqueda, acepta el nombre o la sigla de la empresa") String keyword)
  {
    log.info("Searching for company contact data with keyword: {}", keyword);

    return companyContactToolService.getCompanyContactData(keyword);
  }
}
