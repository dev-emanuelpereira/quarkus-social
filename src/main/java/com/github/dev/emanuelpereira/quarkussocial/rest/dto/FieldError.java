package com.github.dev.emanuelpereira.quarkussocial.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
public class FieldError {
    private String field;
    private String message;

}
