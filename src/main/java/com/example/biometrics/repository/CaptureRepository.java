package com.example.biometrics.repository;

import com.example.biometrics.domain.Capture;
import com.example.biometrics.domain.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface CaptureRepository extends JpaRepository<Capture, UUID> {
	List<Capture> findBySession(Session session);

	List<Capture> findBySession_SessionId(UUID sessionId);

	List<Capture> findBySession_User_UserId(UUID userId);
}
