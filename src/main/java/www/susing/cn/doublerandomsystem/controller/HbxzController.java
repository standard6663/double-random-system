package www.susing.cn.doublerandomsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;

/**
 * describe:
 * @author zbw
 * @date 2019/07/31
 */
@Controller
@RequestMapping("/")
public class HbxzController {

    @RequestMapping("/")
    public String index(){
        return "/entry";
    }

    @RequestMapping("/entry")
    public String entry(HttpServletRequest request){
        String taskId = request.getParameter("taskId");
        request.setAttribute("taskId",taskId);
        String taskType = request.getParameter("taskType");
        request.setAttribute("taskType",taskType);
        return "/entry";
    }

    @RequestMapping("/randomConditionSetting")
    public String randomConditionSetting(HttpServletRequest request){
        String taskId = request.getParameter("taskId");
        request.setAttribute("taskId",taskId);
        String taskType = request.getParameter("taskType");
        request.setAttribute("taskType",taskType);
        return "/randomConditionSetting";
    }

    @RequestMapping("/dataRandom")
    public String dataRandom(HttpServletRequest request){
        String taskId = request.getParameter("taskId");
        request.setAttribute("taskId",taskId);
        String taskType = request.getParameter("taskType");
        request.setAttribute("taskType",taskType);
        return "/dataRandom";
    }
}
