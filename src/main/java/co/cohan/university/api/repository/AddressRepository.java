package co.cohan.university.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import co.cohan.university.api.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> { }
