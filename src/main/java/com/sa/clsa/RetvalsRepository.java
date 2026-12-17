package com.sa.clsa;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface RetvalsRepository extends JpaRepository<Retvals, Integer> {

}