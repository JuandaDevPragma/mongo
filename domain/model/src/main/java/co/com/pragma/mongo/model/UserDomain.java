package co.com.pragma.mongo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Domain model representing a user in the system.
 * <p>
 * This is the business representation decoupled from persistence concerns.
 * It is used by use cases and adapters to exchange user information.
 */
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDomain {
    /**
     * User first name.
     */
    private String name;
    /**
     * User last name or family name.
     */
    private String lastName;
    /**
     * Contact email address.
     */
    private String email;
    /**
     * User age in years.
     */
    private Integer age;
}
