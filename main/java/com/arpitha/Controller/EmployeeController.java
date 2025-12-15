package com.arpitha.Controller;

import com.arpitha.entity.Employee;
import com.arpitha.entity.User;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value ="/api")
//@Scope("singleton")
//@Scope("prototype")
//@Scope("request")
@Scope("session")
public class EmployeeController {

    @Autowired
    private User user;

    @Autowired
    Employee employee;
    public EmployeeController() {
        System.out.println("Employee controller init");
    }

    @PostConstruct
    public void init() {
        System.out.println(
                "Employee controller hashcode: " + this.hashCode() +
                        " User object hashcode: " + user.hashCode() +
                        "Employee object hashcode:"+employee.hashCode()
        );
    }

    @GetMapping("/fetchUser")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("Fetch user api");
        return ResponseEntity.status(HttpStatus.OK).body("OK");
    }
    @GetMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request){
        System.out.println("Fetch user api");
        request.getSession().invalidate();
        return ResponseEntity.status(HttpStatus.OK).body("OK");
    }
}
