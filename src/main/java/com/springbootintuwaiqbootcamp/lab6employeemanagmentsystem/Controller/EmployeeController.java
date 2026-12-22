package com.springbootintuwaiqbootcamp.lab6employeemanagmentsystem.Controller;

import com.springbootintuwaiqbootcamp.lab6employeemanagmentsystem.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.lab6employeemanagmentsystem.Model.Employee;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee-management")
public class EmployeeController {

    ArrayList<Employee> employeeArrayList = new ArrayList<>();

    @GetMapping("/employees")
    public ResponseEntity<?> getAllEmplyees(){
        return ResponseEntity.status(200).body(employeeArrayList);
    }

    @PostMapping("/add-employee")
    public ResponseEntity<?> addEmployee(@RequestBody @Valid Employee employee, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        employeeArrayList.add(employee);
        return ResponseEntity.status(201).body(new ApiResponse("The employee added successfully"));
    }

    @PutMapping("/update-employee/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable String  id, @RequestBody @Valid Employee employee, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        for (Employee e : employeeArrayList){
            if (e.getID().equalsIgnoreCase(id)){
                employeeArrayList.set(employeeArrayList.indexOf(e),employee);
                return ResponseEntity.status(200).body(new ApiResponse("Updated successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Employee not found!"));
    }

    @DeleteMapping("/delete-employee/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id){
        for (Employee employee : employeeArrayList){
            if (employee.getID().equalsIgnoreCase(id)){
                employeeArrayList.remove(employee);
                return ResponseEntity.status(200).body(new ApiResponse("Deleted successfully"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Employee not found"));
    }

    @GetMapping("/search-by-position/{position}")
    public ResponseEntity<?> searchByPosition(@PathVariable String position){
        ArrayList<Employee> searchList = new ArrayList<>();

        if (!position.equalsIgnoreCase("supervisor") && !position.equalsIgnoreCase("coordinator")){
            return ResponseEntity.status(400).body(new ApiResponse("The entered position is invalid must be one of ( supervisor / coordinator)"));
        }

        for (Employee employee : employeeArrayList){
            if (employee.getPosition().equalsIgnoreCase(position)){
                searchList.add(employee);
            }
        }

        if (searchList.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("Empolyee/s not found!"));
        }

        return ResponseEntity.status(200).body(searchList);
    }


    @GetMapping("search-by-age-range/{min}/{max}")
    public ResponseEntity<?> getEmployeesByAgeRange(@PathVariable int min, @PathVariable int max){
        ArrayList<Employee> employeesInRange = new ArrayList<>();

        if (min > max){
            return ResponseEntity.status(400).body(new ApiResponse("Min value cannot be larger than max value"));
        }
        if (min <= 25){
            return ResponseEntity.status(400).body(new ApiResponse("The min value must be at least 26 or above"));
        }

        for (Employee employee : employeeArrayList){
            if (employee.getAge() >= min && employee.getAge() <= max){
                employeesInRange.add(employee);
            }
        }
        if (employeesInRange.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("The Employee/s in the specific range not found!"));
        }
        return ResponseEntity.status(200).body(employeesInRange);

    }


    @PutMapping("/apply-for-annual-leave/{id}")
    public ResponseEntity<?> applyForAnnualLeave(@PathVariable String id){
        for (Employee employee : employeeArrayList){
            if (employee.getID().equalsIgnoreCase(id)){
                //complete
                if (employee.isOnLeave()){
                    return ResponseEntity.status(400).body(new ApiResponse("The employee is on leave"));
                }
                if (employee.getAnnualLeave() < 1){
                    return ResponseEntity.status(400).body(new ApiResponse("The employee not has enough annual leave"));
                }
                employee.setOnLeave(true);
                employee.setAnnualLeave(employee.getAnnualLeave() - 1);
                return ResponseEntity.status(200).body(new ApiResponse("Applied for annual leave"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Employee not found"));
    }

    @GetMapping("/employees-without-annual-leaves")
    public ResponseEntity<?> getEmployeesWithoutAnnualLeaves(){
        ArrayList<Employee> employeesWithNoAnnualLeava = new ArrayList<>();

        for (Employee employee : employeeArrayList){
            if (employee.getAnnualLeave() == 0){
                employeesWithNoAnnualLeava.add(employee);
            }
        }

        if (employeesWithNoAnnualLeava.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("Empolyee/s not found!"));
        }

        return ResponseEntity.status(200).body(employeesWithNoAnnualLeava);
    }


    @PutMapping("/promote-employee/{supervisorID}/{employeeID}")
    public ResponseEntity<?> promoteEmployee(@PathVariable String supervisorID, @PathVariable String employeeID){
        for (Employee supervisorEmployee : employeeArrayList){

            if (supervisorEmployee.getID().equalsIgnoreCase(supervisorID)){

                if (!supervisorEmployee.getPosition().equalsIgnoreCase("supervisor")){
                    return ResponseEntity.status(400).body(new ApiResponse("The requester is not supervisor"));
                }

                for (Employee employee : employeeArrayList){
                    if (employee.getID().equalsIgnoreCase(employeeID)){
                        if (!employee.getPosition().equalsIgnoreCase("coordinator")){
                            return ResponseEntity.status(400).body(new ApiResponse("The position's employee is not coordinator must be it"));
                        }
                        if (employee.getAge() < 30){
                            return ResponseEntity.status(400).body(new ApiResponse("The employee's age is smaller than 30"));
                        }
                        if (employee.isOnLeave()){
                            return ResponseEntity.status(400).body(new ApiResponse("The employee on leave"));
                        }

                        employee.setPosition("supervisor");
                        return ResponseEntity.status(200).body(new ApiResponse("Promoted successfully"));
                    }
                }
                return ResponseEntity.status(404).body(new ApiResponse("The employee is not found!"));
            }

        }
        return ResponseEntity.status(404).body(new ApiResponse("The requester is not found!"));
    }
}
