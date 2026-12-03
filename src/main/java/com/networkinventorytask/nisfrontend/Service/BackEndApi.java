package com.networkinventorytask.nisfrontend.Service;

import com.networkinventorytask.nisfrontend.dto.RouterResponse;
import com.networkinventorytask.nisfrontend.dto.SitePageResponse;
import com.networkinventorytask.nisfrontend.dto.SiteResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class BackEndApi {

    private final RestClient restClient;

    public BackEndApi(@Value("${backend.api.base-url}") String baseUrl){

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public void authenticate (String username, String password) {
        restClient.get()
                .uri("/api/v1/sites?page=0&size=1")
                .headers(headers -> headers.setBasicAuth(username, password))
                .retrieve()
                .toBodilessEntity();
    }

    public SitePageResponse getSites(
            String username,
            String password,
            int page,
            int size) {

        return restClient.get()
                .uri("/api/v1/sites?page={page}&size={size}",
                        page, size)
                .headers(headers ->
                        headers.setBasicAuth(username, password))
                .retrieve()
                .body(SitePageResponse.class);
    }


    public SiteResponse getSite(
            String username,
            String password,
            Long siteId) {

        return restClient.get()
                .uri("/api/v1/sites/{id}", siteId)
                .headers(headers ->
                        headers.setBasicAuth(username, password))
                .retrieve()
                .body(SiteResponse.class);
    }

    public List<RouterResponse> getRouters(
            String username,
            String password,
            Long siteId) {

        return restClient.get()
                .uri("/api/v1/sites/{id}/routers", siteId)
                .headers(headers ->
                        headers.setBasicAuth(username, password))
                .retrieve()
                .body(new ParameterizedTypeReference<List<RouterResponse>>() {});
    }

}

