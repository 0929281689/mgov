package com.tist.domain;

import javax.persistence.CascadeType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * 檔案下載
 * 
 * @author Franky
 *
 */
@Entity
@Table(name = "download_file_")
@DiscriminatorValue("download_file")
public class DownloadFile extends AppForm {

    private static final long serialVersionUID = 8868223486464544864L;

    private FileAttach attach;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "attach_id_")
    public FileAttach getAttach() {
        return attach;
    }

    public void setAttach(FileAttach attach) {
        this.attach = attach;
    }

}
