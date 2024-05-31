package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.validator.constraints.NotEmpty;

/**
 * 行動裝置應用程式資料檔
 * 
 * @author Franky
 */
@Entity
@Table(name = "mobile_app_")
public class MobileApp extends AbstractEntity {

    private static final long serialVersionUID = 7592286934656365972L;

    /** 標籤 */
    private String label;

    /** 版本號 */
    private String version;

    /** package name */
    private String packageName;

    /** app類型 */
    private MobileAppType type;

    /** app 封裝檔 */
    private FileAttach appFile;

    @NotEmpty
    @Column(name = "label_")
    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    @NotEmpty
    @Column(name = "version_")
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @NotEmpty
    @Column(name = "package_name_")
    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    @Column(name = "type_", length = 10)
    public MobileAppType getType() {
        return type;
    }

    public void setType(MobileAppType type) {
        this.type = type;
    }

    @ManyToOne
    @JoinColumn(name = "app_file_id_")
    public FileAttach getAppFile() {
        return appFile;
    }

    public void setAppFile(FileAttach appFile) {
        this.appFile = appFile;
    }

}
