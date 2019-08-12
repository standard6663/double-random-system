package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.excel.support.ExcelTypeEnum;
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
import www.susing.cn.doublerandomsystem.util.EasyExcelUtil;
import www.susing.cn.doublerandomsystem.util.IpAddress;
import www.susing.cn.doublerandomsystem.util.ResultBean;

import javax.annotation.Resource;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import static org.apache.tomcat.util.file.ConfigFileLoader.getInputStream;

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
     * 通过Ip查询任务
     *
     * @date 2019-8-6
     */
    @RequestMapping("/selectTaskInfoByIp")
    @ResponseBody
    public Object selectTaskInfoByIp() {
        String ipAddress = IpAddress.getipAddress();
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        TaskInfoBean taskInfoBean = iTaskInfoService.selectByIpAddress(ipAddress);
        if (taskInfoBean == null) {
            return result.error("查询失败");
        }
        data.put("taskInfoBeanId", taskInfoBean.getTaskId());
        return result.success(data, "查询成功");
    }


    /**
     * 导入到数据库
     *
     * @date 2019-8-6
     */
    public Object testExcel2003NoModel() throws Exception {

        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        InputStream inputStream = getInputStream("loan1.xls");
        try {
            List<List<String>> lists = EasyExcelUtil.readExcelWithStringList(inputStream, ExcelTypeEnum.XLS);
            String type = lists.get(0).get(1);
            if (type.equals("1")) {
                String taskId = iTaskInfoService.insertEntInfoBean();
                data.put("taskId", taskId);
                for (int i = 0; i < lists.size() && i > 2; i++) {
                    EntInfoBean entInfoBean = new EntInfoBean();
                    String oldEntId = lists.get(i).get(0);
                    String entName = lists.get(i).get(1);
                    String entAddress = lists.get(i).get(2);
                    String tyshxydm = lists.get(i).get(3);
                    entInfoBean.setUsageState((short) 1);
                    entInfoBean.setTaskId(taskId);
                    entInfoBean.setTyshxydm(tyshxydm);
                    entInfoBean.setEntAddress(entAddress);
                    entInfoBean.setCreateDate(new Date());
                    entInfoBean.setEntName(entName);
                    entInfoBean.setEntId(UUID.randomUUID().toString());
                    entInfoBean.setOldEntId(oldEntId);
                    iEntInfoService.insertSelective(entInfoBean);
                }
            }
            if (type.equals("2")) {
                String taskId = iTaskInfoService.insertExpertInfoBean();
                data.put("taskId", taskId);
                for (int i = 0; i < lists.size() && i > 2; i++) {
                    ExpertInfoBean expertInfoBean = new ExpertInfoBean();
                    String oldExpertId = lists.get(i).get(0);
                    String expertName = lists.get(i).get(1);
                    String expertUnitname = lists.get(i).get(2);
                    String expertType = lists.get(i).get(3);
                    expertInfoBean.setCreateDate(new Date());
                    expertInfoBean.setTaskId(taskId);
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

        } finally {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return result.success(data, "查询成功");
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
        if (taskInfoBean == null) {
            return result.error("查询失败");
        }
        if (taskInfoBean.getTaskType() == (short) 4) {
            List<EntInfoBean> entInfoBeanList = iEntInfoService.selectByTaskId(taskId);
            ;
            String taskIdByqy = iTaskInfoService.insertEntInfoBean();
            iEntInfoService.insertEntInfoBean(entInfoBeanList, taskIdByqy);
            data.put("taskId", taskIdByqy);
            data.put("list", entInfoBeanList);
            result.success(data, "查询成功");
        }
        if (taskInfoBean.getTaskType() == (short) 5) {
            List<ExpertInfoBean> expertInfoBeanList = iExpertInfoServcie.selectByTaskId(taskId);
            String taskIdByZj = iTaskInfoService.insertExpertInfoBean();
            iExpertInfoServcie.insertExpertInfoBean(expertInfoBeanList, taskIdByZj);
            data.put("taskId", taskIdByZj);
            data.put("list", expertInfoBeanList);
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
        taskInfoBean.setUsageState((short) 2);
        iTaskInfoService.updateByPrimaryKeySelective(taskInfoBean);
        if (taskInfoBean.getTaskType() == (short) 4) {
            List<EntInfoBean> entInfoBeanList = iEntInfoService.selectSjQyByTaskId(taskId, count);
            iRandomResultsService.insertEntInfoBean(entInfoBeanList, taskId);
            return result.success(null, "插入成功");
        }
        if (taskInfoBean.getTaskType() == (short) 5) {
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
        if (taskInfoBean.getTaskType() == (short) 4) {
            List<EntInfoBean> entInfoBeanList = iEntInfoService.selectByEntIdList(entInfoIdList);
            data.put("list", entInfoBeanList);
        }
        if (taskInfoBean.getTaskType() == (short) 5) {
            List<ExpertInfoBean> expertInfoBeanList = iExpertInfoServcie.selectByExpertIdList(expertInfoIdList);
            data.put("list", expertInfoBeanList);
        }
        return result.success(data, "查询成功");
    }
}



