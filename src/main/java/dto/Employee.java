package dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee {

    private Long userId;
    private String name;
    private String lastName;
    private  int age;
    private String address;
    private Job job;

}