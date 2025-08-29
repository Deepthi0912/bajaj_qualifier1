package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        RestTemplate restTemplate = new RestTemplate();

        // Step 1: Call generateWebhook API
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> body = new HashMap<>();
        body.put("name", "John Doe");
        body.put("regNo", "20323");   // your regNo
        body.put("email", "john@example.com");

        ResponseEntity<Map> response = restTemplate.postForEntity(url, body, Map.class);

        if (response.getStatusCode() == HttpStatus.OK) {
            Map<String, Object> respBody = response.getBody();
            if (respBody != null) {
                String webhookUrl = (String) respBody.get("webhook");
                String accessToken = (String) respBody.get("accessToken");

                // Step 2: Prepare your final SQL query
                // Question 1 is for odd regNo (20323 is odd)
                String finalSql = "SELECT ... ;"; // replace with actual query once solved

                // Step 3: Submit the final query
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.set("Authorization", accessToken);

                Map<String, String> queryBody = new HashMap<>();
                queryBody.put("finalQuery", finalSql);

                HttpEntity<Map<String, String>> entity = new HttpEntity<>(queryBody, headers);

                ResponseEntity<String> submitResp = restTemplate.postForEntity(webhookUrl, entity, String.class);

                System.out.println("Submission response: " + submitResp.getBody());
            }
        } else {
            System.out.println("Failed to generate webhook. Status: " + response.getStatusCode());
        }
    }
}
