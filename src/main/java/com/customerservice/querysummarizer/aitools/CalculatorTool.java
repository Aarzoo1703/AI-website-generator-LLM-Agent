package com.customerservice.querysummarizer.aitools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTool {

    @Tool(description = """
            Calculator tools performs arithmetic operations.
            Supported operations :  addition, subtraction, multiplication,
            division, remainder, and percentage.""")
    public double calculate(@ToolParam(description = "operator : add,subtract,multiply,divide,remainder,percentage")
                            String operation,
                            @ToolParam(description = "First number")
                            double a,
                            @ToolParam(description = "Second number")
                            double b) {

        System.out.println("Calculator tool invoked: "
                + operation + ", " + a + ", " + b);
        return switch (operation.toLowerCase()) {
            case "add" -> add(a, b);
            case "subtract" -> subtract(a, b);
            case "multiply" -> multiply(a, b);
            case "divide" -> divide(a, b);
            case "remainder" -> remainder(a, b);
            case "percentage" -> percentage(a, b);
            default -> throw new IllegalArgumentException("Invalid operation: " + operation);
        };
    }

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }

    public double remainder(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a % b;
    }

    public double percentage(double a, double b) {
        return (a / 100) * b;
    }
}