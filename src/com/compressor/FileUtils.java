package com.compressor;

import java.io.File;

public class FileUtils {

    public static boolean fileExists(String path) {
        File f = new File(path);
        return f.exists() && f.isFile();
    }

    public static String getFileSize(String path) {
        long b = new File(path).length();
        if (b < 1024) return b + " B";
        else if (b < 1048576) return String.format("%.2f KB", b / 1024.0);
        else return String.format("%.2f MB", b / 1048576.0);
    }

    public static double getCompressionRatio(String o, String c) {
        long ol = new File(o).length();
        if (ol == 0) return 0;
        return (1 - (double) new File(c).length() / ol) * 100;
    }
}