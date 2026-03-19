package com.NearPro.NearPro.controller;

import com.NearPro.NearPro.dto.ProviderDTO;
import com.NearPro.NearPro.entity.ProviderProfile;
import com.NearPro.NearPro.service.ProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/providers")
public class ProviderController {

    @Autowired
    ProviderService providerService;

    @GetMapping
    public List<ProviderDTO> getAllProviders() {
        return providerService.getAllProviders();
    }

    @GetMapping("/{id}")
    public ProviderDTO getProviderById(@PathVariable int id) {
        return providerService.getProviderById(id);
    }

    @GetMapping("/search")
    public List<ProviderDTO> searchBySkill(
            @RequestParam String skill) {
        return providerService.searchBySkill(skill);
    }

    @PostMapping
    public ProviderProfile createProfile(
            @RequestBody ProviderProfile profile) {
        return providerService.createProfile(profile);
    }

    @PutMapping("/{id}")
    public ProviderProfile updateProvider(
            @PathVariable int id,
            @RequestBody ProviderProfile profile) {
        return providerService.updateProvider(id, profile);
    }

    @DeleteMapping("/{id}")
    public String deleteProvider(@PathVariable int id) {
        providerService.deleteProvider(id);
        return "Provider Deleted!";
    }
}
