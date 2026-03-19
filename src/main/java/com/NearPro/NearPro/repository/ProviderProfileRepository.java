package com.NearPro.NearPro.repository;

import com.NearPro.NearPro.entity.ProviderProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProviderProfileRepository
                 extends JpaRepository<ProviderProfile, Integer> {
    List<ProviderProfile> findBySkillContaining(String skill);
}