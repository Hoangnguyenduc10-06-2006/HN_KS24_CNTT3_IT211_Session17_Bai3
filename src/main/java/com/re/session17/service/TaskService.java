package com.re.session17.service;

import org.springframework.stereotype.Service;


@Service
public class TaskService {

    public boolean isTaskOwner(
            Long taskId,
            String username
    ) {

        return username.equals("dev");
    }

    public String getTaskCreator(Long taskId) {

        return "dev";
    }
}
