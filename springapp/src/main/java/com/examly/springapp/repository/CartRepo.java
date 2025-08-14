package com.examly.springapp.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.examly.springapp.model.Cart;
import com.examly.springapp.model.Customer;

public interface CartRepo extends JpaRepository<Cart,Long>  {

    Cart findByCustomer(Customer customer);

    
}
