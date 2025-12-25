package com.example.CURD_BE_MDB.Repository;
import com.example.CURD_BE_MDB.Model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeRepository extends MongoRepository<Employee, String>{
}
