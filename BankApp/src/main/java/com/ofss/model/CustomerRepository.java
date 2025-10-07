package com.ofss.model;

import org.springframework.data.repository.CrudRepository;

// Here, Customer is the entity class and Integer is the data type
// of the primary key
public interface CustomerRepository extends CrudRepository<Customer, Integer> {

}
