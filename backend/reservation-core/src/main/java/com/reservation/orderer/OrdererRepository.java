package com.reservation.orderer;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

@SuppressWarnings("NullableProblems")
public interface OrdererRepository extends CrudRepository<Orderer, Long> {
    //TODO Zrobić metodę do pobierania wszsytkich użytkowników, którzy maja ten adres email
      @Query(value = "SELECT or.email FROM orderers or where or.email like :email", nativeQuery = true)
      Optional <Orderer> findByEmail(@Param("email") final String email);
}
