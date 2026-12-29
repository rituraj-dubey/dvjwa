package com.appsecco.dvja.controllers;

import org.apache.commons.lang.StringUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class DownloadReportAction extends BaseController {

    private String filename;
    private InputStream inputStream;

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public InputStream getInputStream() {
        return inputStream;
    }

    public String execute() {
        if(StringUtils.isEmpty(getFilename()))
            return "missing";

        try {
            File report = new File(System.getProperty("java.io.tmpdir"), getFilename());
            inputStream = new FileInputStream(report);
        } catch (IOException e) {
            return INPUT;
        }

        return SUCCESS;
    }
}
