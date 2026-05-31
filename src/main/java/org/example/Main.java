package org.example;

public class Main {
    public static void main(String[] args) {
        GreetingService service = new GreetingService();
        Greeting greeting = new Greeting("Hello", "World");

        String json = service.toJson(greeting);
        System.out.println("Serialized: " + json);

        Greeting restored = service.fromJson(json);
        System.out.println(service.format(restored));
    }
}
