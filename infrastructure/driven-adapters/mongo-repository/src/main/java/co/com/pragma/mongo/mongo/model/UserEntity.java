package co.com.pragma.mongo.mongo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * MongoDB document that represents a user in the persistence layer.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "usuarios")
public class UserEntity {

    /** Database identifier. */
    @Id
    private String id;
    /** User first name. */
    private String name;
    /** User last name. */
    private String lastName;
    /** Contact email address. */
    private String email;
    /** Age in years. */
    private Integer age;
}
