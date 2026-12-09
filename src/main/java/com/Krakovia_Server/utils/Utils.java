package com.Krakovia_Server.utils;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Utils {
    private static final Random random = new Random();

//        0x1000L <-- CHARACTER_ID;
//        0x2000L <-- ENEMY_ID
//        0x3000L;
//        0x4000L;
//        0x5000L;
//        0x6000L;
//        0x7000L;
//        0x8000L;
//        0x9000L;

    public static long makeLongId(long prefixHex) {
        long longPrefix = prefixHex << 48;
        long NewRandomLong = random.nextLong() & 0x0000FFFFFFFFFFFFL;

        return longPrefix | NewRandomLong;
    }


    public static InputStreamReader loadFileByPathAsInputStream(String fileName) {
        InputStreamReader reader = null;

        try {
            InputStream is = Utils.class.getClassLoader().getResourceAsStream(fileName);
            reader = new InputStreamReader(is);
        }catch (Exception e){
            System.err.println("Error loading file: " + fileName + " Error: " + e.getMessage());
        }

        return reader;
    }

    public static String[] loadFileByPathAsStringArray(String fileName) {
        BufferedReader bufferedReader = new BufferedReader(loadFileByPathAsInputStream(fileName));
        List<String> lines = bufferedReader.lines().toList();
        return lines.toArray(new String[0]);
    }


    public static File[] loadFilesByPathAsFile(String pathName) {
        Path basePath = Paths.get("").toAbsolutePath();

        System.out.println(basePath.toFile().getPath().toLowerCase());

        File dir = new File(basePath.toFile(), pathName);
        if(!dir.isDirectory()){
            System.err.println("Error to try load file: (loadFilesByPathAsFile): " + " \nError: " + dir.getAbsolutePath());
            System.exit(1);
        }

        File[] files = dir.listFiles((d, nome) -> nome.toLowerCase().endsWith(".kmap"));

        if(files==null ||  files.length==0){
            System.err.println("Error to try load file: 0 files found (loadFilesByPathAsFile): " + " \nError: " + pathName);
            System.exit(1);
        }

        return files;
    }

    public static String[] getLinesFromFile(File file) {
        String[] arrayLines = null;

        try {
            List<String> lines = Files.readAllLines(file.toPath());

            arrayLines = lines.toArray(new String[0]);

        } catch (IOException e) {
            System.err.println("Error: (getLinesFromFile) to try read file lines: " + file.getName());
            e.printStackTrace();
            System.exit(1);
        }
        if (arrayLines == null || arrayLines.length==0) {
            System.err.println("Error: 0 lines - (getLinesFromFile) to try read file lines: " + file.getName());
            System.exit(1);
        }

        return arrayLines;
    }
}
