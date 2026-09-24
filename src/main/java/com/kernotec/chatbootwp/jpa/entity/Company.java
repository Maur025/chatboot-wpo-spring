package com.kernotec.chatbootwp.jpa.entity;

import com.kernotec.chatbootwp.common.jpa.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "companies")
public class Company extends BaseEntity {

  @Column(name = "name", nullable = false, unique = true)
  private String name;

  @Column(name = "initials", nullable = false, unique = true)
  private String initials;

  @Column(name = "who_we_are", columnDefinition = "TEXT")
  private String whoWeAre;

  @Column(name = "view", columnDefinition = "TEXT")
  private String view;

  @Column(name = "mission", columnDefinition = "TEXT")
  private String mission;

  @Column(name = "our_motivation", columnDefinition = "TEXT")
  private String ourMotivation;

  @Column(name = "our_values", columnDefinition = "TEXT")
  private String ourValues;

  @Column(name = "website")
  private String website;

  @Column(name = "email")
  private String email;

  @Column(name = "phone")
  private String phone;

  @Column(name = "address")
  private String address;

  @Column(name = "other_social_links", columnDefinition = "TEXT")
  private String otherSocialLinks;
}
