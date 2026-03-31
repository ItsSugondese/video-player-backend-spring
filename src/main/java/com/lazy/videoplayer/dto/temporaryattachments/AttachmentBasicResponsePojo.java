package com.lazy.videoplayer.dto.temporaryattachments;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AttachmentBasicResponsePojo {

    private String filePaths;

    private String name;

    private Float fileSize;
}
