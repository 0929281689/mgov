package com.tist.service;

import com.tist.domain.ReportConfig;

public interface ReportRobotService {

    void sendReport();

    void sendReport(ReportConfig reportConfig);
}
