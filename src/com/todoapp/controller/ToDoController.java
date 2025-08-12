package com.todoapp.controller;

import com.todoapp.model.Task;
import com.todoapp.model.TaskManager;
import com.todoapp.view.ToDoView;

import javax.swing.*;

public class ToDoController {
    private TaskManager model;
    private ToDoView view;

    public ToDoController(TaskManager model, ToDoView view) {
        this.model = model;
        this.view = view;

        model.loadTasks();
        refreshTaskList();

        view.addButton.addActionListener(e -> {
            String taskText = view.taskInput.getText().trim();
            if (!taskText.isEmpty()) {
                model.addTask(new Task(taskText));
                view.taskInput.setText("");
                refreshTaskList();
            } else {
                JOptionPane.showMessageDialog(view, "Task cannot be empty");
            }
        });

        view.deleteButton.addActionListener(e -> {
            int index = view.taskList.getSelectedIndex();
            if (index != -1) {
                model.deleteTask(index);
                refreshTaskList();
            } else {
                JOptionPane.showMessageDialog(view, "Select a task to delete");
            }
        });

        view.editButton.addActionListener(e -> {
            int index = view.taskList.getSelectedIndex();
            if (index != -1) {
                Task selectedTask = model.getTasks().get(index);
                String newText = JOptionPane.showInputDialog(view, "Edit Task:", selectedTask.getDescription());
                if (newText != null && !newText.trim().isEmpty()) {
                    model.editTask(index, newText.trim());
                    refreshTaskList();
                }
            } else {
                JOptionPane.showMessageDialog(view, "Select a task to edit");
            }
        });
    }

    private void refreshTaskList() {
        view.taskListModel.clear();
        for (Task task : model.getTasks()) {
            view.taskListModel.addElement(task);
        }
    }
}
