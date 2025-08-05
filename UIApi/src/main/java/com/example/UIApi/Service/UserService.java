package com.example.UIApi.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class UserService {

    public List<Map<String, Object>> fetchAllUsers() {
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://dummyjson.com/users";

        Map<String, Object> response = restTemplate.getForObject(url, Map.class);
        return (List<Map<String, Object>>) response.get("users");
    }
}
