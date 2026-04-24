package com.deals.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class FacebookService {

    @Value("${facebook.page.id}")
    private String pageId;

    @Value("${facebook.page.token}")
    private String pageToken;

    private final RestTemplate rt = new RestTemplate();

    // Create photo post → returns post_id
    public String createPhotoPost(String imageUrl, String caption) {
        String url = "https://graph.facebook.com/v19.0/" + pageId + "/photos";

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("url", imageUrl);
        body.add("caption", caption);
        body.add("access_token", pageToken);

        String resp = rt.postForObject(url, body, String.class);
        // quick parse (ok for now)
        return resp.split("\"post_id\":\"")[1].split("\"")[0];
    }

    public void addComment(String postId, String message) {
        String url = "https://graph.facebook.com/v19.0/" + postId + "/comments";

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("message", message);
        body.add("access_token", pageToken);

        rt.postForObject(url, body, String.class);
    }
}
//
//
//package com.deals.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Service
//public class FacebookService {
//
//    @Value("${facebook.page.id}")
//    private String pageId;
//
//    @Value("${facebook.page.token}")
//    private String pageToken;
//
//    @Value("${instagram.user.id}")
//    private String igUserId;
//
//    private final RestTemplate rest = new RestTemplate();
//
//    // 🔹 Facebook Page Post
//    public String createPhotoPost(String imageUrl, String caption) {
//        String url = "https://graph.facebook.com/v25.0/" + pageId + "/photos";
//
//        Map<String, String> body = new HashMap<>();
//        body.put("url", imageUrl);
//        body.put("caption", caption);
//        body.put("access_token", pageToken);
//
//        Map response = rest.postForObject(url, body, Map.class);
//
//        return (String) response.get("post_id");
//    }
//
//    // 🔹 Comment on post
//    public void addComment(String postId, String message) {
//        String url = "https://graph.facebook.com/v25.0/" + postId + "/comments";
//
//        Map<String, String> body = new HashMap<>();
//        body.put("message", message);
//        body.put("access_token", pageToken);
//
//        rest.postForObject(url, body, String.class);
//    }
//
//    // 🔹 Instagram Post (2-step)
//    public void postToInstagram(String imageUrl, String caption) throws InterruptedException {
//
//        // Step 1: Create media
//        String createUrl = "https://graph.facebook.com/v25.0/" + igUserId + "/media";
//
//        Map<String, String> createBody = new HashMap<>();
//        createBody.put("image_url", imageUrl);
//        createBody.put("caption", caption);
//        createBody.put("access_token", pageToken);
//
//        Map response = rest.postForObject(createUrl, createBody, Map.class);
//        String creationId = (String) response.get("id");
//
//        Thread.sleep(3000); // required delay
//
//        // Step 2: Publish
//        String publishUrl = "https://graph.facebook.com/v25.0/" + igUserId + "/media_publish";
//
//        Map<String, String> publishBody = new HashMap<>();
//        publishBody.put("creation_id", creationId);
//        publishBody.put("access_token", pageToken);
//
//        rest.postForObject(publishUrl, publishBody, String.class);
//    }
//}