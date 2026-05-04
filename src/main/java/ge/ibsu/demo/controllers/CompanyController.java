package ge.ibsu.demo.controllers;

import ge.ibsu.demo.entities.Department;
import ge.ibsu.demo.entities.Employee;
import ge.ibsu.demo.repositories.DepartmentRepository;
import ge.ibsu.demo.repositories.EmployeeRepository;
import ge.ibsu.demo.repositories.EmployeeSummary;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public CompanyController(DepartmentRepository deptRepo, EmployeeRepository empRepo) {
        this.departmentRepository = deptRepo;
        this.employeeRepository = empRepo;
    }

    @GetMapping("/departments")
    public List<Department> getAllDepartments() {
        return departmentRepository.findAllWithEmployeesEagerly();
    }

    @GetMapping("/employees/summary")
    public List<EmployeeSummary> getEmployeeSummaries() {
        return employeeRepository.findAllBy();
    }

    // დეპარტამენტის შექმნა
    @PostMapping("/departments")
    public Department createDepartment(@RequestBody Department department) {
        return departmentRepository.save(department);
    }

    // თანამშრომლის შექმნა
    @PostMapping("/employees")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }
}