package com.example.employee.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="employees", uniqueConstraints=@UniqueConstraint(name="uk_employee_email", columnNames="email"))
public class Employee {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    public Long id;
    @Column(nullable=false) public String name;
    @Column(nullable=false) public String email;
    @Column(nullable=false) public String department;
    @Column(nullable=false, precision=14, scale=2) public BigDecimal salary;
}
