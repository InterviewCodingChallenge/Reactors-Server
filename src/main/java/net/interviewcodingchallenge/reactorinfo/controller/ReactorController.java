package net.interviewcodingchallenge.reactorinfo.controller;



import java.util.List;
import java.util.Locale;
import java.util.Optional;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import net.interviewcodingchallenge.reactorinfo.model.Reactor;
import net.interviewcodingchallenge.reactorinfo.service.ReactorService;

@Slf4j
@RequiredArgsConstructor()
@RestController
@RequestMapping("/reactor")
public class ReactorController {
    
	private final MessageSource messageSource;
	
	private final ReactorService service;

    
	@ResponseStatus(HttpStatus.OK)
	@GetMapping
	public List<Reactor> getReactors() {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName());

		return service.getReactors();
	}
	
	@ResponseStatus(HttpStatus.OK)
	@GetMapping("/{id}")
	public Optional<Reactor> getReactorById(@PathVariable String id) {
		log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + id);
		Optional<Reactor> reactor = service.getReactorById(id);
		if (reactor == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, messageSource.getMessage("messages.reactorNotFound", null, "Reactor not found", Locale.ENGLISH));
		}
		return reactor;
	}
	
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping()
    public Reactor postReactor(@Valid @RequestBody Reactor reactor, BindingResult bindingResult) {
    	log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + reactor.toString());
    	
        if (bindingResult.hasErrors()) {
        	StringBuilder errorMessages = new StringBuilder();
        	bindingResult.getAllErrors().forEach(error -> {
        		errorMessages.append(error.getDefaultMessage()  + "; ");
        	});
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, errorMessages.toString());
        }
    	
    	return service.createReactor(reactor);

    }
    
    @ResponseStatus(HttpStatus.OK)
    @PutMapping()
    public Reactor putReactor(@Valid @RequestBody Reactor reactor, BindingResult bindingResult) {
    	log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + reactor.toString());
    	
        if (bindingResult.hasErrors()) {
        	StringBuilder errorMessages = new StringBuilder();
        	bindingResult.getAllErrors().forEach(error -> {
        		errorMessages.append(error.getDefaultMessage()  + "; ");
        	});
        	throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, errorMessages.toString());
        }
    	
    	return service.replaceReactor(reactor);

    }
    
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteReactorById(@PathVariable String id) {
    	log.debug(Thread.currentThread().getStackTrace()[1].getMethodName() + " : " + id);

    	service.deleteReactorById(id);
    }

}

