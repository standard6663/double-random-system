package www.susing.cn.doublerandomsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import www.susing.cn.doublerandomsystem.util.StringUtil;

import javax.servlet.http.HttpServletRequest;

/**
 * describe:跳转页面控制层
 *
 * @author lyl
 */
@Controller
@RequestMapping("/")
public class HbxzController {

    /**
     * 默认首页
     */
    @RequestMapping("/")
    public String index(HttpServletRequest request) {
        String taskType = request.getParameter("taskType");
        if (StringUtil.isEmpty(taskType)) {
            taskType = "1";
        }
        request.setAttribute("taskType", taskType);
        return "/entry";
    }

    /**
     * 跳转数据源选择
     */
    @RequestMapping("/entry")
    public String entry(HttpServletRequest request) {
        getAndSetParam(request);
        return "/entry";
    }

    /**
     * 跳转随机条件设置
     */
    @RequestMapping("/randomConditionSetting")
    public String randomConditionSetting(HttpServletRequest request) {
        getAndSetParam(request);
        return "/randomConditionSetting";
    }

    /**
     * 跳转随机条件设置（公共）
     */
    @RequestMapping("/commonRandomConditionSetting")
    public String randomConditionSetting2(HttpServletRequest request) {
        getAndSetParam(request);
        return "/commonRandomConditionSetting";
    }

    /**
     * 跳转随机结果
     */
    @RequestMapping("/dataRandom")
    public String dataRandom(HttpServletRequest request) {
        getAndSetParam(request);
        return "/dataRandom";
    }

    /**
     * 跳转随机结果（公共）
     */
    @RequestMapping("/commonDataRandom")
    public String dataRandom2(HttpServletRequest request) {
        getAndSetParam(request);
        return "/commonDataRandom";
    }
    /**
     * 跳转企业或专家（公共）
     */
    @RequestMapping("/dataConditionSetting")
    public String dataConditionSetting(HttpServletRequest request) {
        String taskId = request.getParameter("taskId");
        request.setAttribute("taskId", taskId);
        String taskType = request.getParameter("taskType");
        request.setAttribute("taskType", taskType);
        return "/dataConditionSetting";
    }
    /**
     * 跳转企业或专家（公共）
     */
    @RequestMapping("/qyOrZjSjResult")
    public String qyOrZjSjResult(HttpServletRequest request) {
        getAndSetParam(request);
        return "/qyOrZjSjResult";
    }

    /**
     * 查看所有随机结果
     */
    @RequestMapping("/allResult")
    public String allResult() {
        return "/allResult";
    }


    /**
     * 随机结果
     */
    @RequestMapping("/resultDisplay666")
    public String resultDisplay666() {
        return "/resultDisplay666";
    }


    /**
     * 传入参数并返回
     */
    private void getAndSetParam(HttpServletRequest request) {
        String taskId = request.getParameter("taskId");
        request.setAttribute("taskId", taskId);
        String taskType = request.getParameter("taskType");
        request.setAttribute("taskType", taskType);
    }
}
