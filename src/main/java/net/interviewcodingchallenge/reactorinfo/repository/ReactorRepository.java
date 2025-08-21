package net.interviewcodingchallenge.reactorinfo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.interviewcodingchallenge.reactorinfo.model.Reactor;


public interface ReactorRepository extends JpaRepository<Reactor, String> {
	
	
}
