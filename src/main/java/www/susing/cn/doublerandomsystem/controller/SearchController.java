package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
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
    private IFilterConditionService iFilterConditionService;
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


    /**
     * 通过任务时间或者任务名称或者任务类型查询任务
     *@param taskType 任务类型
     *@param  taskName 任务名称
     *@param  createDate 创建时间
     * @date 2019-7-31
     */
    @RequestMapping("selectTaskInfo")
    @ResponseBody
    private Object selectTaskInfo(String taskType, String taskName, String  createDate){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        data.put("taskType",taskType);
        data.put("taskName",taskName);
        data.put("createDate",createDate);
        short type=0;
        if(!StringUtil.isEmpty(taskType)){
            type=Short.parseShort(taskType);
        }
        Date date=null;
        if(!StringUtil.isEmpty(createDate)){
        date =DateUtil.toDateFromYearMonthDayPattern(createDate);}
        List<TaskInfoBean> taskInfoBeanList=iTaskInfoService.selectTaskInfoListBytaskTypeOrtaskNameOrcreateDate(type,taskName,date);
        data.put("taskInfoBeanList",taskInfoBeanList);
        return result.success(data, "查询成功"); }
    /**
     * 通过任务Id和任务类型查询企业或专家
     * @date 2019-8-2
     */
    @RequestMapping("/selectQyOrZjByTaskIdAndType")
    @ResponseBody
    private Object selectQyOrZjByTaskIdAndType(String taskId,String type){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
        List<RandomResultsBean> randomResultsBeanList= iRandomResultsService.selectByTaskId(taskId);
        List<String> qyIdList=new ArrayList<>();
        List<String> qyZjIdList=new ArrayList<>();
        List<String> jgIdList=new ArrayList<>();
        List<String> jgZjIdList=new ArrayList<>();
        randomResultsBeanList.forEach(randomResultsBean -> {
                    if(randomResultsBean.getType()==(short)1){
                    qyIdList.add(randomResultsBean.getRelateId());
                }
                if(randomResultsBean.getType()==(short)3){
                    jgIdList.add(randomResultsBean.getRelateId()); }

                if(randomResultsBean.getType()==(short)2){
                    qyZjIdList.add(randomResultsBean.getRelateId());
                }
                if(randomResultsBean.getType()==(short)4){
                    jgZjIdList.add(randomResultsBean.getRelateId()); } });
        if(type.equals("1")){
            if(taskInfoBean.getTaskType()==(short)1){
                List<QyEntInfoBean> qyEntInfoBeanList = iQyEntInfoService.selectQyEntInfoByqyIdList(qyIdList);
                data.put("qyList",qyEntInfoBeanList); }
            if(taskInfoBean.getTaskType()==(short)3) {
                List<JgLaboraInfoBean> jgLaboraInfoBeanList = iJgLaboraInfoService.selectJgLaboraInfoBeanByjgIdList(jgIdList);
                data.put("qyList", jgLaboraInfoBeanList); } }
        if(type.equals("2")){
            if(taskInfoBean.getTaskType()==(short)1){
                List<OrgZjUserBean> orgZjUserBeanList =      iOrgZjUserService.selectOrgZjUserBeanByzjIdList(qyZjIdList);
                data.put("zjList",orgZjUserBeanList); }
            if(taskInfoBean.getTaskType()==(short)3) {
                List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList = iOrgZjUserJyjcService.selectOrgZjUserJyjcBeanByzjIdList(jgZjIdList);
                data.put("zjList",orgZjUserJyjcBeanList); } }
        return result.success(data, "查询成功");
    }

}
