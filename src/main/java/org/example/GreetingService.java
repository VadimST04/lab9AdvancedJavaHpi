package org.example;

import com.google.gson.Gson;

public class GreetingService {
    private final Gson gson = new Gson();

    public String toJson(Greeting greeting) {
        return gson.toJson(greeting);
    }

    public Greeting fromJson(String json) {
        return gson.fromJson(json, Greeting.class);
    }

    public String format(Greeting greeting) {
        return greeting.getMessage() + ", " + greeting.getRecipient() + "!";
    }
}
