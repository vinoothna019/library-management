package com.library.management.repository;

import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

import com.library.management.model.Book;

@Repository
public interface BookRepository extends CassandraRepository<Book, String> {

}
