package com.papabndev.jobportal.service;

import com.papabndev.jobportal.model.Job;
import com.papabndev.jobportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    // !pas besoin de @Transactional ici ni de definir save()  car JpaRepository gère déjà les transactions de base (CRUD)
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(Long id) {
        Optional<Job> job = jobRepository.findById(id);
        return job.orElseThrow(() -> new RuntimeException("Job not found"));
    }

    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }

    public List<Job> findJobsByTitle(String title) {
        return jobRepository.findByTitleContaining(title);
    }

   

 
}


