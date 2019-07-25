package www.susing.cn.doublerandomsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HbxzController {

    @RequestMapping("/")
    public String index(){
        return "/entry";
    }

    @RequestMapping("/entry")
    public String entry(){
        return "/entry";
    }

    @RequestMapping("/randomConditionSetting")
    public String randomConditionSetting(){
        return "/randomConditionSetting";
    }

    @RequestMapping("/dataRandom")
    public String dataRandom(){
        return "/dataRandom";
    }
}
