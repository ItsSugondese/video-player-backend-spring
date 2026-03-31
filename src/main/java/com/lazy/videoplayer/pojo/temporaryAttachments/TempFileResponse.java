package com.lazy.videoplayer.pojo.temporaryAttachments;


import com.lazy.videoplayer.enums.FileType;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TempFileResponse {
    private Integer id;

    private String name;

    private String location;

    private Float fileSize;

    private FileType fileType;

    private String extension;
}
