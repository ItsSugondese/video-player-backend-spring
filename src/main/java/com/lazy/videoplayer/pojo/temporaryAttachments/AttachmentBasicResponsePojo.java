package com.lazy.videoplayer.pojo.temporaryAttachments;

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
