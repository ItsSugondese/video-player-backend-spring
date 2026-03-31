package com.lazy.videoplayer.pojo.temporaryAttachments;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TemporaryAttachmentsDetailRequestPojo {
    private Integer id;
    private List<MultipartFile> attachments;
    @JsonIgnore
    private List<String> filePaths;
    @JsonIgnore
    private List<String> name;
    private List<AttachmentBasicResponsePojo> responsePojo;

}
