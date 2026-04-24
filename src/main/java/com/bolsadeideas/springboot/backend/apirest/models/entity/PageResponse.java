package com.bolsadeideas.springboot.backend.apirest.models.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResponse {
    private List<?> content;
    private long totalElements;
    private int totalPages;
    private int currentPage;
    private int pageSize;
}