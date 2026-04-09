package com.ecommerce.order;

import java.util.concurrent.*;
import java.util.*;

public class RateLimiter {
    private Map<Integer,Integer> count = new ConcurrentHashMap<>();
    private Map<Integer,Long> time = new ConcurrentHashMap<>();

    public boolean allow(int user){
        long now = System.currentTimeMillis();
        time.putIfAbsent(user, now);
        count.putIfAbsent(user,0);

        if(now - time.get(user) > 60000){
            time.put(user,now);
            count.put(user,1);
            return true;
        }

        if(count.get(user)<5){
            count.put(user,count.get(user)+1);
            return true;
        }
        return false;
    }
}
