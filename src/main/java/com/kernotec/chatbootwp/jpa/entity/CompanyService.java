package com.kernotec.chatbootwp.jpa.entity;

import com.kernotec.chatbootwp.common.jpa.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "company_services", uniqueConstraints = @UniqueConstraint(name = "uk_company_id_name",
                                                                        columnNames = {"company_id",
                                                                          "name"}))
public class CompanyService extends BaseEntity {

  @Column(name = "company_id", nullable = false)
  private UUID companyId;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;
}
