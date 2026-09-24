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
@Table(name = "company_contacts",
       uniqueConstraints = @UniqueConstraint(name = "uk_company_id_value",
                                             columnNames = {"company_id", "value"}))
public class CompanyContact extends BaseEntity {

  @Column(name = "company_id", nullable = false)
  private UUID companyId;

  @Column(name = "label", nullable = false)
  private String label;

  @Column(name = "value", nullable = false)
  private String value;

  @Column(name = "type", nullable = false)
  private String type;
}
