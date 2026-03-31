package com.lazy.videoplayer.utils.genericfile;

import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

public class MultipartUtils {

    private MultipartUtils() {
    }

    private static final Map<String, String> CONTENT_TYPE_EXTENSION = Map.of(
            "image/jpeg", "jpg",
            "image/png", "png",
            "image/gif", "gif",
            "image/webp", "webp"
    );

    public static MultipartFile fromImageUrl(String imageUrl) throws Exception {
        URL url = new URL(imageUrl);
        URLConnection connection = url.openConnection();

        long totalBytes = connection.getContentLengthLong(); // may be -1
        String contentType = connection.getContentType(); // image/jpeg
        String extension = CONTENT_TYPE_EXTENSION.getOrDefault(contentType, "jpg");

        String baseName = imageUrl.substring(imageUrl.lastIndexOf("/") + 1)
                .split("\\?")[0]; // remove query params

        // Ensure extension exists
        if (!baseName.contains(".")) {
            baseName = baseName + "." + extension;
        }

        try (InputStream is = connection.getInputStream();
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[8192];
            long downloaded = 0;
            int bytesRead;

            while ((bytesRead = is.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
                downloaded += bytesRead;

                if (totalBytes > 0) {
                    int progress = (int) ((downloaded * 100) / totalBytes);
                    System.out.println("Downloading: " + progress + "% -> " + baseName);
                } else {
                    System.out.println("Downloaded bytes: " + downloaded);
                }
            }

            return new MockMultipartFile(
                    "file",
                    baseName,
                    contentType,
                    baos.toByteArray()
            );
        }
    }

    public static List<MultipartFile> convertUrlStringIntoMultiPartFile(List<String> urlList) {
        return urlList.parallelStream()
                .map(url -> {
                    try {
                        return MultipartUtils.fromImageUrl(url);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                })
                .toList(); // Java 16+
    }
}

