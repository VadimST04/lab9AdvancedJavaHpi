package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GreetingServiceTest {

    private final GreetingService service = new GreetingService();

    @Test
    void toJson_producesValidJson() {
        Greeting greeting = new Greeting("Hello", "World");
        String json = service.toJson(greeting);
        assertTrue(json.contains("Hello"));
        assertTrue(json.contains("World"));
    }

    @Test
    void fromJson_restoresObject() {
        String json = "{\"message\":\"Hi\",\"recipient\":\"Java\"}";
        Greeting greeting = service.fromJson(json);
        assertEquals("Hi", greeting.getMessage());
        assertEquals("Java", greeting.getRecipient());
    }

    @Test
    void format_returnsFormattedString() {
        Greeting greeting = new Greeting("Hello", "World");
        assertEquals("Hello, World!", service.format(greeting));
    }
}
