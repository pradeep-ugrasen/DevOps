package com.cubisoft.controller;

import com.cubisoft.model.CiCdResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jenkins/ci-cd")
public class JenkinsCiCdController {

    @GetMapping("/status")
    public CiCdResponse getJenkinsCiCdStatus() {
        return new CiCdResponse(
                "Jenkins CI/CD pipeline executed successfully",
                "SUCCESS"
        );
    }
}
