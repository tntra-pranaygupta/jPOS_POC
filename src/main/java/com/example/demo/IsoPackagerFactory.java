package com.example.demo;

import org.jpos.iso.ISOBasePackager;
import org.jpos.iso.packager.GenericPackager;

import java.io.InputStream;

public class IsoPackagerFactory {
    public static ISOBasePackager getPackager() {
        try(InputStream is = IsoPackagerFactory.class.getResourceAsStream("/iso87ascii.xml")) {
            return new GenericPackager(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load ISO packager", e);
        }
    }
}
