package com.deals.controller;

import com.deals.model.Deal;
import com.deals.service.DealPostingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DealController {

    private final DealPostingService service;

    public DealController(DealPostingService service) {
        this.service = service;
    }

    // POST one deal
    @PostMapping("/post")
    public String postOne(@RequestBody Deal deal) throws Exception {
        service.postOne(deal);
        return "Posted 1 deal";
    }

    // POST multiple deals (array)
    @PostMapping("/post-batch")
    public String postMany(@RequestBody List<Deal> deals) throws Exception {
        service.postMany(deals);
        return "Posted " + deals.size() + " deals";
    }
}