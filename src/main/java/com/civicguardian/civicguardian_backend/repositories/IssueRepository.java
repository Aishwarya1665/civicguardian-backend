package com.civicguardian.civicguardian_backend.repositories;

import com.civicguardian.civicguardian_backend.entities.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {
}
