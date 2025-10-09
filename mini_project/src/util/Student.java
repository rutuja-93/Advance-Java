package util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class Student {
    private int id;
    private String name;
    private String roll;
    private String address;
    private String email;
    private String phone;
    private String photo;
}