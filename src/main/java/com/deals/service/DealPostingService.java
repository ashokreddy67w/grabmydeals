package com.deals.service;

import com.deals.model.Deal;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealPostingService {

    private final CaptionService captionService;
    private final FacebookService facebookService;

    public DealPostingService(CaptionService c, FacebookService f) {
        this.captionService = c;
        this.facebookService = f;
    }

    public void postOne(Deal d) throws InterruptedException {
        String caption = captionService.build(d);
        String postId = facebookService.createPhotoPost(d.image_url, caption);

        Thread.sleep(6000); // wait before comment
        facebookService.addComment(postId, d.affiliate_link);
    }

    public void postMany(List<Deal> deals) throws InterruptedException {
        for (Deal d : deals) {
            postOne(d);
            Thread.sleep(8000 + (int)(Math.random() * 4000)); // gap between posts
        }
    }
}
//
//package com.deals.service;
//
//import com.deals.model.Deal;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class DealPostingService {
//
//    private final CaptionService captionService;
//    private final FacebookService facebookService;
//
//    public DealPostingService(CaptionService c, FacebookService f) {
//        this.captionService = c;
//        this.facebookService = f;
//    }
//
//    public void postOne(Deal d) throws InterruptedException {
//
//        String caption = captionService.build(d);
//
//        // 1. Facebook Post
//        String postId = facebookService.createPhotoPost(d.getImage_url(), caption);
//
//        Thread.sleep(4000);
//
//        // 2. Comment (affiliate link)
//        facebookService.addComment(postId, d.getAffiliate_link());
//
//        Thread.sleep(2000);
//
//        // 3. Instagram Post
//        facebookService.postToInstagram(d.getImage_url(), caption);
//    }
//
//    public void postMany(List<Deal> deals) throws InterruptedException {
//        for (Deal d : deals) {
//            postOne(d);
//            Thread.sleep(8000 + (int)(Math.random() * 4000));
//        }
//    }
//}