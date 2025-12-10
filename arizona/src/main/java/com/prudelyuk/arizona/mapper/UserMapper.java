package com.prudelyuk.arizona.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.prudelyuk.arizona.enteties.Task;
import com.prudelyuk.arizona.enteties.User;
import com.prudelyuk.arizona.dto.TaskDTO;
import com.prudelyuk.arizona.dto.UserWithTaskDTO;

@Mapper (componentModel="spring")

public interface UserMapper {
    //@Mapping(target="task_list", source="tasks")
    @Mapping(target="status", source="completed")
    UserWithTaskDTO userToUserWithTaskDTO(User user);

    TaskDTO taskToTaskDTO(Task task);
}
