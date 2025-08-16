package com.example.biometrics.repository;

import com.example.biometrics.domain.Session;
import com.example.biometrics.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface SessionRepository extends JpaRepository<Session, UUID> {
	List<Session> findByUser(User user);

	List<Session> findByUser_UserId(UUID userId);
}
