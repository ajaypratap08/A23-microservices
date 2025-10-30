package com.example.A12_Spring_data_Rest.repo;

import com.example.A12_Spring_data_Rest.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer> {
//        List<JobPost> findBypostProfileContainingOrPostDescContaining(String postProfile, String postDesc);
}
