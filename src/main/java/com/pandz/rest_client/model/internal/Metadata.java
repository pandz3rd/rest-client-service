package com.pandz.rest_client.model.internal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Metadata implements Serializable {
    private static final long serialVersionUID = -2380089311929648030L;
    private String ipAddress;
    private String userAgent;
    private String channel;
    private String appVersion;
    private String signature;
    private String timestamp;
    private String requestId;
    private String bearerToken;
}
