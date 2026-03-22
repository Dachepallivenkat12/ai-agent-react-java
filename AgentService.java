package com.example.agent.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.Random;

@Service
public class AgentService {

    public String process(String input) {

        input = input.toLowerCase();

        // TOOL 1 → Greeting
        if (input.contains("hi") || input.contains("hello")) {
            return greetingTool();
        }

        // TOOL 2 → Calculator
        if (input.contains("calculate")) {
            String exp = input.replaceAll("[^0-9+\\-*/]", "");
            return "Result: " + calculatorTool(exp);
        }

        // TOOL 3 → Date
        if (input.contains("date") || input.contains("today")) {
            return dateTool();
        }

        // TOOL 4 → Motivation
        if (input.contains("motivate") || input.contains("sad")) {
            return motivationTool();
        }

        // DEFAULT
        return "I am not sure. Try asking something else 🙂";
    }

    private String greetingTool() {
        return "Hello! I am your AI Agent. How can I help you?";
    }

    private int calculatorTool(String exp) {

        if (exp.contains("+")) {
            String[] p = exp.split("\\+");
            return Integer.parseInt(p[0]) + Integer.parseInt(p[1]);
        }
        if (exp.contains("-")) {
            String[] p = exp.split("-");
            return Integer.parseInt(p[0]) - Integer.parseInt(p[1]);
        }
        if (exp.contains("*")) {
            String[] p = exp.split("\\*");
            return Integer.parseInt(p[0]) * Integer.parseInt(p[1]);
        }
        if (exp.contains("/")) {
            String[] p = exp.split("/");
            return Integer.parseInt(p[0]) / Integer.parseInt(p[1]);
        }

        return 0;
    }

    private String dateTool() {
        return "Today date is: " + LocalDate.now();
    }

    private String motivationTool() {
        String[] quotes = {
                "Believe in yourself!",
                "Consistency beats talent.",
                "Success is built daily.",
                "Keep going, you are doing great."
        };
        return quotes[new Random().nextInt(quotes.length)];
    }
}