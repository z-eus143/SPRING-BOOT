package com.app.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.app.model.Library;

@Repository
public interface LibraryRepository extends CrudRepository<Library, Integer> {
	// Add custom query methods if needed, e.g.,
	// List<Library> findByName(String name);
}
