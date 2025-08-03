package org.example.wp3.repository;

import org.example.wp3.entity.Drawing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DrawingRepository extends JpaRepository<Drawing, Long> {
    Drawing findByUserUsername(String username);
}
