package com.hostel;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/hostel-students")
@CrossOrigin
public class HostelController {
 private final HostelRepository repo;
 public HostelController(HostelRepository repo){this.repo=repo;}
 @GetMapping public List<HostelStudent> all(){return repo.findAll();}
 @GetMapping("/{id}") public HostelStudent one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));}
 @PostMapping public HostelStudent add(@RequestBody HostelStudent s){validate(s);s.setStudentId(null);return repo.save(s);}
 @PutMapping("/{id}") public HostelStudent update(@PathVariable Long id,@RequestBody HostelStudent s){
  HostelStudent old=one(id); validate(s); old.setStudentName(s.getStudentName());old.setRoomNumber(s.getRoomNumber());
  old.setAdmissionDate(s.getAdmissionDate());old.setTotalFees(s.getTotalFees());old.setFeesPaid(s.getFeesPaid());return repo.save(old);
 }
 @DeleteMapping("/{id}") public Map<String,String> delete(@PathVariable Long id){repo.delete(one(id));return Map.of("message","Student deleted");}
 @GetMapping("/room") public List<HostelStudent> room(@RequestParam String roomNo){return repo.findByRoomNumberIgnoreCase(roomNo);}
 @GetMapping("/pending") public List<HostelStudent> pending(){return repo.findByPendingFeesGreaterThan(0);}
 @GetMapping("/search") public List<HostelStudent> search(@RequestParam String name){return repo.findByStudentNameContainingIgnoreCase(name);}
 @GetMapping("/reports/paid") public List<HostelStudent> paid(){return repo.findByPendingFeesLessThanEqual(0);}
 @GetMapping("/reports/unpaid") public List<HostelStudent> unpaid(){return repo.findByPendingFeesGreaterThan(0);}
 @GetMapping("/reports/rooms") public List<Map<String,Object>> rooms(){
  Map<String,List<HostelStudent>> grouped=repo.findAll().stream().collect(Collectors.groupingBy(HostelStudent::getRoomNumber,TreeMap::new,Collectors.toList()));
  List<Map<String,Object>> result=new ArrayList<>();
  grouped.forEach((room,students)->{Map<String,Object> row=new LinkedHashMap<>();row.put("roomNumber",room);row.put("studentNames",students.stream().map(HostelStudent::getStudentName).collect(Collectors.toList()));row.put("studentCount",students.size());result.add(row);});
  return result;
 }
 @GetMapping("/summary") public Map<String,Object> summary(){
  List<HostelStudent> all=repo.findAll(); Set<String> rooms=all.stream().map(HostelStudent::getRoomNumber).collect(Collectors.toSet());
  double pending=all.stream().mapToDouble(HostelStudent::getPendingFees).sum();
  return Map.of("totalStudents",all.size(),"occupiedRooms",rooms.size(),"totalPendingFees",pending);
 }
 private void validate(HostelStudent s){
  if(s.getStudentName()==null||s.getStudentName().isBlank()||s.getRoomNumber()==null||s.getRoomNumber().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Name and room are required");
  if(!s.getStudentName().trim().matches("[\\p{L} ]+")) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Student name must contain letters and spaces only");
  if(s.getTotalFees()<0||s.getFeesPaid()<0||s.getFeesPaid()>s.getTotalFees()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Check total fees and fees paid");
 }
}
