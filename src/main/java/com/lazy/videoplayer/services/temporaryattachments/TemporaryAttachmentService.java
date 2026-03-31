package com.lazy.videoplayer.services.temporaryattachments;

import com.lazy.videoplayer.dto.temporaryattachments.TemporaryAttachmentsDetailRequestPojo;

import java.util.List;

public interface TemporaryAttachmentService {

    List<Long> saveTemporaryAttachment(TemporaryAttachmentsDetailRequestPojo detailRequestPojo) throws Exception;
}
