package net.interviewcodingchallenge.reactorinfo.service;


import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.interviewcodingchallenge.reactorinfo.model.Reactor;
import net.interviewcodingchallenge.reactorinfo.repository.ReactorRepository;

@Slf4j
@RequiredArgsConstructor
@Service
@Transactional
public class ReactorService {
	
	private final MessageSource messageSource;
	
	private final ReactorRepository repository;
	
	/**
	 * Retrieve all Reactors
	 * @return List<Reactor>
	 */
	public List<Reactor> getReactors() {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName());

		return repository.findAll();
	}
	
	/**
	 * Retrieve an Reactor by its id
	 * @param id
	 * @return
	 */
	public Optional<Reactor> getReactorById(String id) {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + id);

		return repository.findById(id);
	}
	
	/**
	 * Creates a new Reactor
	 * @param Reactor
	 * @return Reactor
	 */
	@Transactional(readOnly = false, propagation = Propagation.REQUIRES_NEW, isolation = Isolation.SERIALIZABLE)
	public Reactor createReactor(Reactor reactor) {
		
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + reactor.getId());
		/*
		 * A new Reactor will not yet have a version number
		 */
		reactor.setVersion(null);
		return repository.save(reactor);
	}
	
	/**
	 * Replaces an Reactor
	 * @param Reactor
	 * @return Reactor
	 */
	@Transactional(readOnly = false, propagation = Propagation.REQUIRES_NEW, isolation = Isolation.SERIALIZABLE)
	public Reactor replaceReactor(Reactor reactor) {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + reactor.getId());

		Optional<Reactor> returnedReactor = repository.findById(reactor.getId());
		if (!returnedReactor.isPresent()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, messageSource.getMessage("messages.ReactorNotFound", null, "Reactor not found", Locale.ENGLISH));
		}
		return repository.save(reactor);
	}
	
	/**
	 * Delete an Reactor by its 
	 * @param 
	 * @return
	 */
	@Transactional(readOnly = false, propagation = Propagation.REQUIRES_NEW, isolation = Isolation.SERIALIZABLE)
	public void deleteReactorById(String id) {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + id);

		repository.deleteById(id);
	}
	

}
