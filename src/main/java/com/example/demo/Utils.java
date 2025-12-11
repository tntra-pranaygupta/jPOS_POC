package com.example.demo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

public class Utils {
    private static final AtomicInteger STAN = new AtomicInteger(100000);
    private static final AtomicInteger RRN_SEQ = new AtomicInteger(1000);

    public static String nextStan() {
        int v = STAN.getAndIncrement() % 1000000;
        return String.format("%06d", v);
    }

    public static String nextRrn() {
        int v = RRN_SEQ.getAndIncrement() % 1000000;
        String ts = new SimpleDateFormat("MMddHHmmss").format(new Date());
        String seq = String.format("%06d", v);
        return (ts + seq).substring(0, 12);
    }

    public static String responseFor(String mti) {
        if(mti == null || mti.length() != 4) {
            return "0210";
        }
        char[] c = mti.toCharArray();
        if(c[2] == '0') c[2] = '1';
        return new String(c);
    }
}
