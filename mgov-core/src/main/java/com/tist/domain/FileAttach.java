package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.validator.constraints.NotEmpty;
import org.springframework.web.multipart.MultipartFile;

import com.tist.jpa.listener.FileAttachListener;

/**
 * 附件檔案
 * 
 * @author Franky
 */
@Entity
@Table(name = "file_attach_")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(
    name = "type_",
    discriminatorType = DiscriminatorType.STRING,
    length = 20)
@DiscriminatorValue("p")
@EntityListeners(FileAttachListener.class)
public class FileAttach extends CountableEntity {

    private static final long serialVersionUID = 1296073202702163445L;

    /** 名稱 */
    private String name;

    /** 副檔名 */
    private String extension;

    /** mime type */
    private String contentType;

    /** 儲存路徑 */
    private String path;

    /** 上傳的檔案 */
    private transient MultipartFile file;

    @NotEmpty
    @Column(name = "name_", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "extension_")
    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    @Column(name = "content_type_")
    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    @Column(name = "path_")
    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    @Transient
    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}
