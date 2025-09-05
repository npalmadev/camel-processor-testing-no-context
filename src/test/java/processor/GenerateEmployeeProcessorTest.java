package processor;

import dto.Employee;
import dto.Job;
import org.apache.camel.CamelContext;
import org.apache.camel.Exchange;
import org.apache.camel.impl.DefaultCamelContext;
import org.apache.camel.support.DefaultExchange;
import org.apache.camel.support.DefaultMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class GenerateEmployeeProcessorTest {

    private GenerateEmployeeProcessor processor;
    private Exchange exchange;

    @BeforeEach
    void setUp() {
        processor = new GenerateEmployeeProcessor();
        CamelContext context = new DefaultCamelContext();
        exchange = new DefaultExchange(context);
        exchange.setIn(new DefaultMessage(exchange.getContext()));
    }

    @Test
    void process_ShouldSetEmployeeToBody_WhenAllDataIsValid() throws Exception {
        exchange.getIn().setHeader("age", 30);
        exchange.getIn().setBody(new Job("Developer", new BigDecimal("5000.00")));
        exchange.setProperty("employee", new Employee());

        processor.process(exchange);

        Employee result = exchange.getIn().getBody(Employee.class);
        assertNotNull(result);
        assertEquals(30, result.getAge());
        assertEquals("Developer", result.getJob().getTitle());
        assertEquals(new BigDecimal("5000.00"), result.getJob().getSalary());
    }

    @Test
    void process_ShouldThrowException_WhenAgeHeaderIsMissing() {
        exchange.getIn().setBody(new Job("Developer", new BigDecimal("5000.00")));
        exchange.setProperty("employee", new Employee());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> processor.process(exchange));
        assertEquals("Invalid or missing 'age' header", exception.getMessage());
    }

    @Test
    void process_ShouldThrowException_WhenAgeHeaderIsNegative() {
        exchange.getIn().setHeader("age", -5);
        exchange.getIn().setBody(new Job("Developer", new BigDecimal("5000.00")));
        exchange.setProperty("employee", new Employee());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> processor.process(exchange));
        assertEquals("Invalid or missing 'age' header", exception.getMessage());
    }

    @Test
    void process_ShouldThrowException_WhenJobBodyIsMissing() {
        exchange.getIn().setHeader("age", 30);
        exchange.setProperty("employee", new Employee());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> processor.process(exchange));
        assertEquals("Job body is missing", exception.getMessage());
    }

    @Test
    void process_ShouldThrowException_WhenEmployeePropertyIsMissing() {
        exchange.getIn().setHeader("age", 30);
        exchange.getIn().setBody(new Job("Developer", new BigDecimal("5000.00")));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> processor.process(exchange));
        assertEquals("Employee property is missing", exception.getMessage());
    }

}