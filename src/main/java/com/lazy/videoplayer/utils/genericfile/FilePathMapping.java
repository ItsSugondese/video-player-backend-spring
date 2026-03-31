package com.lazy.videoplayer.utils.genericfile;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum FilePathMapping {
    TEMPORARY_FILE("image" + FilePathConstants.FILE_SEPARATOR + "temporary" + FilePathConstants.FILE_SEPARATOR, "dhagootempdocument" + FilePathConstants.FILE_SEPARATOR + "img" + FilePathConstants.FILE_SEPARATOR),
    PRODUCT_FILE("image" + FilePathConstants.FILE_SEPARATOR + "product" + FilePathConstants.FILE_SEPARATOR, "product-document" + FilePathConstants.FILE_SEPARATOR + "img" + FilePathConstants.FILE_SEPARATOR),
    USER_FILE("image" + FilePathConstants.FILE_SEPARATOR + "user" + FilePathConstants.FILE_SEPARATOR, "user-document" + FilePathConstants.FILE_SEPARATOR + "img" + FilePathConstants.FILE_SEPARATOR),
    TABLE_FILE("image" + FilePathConstants.FILE_SEPARATOR + "table" + FilePathConstants.FILE_SEPARATOR, "table-document" + FilePathConstants.FILE_SEPARATOR + "img" + FilePathConstants.FILE_SEPARATOR),
    COMPANY_FILE("image" + FilePathConstants.FILE_SEPARATOR + "company" + FilePathConstants.FILE_SEPARATOR, "company-document" + FilePathConstants.FILE_SEPARATOR + "img" + FilePathConstants.FILE_SEPARATOR);
    private String path;


    private String location;
}
