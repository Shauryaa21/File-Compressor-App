package com.compressor;

import java.io.*;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class GzipCompressor {

    public static void compress(String sourceFile, String destFile) throws IOException {
        File input = new File(sourceFile);
        File output = new File(destFile);
        try (
            FileInputStream fis = new FileInputStream(input);
            FileOutputStream fos = new FileOutputStream(output);
            GZIPOutputStream gzos = new GZIPOutputStream(fos)
        ) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                gzos.write(buffer, 0, len);
            }
            System.out.println("SUCCESS: GZIP Compression done!");
            System.out.println("   Original size : " + FileUtils.getFileSize(sourceFile));
            System.out.println("   Compressed size: " + FileUtils.getFileSize(destFile));
            System.out.printf("   Space saved    : %.2f%%%n", FileUtils.getCompressionRatio(sourceFile, destFile));
        }
    }

    public static void decompress(String sourceFile, String destFile) throws IOException {
        try (
            FileInputStream fis = new FileInputStream(sourceFile);
            GZIPInputStream gzis = new GZIPInputStream(fis);
            FileOutputStream fos = new FileOutputStream(destFile)
        ) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = gzis.read(buffer)) != -1) {
                fos.write(buffer, 0, len);
            }
            System.out.println("SUCCESS: GZIP Decompression done!");
            System.out.println("   File size: " + FileUtils.getFileSize(destFile));
        }
    }
}