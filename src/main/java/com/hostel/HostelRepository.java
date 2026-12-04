package com.hostel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface HostelRepository extends JpaRepository<HostelStudent,Long> {
 List<HostelStudent> findByRoomNumberIgnoreCase(String roomNumber);
 List<HostelStudent> findByPendingFeesGreaterThan(double amount);
 List<HostelStudent> findByPendingFeesLessThanEqual(double amount);
 List<HostelStudent> findByStudentNameContainingIgnoreCase(String name);
}
