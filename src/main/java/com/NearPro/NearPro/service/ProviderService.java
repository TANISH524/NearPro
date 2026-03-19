package com.NearPro.NearPro.service;

import com.NearPro.NearPro.dto.ProviderDTO;
import com.NearPro.NearPro.dto.UserDTO;
import com.NearPro.NearPro.entity.ProviderProfile;
import com.NearPro.NearPro.exception.NotFoundException;
import com.NearPro.NearPro.repository.ProviderProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProviderService {

    @Autowired
    ProviderProfileRepository providerRepo;

    public ProviderDTO convertToDTO(ProviderProfile p) {
        ProviderDTO dto = new ProviderDTO();
        dto.setId(p.getId());
        dto.setSkill(p.getSkill());
        dto.setBio(p.getBio());
        dto.setRating(p.getRating());
        dto.setPricePerHour(p.getPricePerHour());
        dto.setVerified(p.isVerified());

        if (p.getUser() != null) {
            UserDTO userDTO = new UserDTO();
            userDTO.setId(p.getUser().getId());
            userDTO.setName(p.getUser().getName());
            userDTO.setEmail(p.getUser().getEmail());
            userDTO.setPhone(p.getUser().getPhone());
            userDTO.setRole(p.getUser().getRole());
            userDTO.setLocation(p.getUser().getLocation());
            dto.setUser(userDTO);
        }
        return dto;
    }

    public ProviderProfile createProfile(ProviderProfile profile) {
        return providerRepo.save(profile);
    }

    public List<ProviderDTO> searchBySkill(String skill) {
        return providerRepo.findBySkillContaining(skill)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ProviderDTO> getAllProviders() {
        return providerRepo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ProviderDTO getProviderById(int id) {
        ProviderProfile p = providerRepo.findById(id)
                .orElseThrow(() ->
                new NotFoundException(
                "Provider not found with id: " + id));
        return convertToDTO(p);
    }

    public ProviderProfile updateProvider(
                           int id, ProviderProfile profile) {
        providerRepo.findById(id)
                .orElseThrow(() ->
                new NotFoundException(
                "Provider not found with id: " + id));
        profile.setId(id);
        return providerRepo.save(profile);
    }

    public void deleteProvider(int id) {
        providerRepo.findById(id)
                .orElseThrow(() ->
                new NotFoundException(
                "Provider not found with id: " + id));
        providerRepo.deleteById(id);
    }
}