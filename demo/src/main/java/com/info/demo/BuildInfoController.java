package com.info.demo;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class BuildInfoController {

    //@Value("${build.id:1}")
    //@Value("${build.name:name}")
    //private String buildName;
    //@Value("${build.version:1.0}")
    //private String version;

    private ConfigProperties configProperties;

    //@Value("${build.type:normal}")
    //private String type;

    @GetMapping("/getInfo")
    public String getBuildInfo()
    {
        return "build "+configProperties.getId()+" buildName "+configProperties.getName()+" version "+configProperties.getVersion();
    }

}
