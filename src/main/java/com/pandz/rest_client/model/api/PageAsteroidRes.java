package com.pandz.rest_client.model.api;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageAsteroidRes implements Serializable {
    private static final long serialVersionUID = -4363507654043683791L;
    private List<AsteroidRes> list;
    private int totalPage;
    private int totalSize;
}
