package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.service.IEntInfoService;
import www.susing.cn.doublerandomsystem.service.IExpertInfoServcie;
import www.susing.cn.doublerandomsystem.service.IRandomResultsService;
import www.susing.cn.doublerandomsystem.service.ITaskInfoService;
import www.susing.cn.doublerandomsystem.util.IpAddress;
import www.susing.cn.doublerandomsystem.util.ResultBean;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;


@RequestMapping("/SelelctTaskInfoController")
@Controller
/**
 * describe:
 * @author zbw
 * @date 2019/08/05
 */
public class SelelctTaskInfoController {

    @Resource
    private ITaskInfoService iTaskInfoService;
    @Resource
    private IEntInfoService iEntInfoService;
    @Resource
    private IExpertInfoServcie iExpertInfoServcie;
    @Resource
    private IRandomResultsService iRandomResultsService;



        /**
         * 通过Ip查询任务
         * @date 2019-8-6
         */
    @RequestMapping("/selectTaskInfoByIp")
    @ResponseBody
    public Object selectTaskInfoByIp(){
        String ipAddress = IpAddress.getipAddress();
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
            TaskInfoBean taskInfoBean=iTaskInfoService.selectByIpAddress(ipAddress);
            if(taskInfoBean==null){
                return result.error("查询失败");

                //创建任务
    }
            data.put("taskInfoBeanId",taskInfoBean.getTaskId());
            return result.success(data, "查询成功"); }
        /**
         * 通过任务ID查询企业或者是专家
         * @param taskId 任务id
         * @date 2019-8-2
         */
    @RequestMapping("/selectZjOrQyByTaskInfoId")
    @ResponseBody
    public Object selectZjOrQyByTaskInfoId(String taskId){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
        if (taskInfoBean==null){
            return result.error("查询失败");
        }
        if(taskInfoBean.getTaskType()==(short)4){
            List<EntInfoBean> entInfoBeanList=iEntInfoService.selectByTaskId(taskId);;
            String taskIdByqy = iTaskInfoService.insertEntInfoBean();
            iEntInfoService.insertEntInfoBean(entInfoBeanList,taskIdByqy);
            data.put("taskId",taskIdByqy);
            data.put("list",entInfoBeanList);
            result.success(data, "查询成功");
        }
        if(taskInfoBean.getTaskType()==(short)5){
            List<ExpertInfoBean> expertInfoBeanList = iExpertInfoServcie.selectByTaskId(taskId);
            String taskIdByZj=iTaskInfoService.insertExpertInfoBean();
            iExpertInfoServcie.insertExpertInfoBean(expertInfoBeanList,taskIdByZj);
            data.put("taskId",taskIdByZj);
            data.put("list",expertInfoBeanList);
            result.success(data, "查询成功");
        }

        return result.success(data, "查询成功");
    }

    /**
     * 通过数量随机任务ID随机插入企业或专家
     * @param taskId 任务ID
     * @param count 随机数量
     * @date 2019-8-6
     */
    @RequestMapping("/insertSjQyOrZj")
    @ResponseBody
    public Object insertSjQyOrZj(String taskId,int count){
        if(count==0){
            count=1; }
            else {
            count=count+1;
        }

        ResultBean<JSONObject> result = new ResultBean<>();

        TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
        if (taskInfoBean==null){
            return result.error("查询失败");
        }
        taskInfoBean.setUsageState((short)2);
        iTaskInfoService.updateByPrimaryKeySelective(taskInfoBean);
        if(taskInfoBean.getTaskType()==(short)4){
            List<EntInfoBean> entInfoBeanList=iEntInfoService.selectSjQyByTaskId(taskId,count);
            iRandomResultsService.insertEntInfoBean(entInfoBeanList,taskId);
            return result.success(null, "插入成功");
        }
        if(taskInfoBean.getTaskType()==(short)5){
            List<ExpertInfoBean> expertInfoBeanList = iExpertInfoServcie.selectSjZjByTaskId(taskId,count);
            iRandomResultsService.insertExpertInfoBean(expertInfoBeanList,taskId);
            return result.success(null, "插入成功");
        }
        return result.error("查询失败");
    }
    /**
     * 通过任务ID查询企业或专家
     * @param taskId 任务ID
     * @date 2019-8-6
     */
        @RequestMapping("/selectSjQyOrZj")
    @ResponseBody
    public Object selectSjQyOrZj(String taskId){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
            TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
            if (taskInfoBean==null){
                return result.error("查询失败");
            }
        List<RandomResultsBean> randomResultsBeanList = iRandomResultsService.selectByTaskId(taskId);
        List<String> entInfoIdList=new ArrayList<>();
        List<String> expertInfoIdList=new ArrayList<>();

        randomResultsBeanList.forEach(randomResultsBean -> {
            if(randomResultsBean.getType()==5){
                entInfoIdList.add(randomResultsBean.getRelateId());
            }
            if(randomResultsBean.getType()==6){
                expertInfoIdList.add(randomResultsBean.getRelateId());
            }
        });
        if(taskInfoBean.getTaskType()==(short)4){
            List<EntInfoBean> entInfoBeanList=iEntInfoService.selectByEntIdList(entInfoIdList);
            data.put("list",entInfoBeanList);
        }
        if(taskInfoBean.getTaskType()==(short)5){
            List<ExpertInfoBean> expertInfoBeanList=iExpertInfoServcie.selectByExpertIdList(expertInfoIdList);
            data.put("list",expertInfoBeanList);
        }
        return result.success(data, "查询成功");
    }
}



