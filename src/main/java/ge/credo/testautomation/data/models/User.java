package ge.credo.testautomation.data.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    private int id;
    private String name;
    private int age;
    private String gender;

    public boolean isValid() {
        return id > 0
                && name != null && !name.isEmpty()
                && age > 0 && age < 150
                && ("male".equals(gender) || "female".equals(gender));
    }
}