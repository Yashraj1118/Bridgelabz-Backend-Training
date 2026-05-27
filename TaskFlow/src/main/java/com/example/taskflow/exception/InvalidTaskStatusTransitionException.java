package com.example.taskflow.exception;

public class InvalidTaskStatusTransitionException
        extends TaskManagementException {
    public InvalidTaskStatusTransitionException(
            String from, String to) {
        super("TASK_004",
                "Invalid status transition: "
                        + from + " → " + to,
                "from=" + from + " to=" + to);
    }
}