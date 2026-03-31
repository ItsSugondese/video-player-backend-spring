package com.lazy.videoplayer.utils.genericfile;

public class FilePathConstants {
    public static final String FILE_SEPARATOR = System.getProperty("file.separator");
    public static final String PROJECT_PATH = System.getProperty("user.dir");
    public static final String PROJECT_NAME = PROJECT_PATH.substring(PROJECT_PATH.lastIndexOf(FILE_SEPARATOR) + 1);
    public static final String PRESENT_DIR = PROJECT_PATH.replace(PROJECT_NAME, "");

    public static final String UPLOAD_DIR = PRESENT_DIR + "dhagoo-document" + FILE_SEPARATOR + "dhagoo" + FILE_SEPARATOR;
    public static final String TEMP_PATH = PRESENT_DIR + "dhagoo-temp-document" + FILE_SEPARATOR + "doc" + FILE_SEPARATOR;
}
