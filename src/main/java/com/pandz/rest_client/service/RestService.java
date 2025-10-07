package com.pandz.rest_client.service;

import com.pandz.rest_client.exception.RestException;
import com.pandz.rest_client.model.api.PageAsteroidRes;
import com.pandz.rest_client.model.internal.ApiBaseResponse;
import com.pandz.rest_client.model.internal.Metadata;
import com.pandz.rest_client.util.ResponseUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import static com.pandz.rest_client.constant.GeneralConstant.*;

@Slf4j
@Service
public class RestService {
    private final RestClient restClient;

    public RestService(RestClient restClient) {
        this.restClient = restClient;
    }

    public String displayResult(Metadata metadata, String type) {
        log.info("Start display rectangle: " + type);
        String result = "";
        try {
            result = restClient.get()
                .uri(uriBuilder -> uriBuilder
                    .path("/v1/astronout/display")
                    .queryParam("type", type)
                    .build()
                )
                .retrieve()
                .body(String.class);
        } catch (Exception e) {
            log.error("Error when display result: " + e.getMessage());
            throw new RestException(ERROR_MESSAGE_SYSTEM_ERROR, RC_CODE_SYSTEM_ERROR, ERROR_DESCRIPTION_SYSTEM_ERROR);
        }
        return result;
    }

    public ResponseEntity<ApiBaseResponse<PageAsteroidRes>> getListAsteroid(Metadata metadata, int page, int size) {
        log.info("Start get list asteroid");
        PageAsteroidRes response = null;
        ParameterizedTypeReference<ApiBaseResponse<PageAsteroidRes>> paramResult = new ParameterizedTypeReference<>() {};
        try {
            ResponseEntity<ApiBaseResponse<PageAsteroidRes>> res = restClient.get()
                .uri(uriBuilder -> uriBuilder.path("/v1/asteroid/list")
                    .queryParam("page", page)
                    .queryParam("size", size)
                    .build())
                .retrieve()
                .toEntity(paramResult);

            response = res.getBody().getData();
        } catch (Exception e) {
            log.error("Error when get list asteroid: " + e.getMessage());
            throw new RestException(ERROR_MESSAGE_SYSTEM_ERROR, RC_CODE_SYSTEM_ERROR, ERROR_DESCRIPTION_SYSTEM_ERROR);
        }
        return ResponseUtil.buildHttpResponse(ResponseUtil.buildResponse(RC_CODE_SUCCESS, ERROR_MESSAGE_SUCCESS, response));
    }
}
