package com.papabndev.jobportal.repository;

import com.papabndev.jobportal.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    // Find jobs by title containing a specific keyword
    List<Job> findByTitleContaining(String title);


}
