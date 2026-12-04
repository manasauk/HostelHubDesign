package com.hostel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;
@Configuration
public class DemoData {
 @Bean CommandLineRunner loadDemoData(HostelRepository repo) {
  return args -> {
   if (repo.count() == 0) {
    HostelStudent a=new HostelStudent(); a.setStudentName("Ananya"); a.setRoomNumber("A-101"); a.setAdmissionDate(LocalDate.of(2024,6,10)); a.setTotalFees(50000); a.setFeesPaid(10000); repo.save(a);
    HostelStudent b=new HostelStudent(); b.setStudentName("Rahul"); b.setRoomNumber("A-102"); b.setAdmissionDate(LocalDate.of(2024,7,15)); b.setTotalFees(40000); b.setFeesPaid(20000); repo.save(b);
    HostelStudent c=new HostelStudent(); c.setStudentName("Priya"); c.setRoomNumber("B-201"); c.setAdmissionDate(LocalDate.of(2024,8,1)); c.setTotalFees(30000); c.setFeesPaid(26700.20); repo.save(c);
   }
  };
 }
}
