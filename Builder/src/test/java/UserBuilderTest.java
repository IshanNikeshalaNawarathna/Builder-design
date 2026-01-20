import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("User Builder Test")
public class UserBuilderTest {

    @Test
    @DisplayName("Test UserBuilder Creation")
    void testUserBuilder() {
        UserBuilder user = new UserBuilder.Builder()
                .firstName("Test First Name")
                .lastName("Test Last Name")
                .email("testemail@gmail.com")
                .build();

                assertEquals("Test First Name", user.getFirstName());
                assertEquals("Test Last Name", user.getLastName());
                assertEquals("testemail@gmail.com", user.getEmail());
    }

}
