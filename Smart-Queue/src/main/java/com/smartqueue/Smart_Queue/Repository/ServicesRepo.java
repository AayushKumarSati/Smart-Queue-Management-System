package com.smartqueue.Smart_Queue.Repository;

import com.smartqueue.Smart_Queue.Entity.Services;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicesRepo extends JpaRepository<Services, Long> {

    //exits by service name
    boolean existsByServiceNameIgnoreCase(String serviceName);


}
