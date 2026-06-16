package org.codingwallah.demo.repository.PollRepository.java;


import org.codingwallah.demo.model.Poll;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PollRepository extends JpaRepository<Poll, Long> {
}