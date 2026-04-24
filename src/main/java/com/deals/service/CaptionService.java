package com.deals.service;

import com.deals.model.Deal;
import org.springframework.stereotype.Service;

@Service
public class CaptionService {

    public String build(Deal d) {
        return "🎈 " + shorten(d.title) + "\n\n" +
               "💰 $" + d.price + " (was $" + d.original_price + ")\n" +
               "🔥 " + d.discount + "% OFF\n" +
               "🛒 " + d.category + "\n\n" +
               "Check link in comments 👇";
    }

    private String shorten(String t) {
        return t.length() <= 70 ? t : t.substring(0, 67) + "...";
    }
}