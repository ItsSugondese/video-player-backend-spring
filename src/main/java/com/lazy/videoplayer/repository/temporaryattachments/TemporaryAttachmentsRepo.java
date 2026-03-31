package com.lazy.videoplayer.repository.temporaryattachments;

import com.lazy.videoplayer.entity.temporaryattachments.TemporaryAttachments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TemporaryAttachmentsRepo extends JpaRepository<TemporaryAttachments, Long> {
}
