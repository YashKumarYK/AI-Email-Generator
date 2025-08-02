package com.email.writer.DTOs;

import lombok.Data;

@Data
public class EmailRequest {
    private String emailContent;
    private String tone;
}
