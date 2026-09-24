package com.kernotec.chatbootwp.jpa.repository;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.jpa.entity.CompanyContact;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyContactRepository extends BaseRepository<CompanyContact, UUID> {

  List<CompanyContact> findByCompanyId(UUID companyId);
}
