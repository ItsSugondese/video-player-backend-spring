package com.lazy.videoplayer.controller.temporaryattachments;


import com.lazy.videoplayer.constant.MessageConstants;
import com.lazy.videoplayer.constant.ModuleNameConstants;
import com.lazy.videoplayer.dto.temporaryattachments.TemporaryAttachmentsDetailRequestPojo;
import com.lazy.videoplayer.generic.controller.BaseController;
import com.lazy.videoplayer.pojo.GlobalApiResponse;
import com.lazy.videoplayer.services.temporaryattachments.TemporaryAttachmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping("/temporary-attachments")
@Slf4j
@RestController
@Tag(name = ModuleNameConstants.TEMPORARY_ATTACHMENT_CONTROLLER)
public class TemporaryAttachmentsController extends BaseController {


    private final TemporaryAttachmentService temporaryAttachmentService;

    public TemporaryAttachmentsController(TemporaryAttachmentService temporaryAttachmentService) {
        this.temporaryAttachmentService = temporaryAttachmentService;
        this.moduleName = ModuleNameConstants.TEMPORARY_ATTACHMENT_CONTROLLER;

    }

    @PostMapping
    @Operation(summary = "Use this api to post the attachments when and where ever required.",
            description = "This api will accept multipart file. The generated id is needed to pass to the actual pojo where you want to pass the attachments." +
                    "For e.g to save student's photo, first use this api to post photo and the id will be returned, now pass that id in student detail request pojo's photoId key.", responses = {@ApiResponse(responseCode = "200",
            content = {@Content(array =
            @ArraySchema(schema = @Schema(implementation = MultipartFile.class)))})})
    public ResponseEntity<GlobalApiResponse> saveTemporaryAttachments(@ModelAttribute @Valid TemporaryAttachmentsDetailRequestPojo requestPojo) throws Exception {
        return ResponseEntity.ok(successResponse(customMessageSource.get((MessageConstants.CRUD_SAVE), moduleName),temporaryAttachmentService.saveTemporaryAttachment(requestPojo)));
    }

    @PostMapping("/path")
    @Operation(summary = "Use this api to post the attachments when and where ever required.",
            description = "This api will accept multipart file. The generated id is needed to pass to the actual pojo where you want to pass the attachments." +
                    "For e.g to save student's photo, first use this api to post photo and the id will be returned, now pass that id in student detail request pojo's photoId key.", responses = {@ApiResponse(responseCode = "200",
            content = {@Content(array =
            @ArraySchema(schema = @Schema(implementation = MultipartFile.class)))})})
    public ResponseEntity<GlobalApiResponse> saveTemporaryAttachmentsJson(@RequestBody TemporaryAttachmentsDetailRequestPojo requestPojo) throws Exception {
        return ResponseEntity.ok(successResponse(customMessageSource.get((MessageConstants.CRUD_SAVE), moduleName),temporaryAttachmentService.saveTemporaryAttachment(requestPojo)));
    }

}
