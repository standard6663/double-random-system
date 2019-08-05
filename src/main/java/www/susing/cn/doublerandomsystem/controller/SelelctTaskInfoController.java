package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.service.ITaskInfoService;

import www.susing.cn.doublerandomsystem.util.IpAddress;
import www.susing.cn.doublerandomsystem.util.ResultBean;

import javax.annotation.Resource;


@RequestMapping("/SelelctTaskInfoController")
@Controller
/**
 * describe:
 *
 * @author zbw
 * @date 2019/08/05
 */
public class SelelctTaskInfoController {

    @Resource
    private ITaskInfoService iTaskInfoService;
    private IpAddress ipAddress;

    /**
     * 通过Ip查询任务
     * @date 2019-8-2
     */
    @RequestMapping("/selectTaskInfoByIp")
    @ResponseBody
    private Object selectTaskInfoByIp(){
        String ipAddress1 = ipAddress.getipAddress();
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        if (ipAddress!=null){
            TaskInfoBean taskInfoBean=iTaskInfoService.selectByIpAddress(ipAddress1);
            data.put("taskInfoBeanId",taskInfoBean.getTaskId());
            return result.success(data, "查询成功");
        }return result.error("查询失败"); }
    /**
     * 通过任务ID查询企业或者是专家
     * @param taskId
     * @date 2019-8-2
     */
    @RequestMapping("/selectZjOrQyByTaskInfoId")
    @ResponseBody
    private Object selectZjOrQyByTaskInfoId(String taskId){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);

        return result.success(data, "查询成功");
    }

    /**
     * 通过数量随机查询企业或专家
     * @param taskId
     * @date 2019-8-2
     */
    @RequestMapping("/selectSjQyOrZj")
    @ResponseBody
    private Object selectSjQyOrZj(String taskId){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();


        return result.success(data, "查询成功");
    }



}



