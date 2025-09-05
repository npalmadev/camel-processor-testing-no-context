package processor;

import dto.Employee;
import dto.Job;
import jakarta.enterprise.context.ApplicationScoped;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;

@ApplicationScoped
public class GenerateEmployeeProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {
        Integer age = exchange.getIn().getHeader("age", Integer.class);
        if (age == null || age < 0) {
            throw new IllegalArgumentException("Invalid or missing 'age' header");
        }

        Job job = exchange.getIn().getBody(Job.class);
        if (job == null) {
            throw new IllegalArgumentException("Job body is missing");
        }

        Employee employee = exchange.getProperty("employee", Employee.class);
        if (employee == null) {
            throw new IllegalArgumentException("Employee property is missing");
        }

        employee.setAge(age);
        employee.setJob(job);
        exchange.getIn().setBody(employee);
    }

}