package com.powermet.analytics.dto;

public class ExportDataResponse {
    private String downloadUrl;
    private String format;
    private String status;

    public ExportDataResponse() {}

    public String getDownloadUrl() { return downloadUrl; }
    public void setDownloadUrl(String downloadUrl) { this.downloadUrl = downloadUrl; }
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}