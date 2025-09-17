package com.retarus.messages.repositories;

import com.retarus.messages.models.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface MessageRepository extends JpaRepository<Message, UUID> {
    @Query("SELECT a FROM Message a WHERE a.senderId = :code")
    Message findMessage(@Param("code") String code);
}
