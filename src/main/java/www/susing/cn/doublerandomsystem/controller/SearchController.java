package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.service.*;
import www.susing.cn.doublerandomsystem.util.DateUtil;
import www.susing.cn.doublerandomsystem.util.ResultBean;
import www.susing.cn.doublerandomsystem.util.StringUtil;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/31
 */
@CrossOrigin
@Controller
@RequestMapping("/SearchController")
public class SearchController {

    @Resource
    private ITaskInfoService iTaskInfoService;
    @Resource
    private IRandomResultsService iRandomResultsService;
    @Resource
    private IOrgZjUserService iOrgZjUserService;
    @Resource
    private IOrgZjUserJyjcService iOrgZjUserJyjcService;
    @Resource
    private IQyEntInfoService iQyEntInfoService;
    @Resource
    private IJgLaboraInfoService iJgLaboraInfoService;
    @Resource
    private IExpertInfoServcie iExpertInfoServcie;
    @Resource
    private IEntInfoService iEntInfoService;


    /**
     * 通过任务时间或者任务名称或者任务类型查询任务
     *
     * @param taskType   任务类型
     * @param taskName   任务名称
     * @param createDate 创建时间
     * @date 2019-7-31
     */
    @RequestMapping("/selectTaskInfo")
    @ResponseBody
    public Object selectTaskInfo(String taskType, String taskName, String createDate) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        data.put("taskType", taskType);
        data.put("taskName", taskName);
        data.put("createDate", createDate);
        short type = 0;
        if (!StringUtil.isEmpty(taskType)) {
            type = Short.parseShort(taskType);
        }
        Date date = null;
        Short usageState = (short) 2;
        if (!StringUtil.isEmpty(createDate)) {
            date = DateUtil.toDateFromYearMonthDayPattern(createDate);
        }
        List<TaskInfoBean> taskInfoBeanList = iTaskInfoService.selectTaskInfoListBytaskTypeOrtaskNameOrcreateDate(type, taskName, date, usageState);
        JSONArray jsonArray = new JSONArray();
        taskInfoBeanList.forEach(taskInfoBean -> {
            JSONObject data2 = new JSONObject();
            data2.put("taskId", taskInfoBean.getTaskId());
            data2.put("taskName", taskInfoBean.getTaskName());
            data2.put("taskType", taskInfoBean.getTaskType());
            data2.put("publicType",taskInfoBean.getPublicType());
            data2.put("createDate", DateUtil.toStringInYearMonthDayHourMinSszPattern(taskInfoBean.getCreateDate()));
            jsonArray.add(data2);
        });
        data.put("jsonArray", jsonArray);
        return result.success(data, "查询成功");
    }

    /**
     * 通过任务Id和任务类型查询企业或专家
     *
     * @date 2019-8-2
     */
    @RequestMapping("/selectQyOrZjByTaskIdAndType")
    @ResponseBody
    public Object selectQyOrZjByTaskIdAndType(String taskId, String type, @RequestParam(value = "page", required = false, defaultValue = "1") int page, @RequestParam(value = "size", required = false, defaultValue = "10") int size) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();

        TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
        List<RandomResultsBean> randomResultsBeanList = iRandomResultsService.selectByTaskId(taskId);
        List<String> qyIdList = new ArrayList<>();
        List<String> qyZjIdList = new ArrayList<>();
        List<String> jgIdList = new ArrayList<>();
        List<String> jgZjIdList = new ArrayList<>();
        List<String> newqyIdList = new ArrayList<>();
        List<String> zjIdList = new ArrayList<>();
        randomResultsBeanList.forEach(randomResultsBean -> {
            if (randomResultsBean.getType() == (short) 1) {
                qyIdList.add(randomResultsBean.getRelateId());
            }
            if (randomResultsBean.getType() == (short) 3) {
                jgIdList.add(randomResultsBean.getRelateId());
            }

            if (randomResultsBean.getType() == (short) 2) {
                qyZjIdList.add(randomResultsBean.getRelateId());
            }
            if (randomResultsBean.getType() == (short) 4) {
                jgZjIdList.add(randomResultsBean.getRelateId());
            }
            if(randomResultsBean.getType() == (short) 5){
                newqyIdList.add(randomResultsBean.getRelateId());
            }
            if (randomResultsBean.getType() == (short) 6) {
                zjIdList.add(randomResultsBean.getRelateId());
            }
        });

        if ("1".equals(type)) {
            JSONArray jsonArray = new JSONArray();
            if (taskInfoBean.getTaskType() == (short) 1) {
                if(qyIdList.size()!=0){List<QyEntInfoBean> qyEntInfoBeanList = iQyEntInfoService.selectQyEntInfoByqyIdListFy(qyIdList, page, size);
                    data.put("listSize",qyEntInfoBeanList.size());
                    if (qyEntInfoBeanList.size()>0) {
                        qyEntInfoBeanList.forEach(qyEntInfoBean -> {
                            JSONObject data2 = new JSONObject();
                            data2.put("id", qyEntInfoBean.getId());
                            data2.put("dwmc", qyEntInfoBean.getDecDwmc());
                            data2.put("xydm", qyEntInfoBean.getDecTyshxydm());
                            data2.put("dz", qyEntInfoBean.getDecJycs());

                            jsonArray.add(data2);
                        });
                        data.put("jsonArray", jsonArray);
                    }} }
            if (taskInfoBean.getTaskType() == (short) 3) {
                if(jgIdList.size()!=0){ List<JgLaboraInfoBean> jgLaboraInfoBeanList = iJgLaboraInfoService.selectJgLaboraInfoBeanByjgIdListFy(jgIdList, page, size);
                    data.put("listSize",jgLaboraInfoBeanList.size());
                    if (jgLaboraInfoBeanList.size()>0) {
                        jgLaboraInfoBeanList.forEach(jgLaboraInfoBean -> {
                            JSONObject data2 = new JSONObject();
                            data2.put("id", jgLaboraInfoBean.getLiid());
                            data2.put("dwmc", jgLaboraInfoBean.getLaboraname());
                            data2.put("xydm", jgLaboraInfoBean.getDecTyshxydm());
                            data2.put("dz", jgLaboraInfoBean.getLaboraaddress());
                            jsonArray.add(data2);
                        });
                        data.put("jsonArray", jsonArray);
                    }}

            }

            if(taskInfoBean.getTaskType()==(short)4){
            if (taskInfoBean.getPublicType() == (short) 1) {
                List<EntInfoBean> entInfoBeanList=iEntInfoService.selectQyEntInfoBeanByqyIdListFy(newqyIdList,page,size);
                data.put("listSize",entInfoBeanList.size());
                if (entInfoBeanList.size()>0) {
                    entInfoBeanList.forEach(qyEntInfoBean -> {
                        JSONObject data2 = new JSONObject();
                        data2.put("id", qyEntInfoBean.getEntId());
                        data2.put("dwmc", qyEntInfoBean.getEntName());
                        data2.put("xydm", qyEntInfoBean.getTyshxydm());
                        data2.put("dz", qyEntInfoBean.getEntAddress());
                        jsonArray.add(data2);
                    });
                    data.put("jsonArray", jsonArray);
                }
            }}
        }
        if ("2".equals(type)) {
            JSONArray jsonArray = new JSONArray();
            if (taskInfoBean.getTaskType() == (short) 1) {
                if(qyZjIdList.size()!=0){
                    List<OrgZjUserBean> orgZjUserBeanList = iOrgZjUserService.selectOrgZjUserBeanByzjIdListFy(qyZjIdList, page, size);
                    data.put("listSize",orgZjUserBeanList.size());
                    if (orgZjUserBeanList.size()>0) {
                        orgZjUserBeanList.forEach(orgZjUserBean -> {
                            JSONObject data2 = new JSONObject();
                            data2.put("id", orgZjUserBean.getId());
                            data2.put("zjName", orgZjUserBean.getZjName());
                            data2.put("zjUnitname", orgZjUserBean.getZjUnitname());
                            data2.put("expertType", orgZjUserBean.getZjPszyxl());
                            jsonArray.add(data2);
                        });
                        data.put("jsonArray", jsonArray);
                    }}

            }
            if (taskInfoBean.getTaskType() == (short) 3) {
                if(jgZjIdList.size()!=0){
                    List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList = iOrgZjUserJyjcService.selectOrgZjUserJyjcBeanByzjIdListFy(jgZjIdList, page, size);
                    data.put("listSize",orgZjUserJyjcBeanList.size());
                    if (orgZjUserJyjcBeanList.size()>0) {
                        orgZjUserJyjcBeanList.forEach(orgZjUserJyjcBean -> {
                            JSONObject data2 = new JSONObject();
                            data2.put("id", orgZjUserJyjcBean.getId());
                            data2.put("zjName", orgZjUserJyjcBean.getZjName());
                            data2.put("zjUnitname", orgZjUserJyjcBean.getZjUnitname());
                            data2.put("expertType", orgZjUserJyjcBean.getZjZy());
                            jsonArray.add(data2);
                        });
                        data.put("jsonArray", jsonArray);
                    }
                }

            }
            if(taskInfoBean.getTaskType() == (short)4){
            if (taskInfoBean.getPublicType() == (short) 2) {
                List<ExpertInfoBean> expertInfoBeanList= iExpertInfoServcie.selectExpertInfoBeanByzjIdListFy(zjIdList, page, size);
                data.put("listSize",expertInfoBeanList.size());
                if (expertInfoBeanList.size()>0) {
                    expertInfoBeanList.forEach(orgZjUserBean -> {
                        JSONObject data2 = new JSONObject();
                        data2.put("id", orgZjUserBean.getExpertId());
                        data2.put("zjName", orgZjUserBean.getExpertName());
                        data2.put("zjUnitname", orgZjUserBean.getExpertUnitname());
                        data2.put("expertType", orgZjUserBean.getExpertType());
                        jsonArray.add(data2);
                    });
                    data.put("jsonArray", jsonArray);
                }
            }
        }}
        return result.success(data, "查询成功");
    }
}
