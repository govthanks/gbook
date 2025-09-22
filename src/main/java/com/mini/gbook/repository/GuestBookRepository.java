package com.mini.gbook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mini.gbook.entity.GuestBook;

@Repository
public interface GuestBookRepository extends JpaRepository<GuestBook, Integer>{

}