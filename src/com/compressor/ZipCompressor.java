package com.compressor;

import java.io.*;
import java.util.zip.*;

public class ZipCompressor {

    public static void compress(String sourceFile, String destZip) throws IOException {
        File input = new File(sourceFile);
        try (
            FileOutputStream fos = new FileOutputStream(destZip);
            ZipOutputStream zos = new ZipOutputStream(fos);
            FileInputStream fis = new FileInputStream(input)
        ) {
            zos.putNextEntry(new ZipEntry(input.getName()));
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) != -1) { zos.write(buffer, 0, len); }
            zos.closeEntry();
            System.out.println("SUCCESS: ZIP Compression done!");
            System.out.println("   Original : " + FileUtils.getFileSize(sourceFile));
            System.out.println("   Compressed: " + FileUtils.getFileSize(destZip));
            System.out.printf("   Saved: %.2f%%%n", FileUtils.getCompressionRatio(sourceFile, destZip));
        }
    }

    public static void decompress(String sourceZip, String destFolder) throws IOException {
        File destDir = new File(destFolder);
        if (!destDir.exists()) destDir.mkdirs();
        try (
            ZipInputStream zis = new ZipInputStream(new FileInputStream(sourceZip))
        ) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                File out = new File(destFolder, entry.getName());
                try (FileOutputStream fos = new FileOutputStream(out)) {
                    byte[] buffer = new byte[1024];
                    int len;
                    while ((len = zis.read(buffer)) != -1) { fos.write(buffer, 0, len); }
                }
                zis.closeEntry();
                System.out.println("Extracted: " + out.getAbsolutePath());
            }
        }
    }
}