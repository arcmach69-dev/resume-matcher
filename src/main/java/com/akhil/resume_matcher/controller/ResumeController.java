package com.akhil.resume_matcher.controller;

// import com.akhil.resume_matcher.entity.Resume;
// import com.akhil.resume_matcher.repository.ResumeRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/api/resume")
// public class ResumeController {

//     @Autowired
//     private ResumeRepository resumeRepository;

//     @PostMapping
//     public Resume saveResume(@RequestBody Resume resume) {
//         return resumeRepository.save(resume);
//     }

//     @GetMapping("/{userId}")
//     public Resume getResume(@PathVariable String userId) {
//         return resumeRepository.findByUserId(userId);
//     }
// }