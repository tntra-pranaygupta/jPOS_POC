package com.example.demo;


import lombok.extern.slf4j.Slf4j;
import org.jpos.iso.ISOUtil;
import org.slf4j.LoggerFactory;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.logging.Logger;


public class Journal {

    private static final Logger log = (Logger) LoggerFactory.getLogger(Journal.class);

    private final String file;

    public Journal(String file) {
        this.file = file;
    }

    public synchronized void append(byte[] packed) throws FileNotFoundException {
        try(PrintWriter pw = new PrintWriter(new FileOutputStream(file, true), true, StandardCharsets.UTF_8)) {
            String line = Instant.now().toString() + " " + ISOUtil.hexString(packed);
            pw.println(line);
        } catch (Exception e) {

        }
    }

}
