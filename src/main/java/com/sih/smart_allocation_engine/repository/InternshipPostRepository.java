package com.sih.smart_allocation_engine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sih.smart_allocation_engine.entity.InternshipPost;

@Repository
public interface InternshipPostRepository extends JpaRepository<InternshipPost, Long> {
}