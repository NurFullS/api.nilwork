package com.back.workback.controller;

import com.back.workback.DTO.WorkResDTO;
import com.back.workback.model.Auth;
import com.back.workback.model.Work;
import com.back.workback.repository.AuthRepository;
import com.back.workback.repository.WorkRepository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/works")
public class WorkController {

    @Autowired
    WorkRepository workRepository;

    @Autowired
    AuthRepository authRepository;

    public WorkController(WorkRepository workRepository, AuthRepository authRepository) {
        this.workRepository = workRepository;
        this.authRepository = authRepository;
    }

    @PostMapping("/create-work")
    public ResponseEntity<WorkResDTO> createWork(
            @AuthenticationPrincipal Auth currentUser,
            @RequestBody WorkResDTO request) {
        Work work = new Work();
        work.setTitle(request.getTitle());
        work.setDescription(request.getDescription());
        work.setPrice(request.getPrice());
        work.setRegion(request.getRegion());
        work.setDistrict(request.getDistrict());
        work.setPhone(request.getPhone());
        work.setUser(currentUser);

        workRepository.save(work);

        WorkResDTO response = new WorkResDTO();
        BeanUtils.copyProperties(work, response);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/all-works")
    public ResponseEntity<List<WorkResDTO>> getAllWorks() {
        List<WorkResDTO> response = new ArrayList<>();
        for (Work work : workRepository.findAll()) {
            WorkResDTO dto = new WorkResDTO();
            dto.setId(work.getId());
            dto.setTitle(work.getTitle());
            dto.setDescription(work.getDescription());
            dto.setPrice(work.getPrice());
            dto.setRegion(work.getRegion());
            dto.setDistrict(work.getDistrict());
            dto.setPhone(work.getPhone());
            dto.setCreatorName(work.getUser().getUsername());
            dto.setCreatorEmail(work.getUser().getEmail());
            response.add(dto);
        }
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete-work/{id}")
    public ResponseEntity<String> deleteWork(@PathVariable Long id,
            @AuthenticationPrincipal Auth currentUser) {
        Work work = workRepository.findById(id).orElse(null);
        if (work == null) {
            return ResponseEntity.notFound().build();
        }

        if (!work.getUser().getId().equals(currentUser.getId())) {
            return ResponseEntity.status(403).body("You are not allowed to delete this work");
        }

        workRepository.delete(work);
        return ResponseEntity.ok("Work deleted successfully");
    }

    @GetMapping("/my-works")
    public ResponseEntity<List<WorkResDTO>> getUserWorks(@AuthenticationPrincipal Auth currentUser) {
        List<WorkResDTO> response = new ArrayList<>();
        for (Work work : workRepository.findByUserId(currentUser.getId())) {
            WorkResDTO dto = new WorkResDTO();
            dto.setId(work.getId());
            dto.setTitle(work.getTitle());
            dto.setDescription(work.getDescription());
            dto.setPrice(work.getPrice());
            dto.setRegion(work.getRegion());
            dto.setDistrict(work.getDistrict());
            dto.setPhone(work.getPhone());
            dto.setCreatorName(work.getUser().getUsername());
            dto.setCreatorEmail(work.getUser().getEmail());
            response.add(dto);
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/work/{id}")
    public ResponseEntity<WorkResDTO> getWorkById(@PathVariable Long id) {
        return workRepository.findById(id)
                .map(work -> {
                    WorkResDTO dto = new WorkResDTO();
                    dto.setId(work.getId());
                    dto.setTitle(work.getTitle());
                    dto.setDescription(work.getDescription());
                    dto.setPrice(work.getPrice());
                    dto.setRegion(work.getRegion());
                    dto.setDistrict(work.getDistrict());

                    dto.setPhone(work.getPhone());

                    if (work.getUser() != null) {
                        dto.setCreatorName(work.getUser().getUsername());
                        dto.setCreatorEmail(work.getUser().getEmail());
                    }

                    return ResponseEntity.ok(dto);
                })
                .orElse(ResponseEntity.notFound().build());
    }

}
