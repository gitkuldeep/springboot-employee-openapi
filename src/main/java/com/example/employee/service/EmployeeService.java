package com.example.employee.service;
import com.example.employee.dto.*;
import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.exception.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import java.util.*;
@Service
@Transactional
public class EmployeeService {
    private final EmployeeRepository repository;
    public EmployeeService(EmployeeRepository repository) { this.repository=repository; }
    public EmployeeResponse add(EmployeeRequest request) {
        if(repository.existsByEmail(email(request))) throw duplicate();
        return response(repository.saveAndFlush(apply(new Employee(),request)));
    }
    @Transactional(readOnly=true)
    public List<EmployeeResponse> findAll() { return repository.findAll().stream().map(this::response).toList(); }
    @Transactional(readOnly=true)
    public EmployeeResponse findById(Long id) { return response(find(id)); }
    public EmployeeResponse update(Long id,EmployeeRequest request) {
        Employee employee=find(id);
        if(repository.existsByEmailAndIdNot(email(request),id)) throw duplicate();
        return response(repository.saveAndFlush(apply(employee,request)));
    }
    public void delete(Long id) { repository.delete(find(id)); }
    private Employee find(Long id) { return repository.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,"Employee not found: "+id)); }
    private ApiException duplicate() { return new ApiException(HttpStatus.CONFLICT,"Email already exists"); }
    private String email(EmployeeRequest r) { return r.email().toLowerCase(Locale.ROOT); }
    private Employee apply(Employee e,EmployeeRequest r) { e.name=r.name(); e.email=email(r); e.department=r.department(); e.salary=r.salary(); return e; }
    private EmployeeResponse response(Employee e) { return new EmployeeResponse(e.id,e.name,e.email,e.department,e.salary); }
}
