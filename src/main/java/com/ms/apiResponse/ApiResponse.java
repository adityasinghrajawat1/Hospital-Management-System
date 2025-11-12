package com.ms.apiResponse;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T>
{
    private Integer statusCode;
    private String message;
    private Boolean multiple;
    private T data;
}
