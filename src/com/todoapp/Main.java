package com.todoapp;

import com.todoapp.model.TaskManager;
import com.todoapp.view.ToDoView;
import com.todoapp.controller.ToDoController;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            TaskManager model = new TaskManager();
            ToDoView view = new ToDoView();
            new ToDoController(model, view);
            view.setVisible(true);
        });
    }
}
