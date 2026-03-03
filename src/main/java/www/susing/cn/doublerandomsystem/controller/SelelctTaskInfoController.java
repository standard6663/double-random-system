package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.service.IEntInfoService;
import www.susing.cn.doublerandomsystem.service.IExpertInfoServcie;
import www.susing.cn.doublerandomsystem.service.IRandomResultsService;
import www.susing.cn.doublerandomsystem.service.ITaskInfoService;
import www.susing.cn.doublerandomsystem.util.EasyExcelUtil;
import www.susing.cn.doublerandomsystem.util.IpAddress;
import www.susing.cn.doublerandomsystem.util.ResultBean;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/08/05
 */
@RequestMapping("/SelelctTaskInfoController")
@Controller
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
     * 通过Ip或任务Id查询任务
     *@param taskId 任务Id
     * @date 2019-8-6
     */
    @RequestMapping("/selectTaskInfoByIp")
    @ResponseBody
    public Object selectTaskInfoByIp(String taskId,HttpServletRequest request) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();

        //通过任务Id查询任务
        if(taskId!=null){
            TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
            if(taskInfoBean.getTaskType()==(short)4){
            if(taskInfoBean.getUsageState()==(short)1){
                data.put("taskInfoBeanId", taskInfoBean.getTaskId());
                return result.success(data, "查询成功");
            }}
        }
        //通过Ip查询任务
        String ipAddress = IpAddress.getIpAddr(request);
        List<TaskInfoBean> taskInfoBeanList= iTaskInfoService.selectByIpAddress(ipAddress);
        if (taskInfoBeanList == null) {
            data.put("taskInfoBeanId",null);
            return result.success(data, "查询失败");
        }
        if(taskInfoBeanList.size()!=0){
            taskInfoBeanList.forEach(taskInfoBean -> {
                if(taskInfoBean.getTaskType()==(short)4){
                if(taskInfoBean.getUsageState()==(short)1){
                    data.put("taskInfoBeanId", taskInfoBean.getTaskId());
                }}
            });
        }
        return result.success(data, "查询成功");
    }


    /**
     * 文件上传导入到数据库
     *
     * @date 2019-8-6
     */
    @ResponseBody
    @RequestMapping("/excelUtils")
    public Object excelUtils(
            @RequestParam("file") MultipartFile file
            ,String taskId,HttpServletRequest request) {

        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        //修改任务的状态
        if(taskId!=null&&!"null".equals(taskId.toLowerCase())&&!"undefined".equals(taskId.toLowerCase())){
            TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
            if (taskInfoBean!=null){
                taskInfoBean.setUsageState((short)3);
                iTaskInfoService.updateByPrimaryKeySelective(taskInfoBean);
            }
        }
        //上传文件

            if (file.isEmpty()) {
                return result.error("文件为空");
            }
            String newId = iTaskInfoService.insertTaskInfoBean(request);
            data.put("taskId", newId);
            new Thread(){
                @Override
                public void run(){

                    try {
                    InputStream inputStream = file.getInputStream();
                    List<List<String>> lists = EasyExcelUtil.readExcelWithStringList(inputStream, ExcelTypeEnum.XLSX);
                    String type = lists.get(0).get(1);
                    //插入到数据库
                    if ("1".equals(type)) {
//                String newTaskId = iTaskInfoService.insertEntInfoBean(request);
//                data.put("taskId", newTaskId);
                        TaskInfoBean newTask = iTaskInfoService.selectByPrimaryKey(newId);
                        Date date = new Date();
                        SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMddHHmmss");
                        newTask.setTaskName("企业"+fmt.format(date));
                        newTask.setPublicType((short)1);
                        int num = iTaskInfoService.updateByPrimaryKeySelective(newTask);
                        for (int i = 2; i < lists.size(); i++) {
                            EntInfoBean entInfoBean = new EntInfoBean();
                            String oldEntId = lists.get(i).get(0);
                            String entName = lists.get(i).get(1);
                            String entAddress = lists.get(i).get(2);
                            String tyshxydm = lists.get(i).get(3);
                            entInfoBean.setUsageState((short) 1);
                            entInfoBean.setTaskId(newId);
                            entInfoBean.setTyshxydm(tyshxydm);
                            entInfoBean.setEntAddress(entAddress);
                            entInfoBean.setCreateDate(new Date());
                            entInfoBean.setEntName(entName);
                            entInfoBean.setEntId(UUID.randomUUID().toString());
                            entInfoBean.setOldEntId(oldEntId);
                            iEntInfoService.insertSelective(entInfoBean);
                        }
                    }
                    if ("2".equals(type)) {
//                String newTaskId = iTaskInfoService.insertExpertInfoBean(request);
//                data.put("taskId", newTaskId);
                        TaskInfoBean newTask = iTaskInfoService.selectByPrimaryKey(newId);
                        Date date = new Date();
                        SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMddHHmmss");
                        newTask.setTaskName("专家"+fmt.format(date));
                        newTask.setPublicType((short)2);
                        int num = iTaskInfoService.updateByPrimaryKeySelective(newTask);
                        for (int i = 2; i < lists.size(); i++) {
                            ExpertInfoBean expertInfoBean = new ExpertInfoBean();
                            String oldExpertId = lists.get(i).get(0);
                            String expertName = lists.get(i).get(1);
                            String expertUnitname = lists.get(i).get(2);
                            String expertType = lists.get(i).get(3);
                            expertInfoBean.setCreateDate(new Date());
                            expertInfoBean.setTaskId(newId);
                            expertInfoBean.setExpertType(expertType);
                            expertInfoBean.setOldExpertId(oldExpertId);
                            expertInfoBean.setExpertName(expertName);
                            expertInfoBean.setUsageState((short) 1);
                            expertInfoBean.setExpertUnitname(expertUnitname);
                            expertInfoBean.setExpertId(UUID.randomUUID().toString());
                            iExpertInfoServcie.insertSelective(expertInfoBean);
                        }
                    }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }.start();


        return result.success(data,"查询成功") ;
    }

    /**
     * 通过任务ID查询企业或者是专家
     *
     * @param taskId 任务id
     * @date 2019-8-2
     */
    @RequestMapping("/selectZjOrQyByTaskInfoId")
    @ResponseBody
    public Object selectZjOrQyByTaskInfoId(String taskId) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);

        if (taskInfoBean.getPublicType() == (short) 1) {
            List<EntInfoBean> entInfoBeanList = iEntInfoService.selectByTaskId(taskId);
            data.put("type","1");
            data.put("taskId", taskId);
            data.put("list", entInfoBeanList);
            data.put("listSize",entInfoBeanList.size());
            result.success(data, "查询成功");
        }
        if (taskInfoBean.getPublicType() == (short) 2) {
            List<ExpertInfoBean> expertInfoBeanList = iExpertInfoServcie.selectByTaskId(taskId);
            data.put("type","2");
            data.put("taskId", taskId);
            data.put("list", expertInfoBeanList);
            data.put("listSize",expertInfoBeanList.size());
            result.success(data, "查询成功");
        }
        return result.success(data, "查询成功");
    }

    /**
     * 通过数量随机任务ID随机插入企业或专家
     *
     * @param taskId 任务ID
     * @param count  随机数量
     * @date 2019-8-6
     */
    @RequestMapping("/insertSjQyOrZj")
    @ResponseBody
    public Object insertSjQyOrZj(String taskId, int count) {
        if (count == 0) {
            count = 1;
        } else {
            count = count + 1;
        }
        ResultBean<JSONObject> result = new ResultBean<>();

        TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
        if (taskInfoBean == null) {
            return result.error("查询失败");
        }

        //修改任务的状态
        taskInfoBean.setUsageState((short) 2);
        iTaskInfoService.updateByPrimaryKeySelective(taskInfoBean);
        //插入企业到数据库
        if (taskInfoBean.getPublicType() == (short) 1) {
            List<EntInfoBean> entInfoBeanList = iEntInfoService.selectSjQyByTaskId(taskId, count);
            iRandomResultsService.insertEntInfoBean(entInfoBeanList, taskId);
            return result.success(null, "插入成功");
        }
        //插入专家到数据库
        if (taskInfoBean.getPublicType() == (short) 2) {
            List<ExpertInfoBean> expertInfoBeanList = iExpertInfoServcie.selectSjZjByTaskId(taskId, count);
            iRandomResultsService.insertExpertInfoBean(expertInfoBeanList, taskId);
            return result.success(null, "插入成功");
        }
        return result.error("查询失败");
    }

    /**
     * 通过任务ID查询企业或专家
     *
     * @param taskId 任务ID
     * @date 2019-8-6
     */
    @RequestMapping("/selectSjQyOrZj")
    @ResponseBody
    public Object selectSjQyOrZj(String taskId) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
        if (taskInfoBean == null) {
            return result.error("查询失败");
        }
        List<RandomResultsBean> randomResultsBeanList = iRandomResultsService.selectByTaskId(taskId);
        List<String> entInfoIdList = new ArrayList<>();
        List<String> expertInfoIdList = new ArrayList<>();

        randomResultsBeanList.forEach(randomResultsBean -> {
            if (randomResultsBean.getType() == 5) {
                entInfoIdList.add(randomResultsBean.getRelateId());
            }
            if (randomResultsBean.getType() == 6) {
                expertInfoIdList.add(randomResultsBean.getRelateId());
            }
        });
        //查询企业
        if (taskInfoBean.getPublicType() == (short) 1) {
            List<EntInfoBean> entInfoBeanList = iEntInfoService.selectByEntIdList(entInfoIdList);
            List<String> infoBeanList=new ArrayList<>();
            entInfoBeanList.forEach(entInfoBean -> {
                infoBeanList.add(entInfoBean.getEntName());
            });
            data.put("infoBeanList", infoBeanList);
            data.put("type","1");
        }
        //查询专家
        if (taskInfoBean.getPublicType() == (short) 2) {
            List<ExpertInfoBean> expertInfoBeanList = iExpertInfoServcie.selectByExpertIdList(expertInfoIdList);
            List<String> infoBeanList=new ArrayList<>();
            expertInfoBeanList.forEach(expertInfoBean -> {
                infoBeanList.add(expertInfoBean.getExpertName());
            });
            data.put("infoBeanList", infoBeanList);
            data.put("type","2");
        }
        return result.success(data, "查询成功");
    }
}



