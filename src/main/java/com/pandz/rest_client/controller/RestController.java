package com.pandz.rest_client.controller;

import com.pandz.rest_client.model.api.PageAsteroidRes;
import com.pandz.rest_client.model.internal.ApiBaseResponse;
import com.pandz.rest_client.model.internal.Metadata;
import com.pandz.rest_client.service.RestService;
import com.pandz.rest_client.util.MetadataUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@org.springframework.web.bind.annotation.RestController
@RequiredArgsConstructor
@RequestMapping("/v1")
public class RestController {
    @Autowired
    private RestService restService;

    @GetMapping("display")
    public String displayResult(
            @RequestParam String type,
            HttpServletRequest servletRequest) {
        Metadata metadata = MetadataUtil.constructMetadata(servletRequest);
        return restService.displayResult(metadata, type);
    }

    @GetMapping("asteroid/list")
    public ResponseEntity<ApiBaseResponse<PageAsteroidRes>> getListAsteroid(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            HttpServletRequest servletRequest) {
        Metadata metadata = MetadataUtil.constructMetadata(servletRequest);
        return restService.getListAsteroid(metadata, page, size);
    }
}
