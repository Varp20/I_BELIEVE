package com.prudelyuk.arizona.dto;
import java.util.List;
import lombok.Data;
@Data

public class UserWithTaskDTO   {
    private Long id;
    private String name;
    private String avatar;
    private String status;
    private List<TaskDTO> tasks;

}
