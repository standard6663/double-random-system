package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.metadata.Sheet;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.*;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.RandomResultsBeanMapper;
import www.susing.cn.doublerandomsystem.service.*;
import www.susing.cn.doublerandomsystem.util.DateUtil;
import www.susing.cn.doublerandomsystem.util.ResultBean;
import www.susing.cn.doublerandomsystem.util.StringUtil;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.sql.Clob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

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
                if(qyIdList.size()!=0){
                    int total = iQyEntInfoService.selectCountQyEntInfoByqyIdListFy(qyIdList);
                    List<QyEntInfoBean> qyEntInfoBeanList = iQyEntInfoService.selectQyEntInfoByqyIdListFy(qyIdList, page, size,total);
                    data.put("listSize",total);
                    if (qyEntInfoBeanList.size()>0) {
                        qyEntInfoBeanList.forEach(qyEntInfoBean -> {
                            JSONObject data2 = new JSONObject();
                            data2.put("id", qyEntInfoBean.getId());
                            data2.put("dwmc", qyEntInfoBean.getDecDwmc());
                            data2.put("xydm", qyEntInfoBean.getDecTyshxydm());
                            data2.put("dz", qyEntInfoBean.getDecJycs());
//                            List<RandomResultsBean> entlist = iRandomResultsService.getEntResult(taskId,qyEntInfoBean.getId());
//                            if(entlist.size()>0){
//                                RandomResultsBean ent = entlist.get(0);
//                                data2.put("proType", ent.getProType());
//                            }
                            data2.put("proType", qyEntInfoBean.getTypeinfoId());
                            data2.put("doubleState", qyEntInfoBean.getDoubleRandomState());
                            jsonArray.add(data2);
                        });
                        data.put("jsonArray", jsonArray);
                    }
                }
            }
            if (taskInfoBean.getTaskType() == (short) 3) {
                if(jgIdList.size()!=0){
                    int total = iJgLaboraInfoService.selectCountJgLaboraInfoBeanByjgIdListFy(jgIdList);
                    List<JgLaboraInfoBean> jgLaboraInfoBeanList = iJgLaboraInfoService.selectJgLaboraInfoBeanByjgIdListFy(jgIdList, page, size,total);
                    data.put("listSize",total);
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
                    }
                }

            }

            if(taskInfoBean.getTaskType()==(short)4){
            if (taskInfoBean.getPublicType() == (short) 1) {
                int total = iEntInfoService.selectCountQyEntInfoBeanByqyIdListFy(newqyIdList);
                List<EntInfoBean> entInfoBeanList=iEntInfoService.selectQyEntInfoBeanByqyIdListFy(newqyIdList,page,size,total);
                data.put("listSize",total);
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
                    int total = iOrgZjUserService.selectCountOrgZjUserBeanByzjIdListFy(qyZjIdList);
                    List<OrgZjUserBean> orgZjUserBeanList = iOrgZjUserService.selectOrgZjUserBeanByzjIdListFy(qyZjIdList, page, size,total);
                    data.put("listSize",total);
                    if (orgZjUserBeanList.size()>0) {
                        orgZjUserBeanList.forEach(orgZjUserBean -> {
                            JSONObject data2 = new JSONObject();
                            data2.put("id", orgZjUserBean.getId());
                            data2.put("zjName", orgZjUserBean.getZjName());
                            data2.put("zjUnitname", orgZjUserBean.getZjUnitname());
                            data2.put("expertType", orgZjUserBean.getZjPszyxl());
                            if(orgZjUserBean.getIsAlternative()==1){
                                data2.put("doubleState", "备选");
                            }else if(orgZjUserBean.getIsAlternative()==3){
                                data2.put("doubleState", "组长");
                            }else{
                                data2.put("doubleState", "组员");
                            }

                            jsonArray.add(data2);
                        });
                        data.put("jsonArray", jsonArray);
                    }}

            }
            if (taskInfoBean.getTaskType() == (short) 3) {
                if(jgZjIdList.size()!=0){
                    int total = iOrgZjUserJyjcService.selectCountOrgZjUserJyjcBeanByzjIdListFy(jgZjIdList);
                    List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList = iOrgZjUserJyjcService.selectOrgZjUserJyjcBeanByzjIdListFy(jgZjIdList, page, size,total);
                    data.put("listSize",total);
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
                int total = iExpertInfoServcie.selectCountExpertInfoBeanByzjIdListFy(zjIdList);
                List<ExpertInfoBean> expertInfoBeanList= iExpertInfoServcie.selectExpertInfoBeanByzjIdListFy(zjIdList, page, size,total);
                data.put("listSize",total);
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

    /**
     * 查询导出随机结果数据
     */
    @RequestMapping(value = "/searchExportResult")
    public void searchExportResult(String taskId,HttpServletRequest request, HttpServletResponse response) throws IOException {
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

            List<List<String>> qyList = new ArrayList<>();
            if (taskInfoBean.getTaskType() == (short) 1) {
                if(qyIdList.size()!=0){
                    List<QyEntInfoBean> qyEntInfoBeanList = iQyEntInfoService.selectQyEntInfoByqyIdList(qyIdList);
                    List<String> toplist = new ArrayList<>();
                    toplist.add("企业编号");
                    toplist.add("企业名称");
                    toplist.add("统一社会性用代码");
                    toplist.add("地址");
                    qyList.add(toplist);
                    if (qyEntInfoBeanList.size()>0) {
                        qyEntInfoBeanList.forEach(qyEntInfoBean -> {
                            List<String> qList = new ArrayList<>();
                            qList.add(qyEntInfoBean.getId());
                            qList.add(qyEntInfoBean.getDecDwmc());
                            qList.add(qyEntInfoBean.getDecTyshxydm());
                            qList.add(qyEntInfoBean.getDecJycs());
                            qyList.add(qList);
                        });
                    }
                }
            }else if (taskInfoBean.getTaskType() == (short) 3) {
                if(jgIdList.size()!=0){
                    List<JgLaboraInfoBean> jgLaboraInfoBeanList = iJgLaboraInfoService.selectJgLaboraInfoBeanByjgIdList(jgIdList);
                    List<String> toplist = new ArrayList<>();
                    toplist.add("企业编号");
                    toplist.add("企业名称");
                    toplist.add("统一社会性用代码");
                    toplist.add("地址");
                    qyList.add(toplist);
                    if (jgLaboraInfoBeanList.size()>0) {
                        jgLaboraInfoBeanList.forEach(jgLaboraInfoBean -> {
                            List<String> qList = new ArrayList<>();
                            qList.add(jgLaboraInfoBean.getLiid());
                            qList.add(jgLaboraInfoBean.getLaboraname());
                            qList.add(jgLaboraInfoBean.getDecTyshxydm());
                            qList.add(jgLaboraInfoBean.getLaboraaddress());
                            qyList.add(qList);
                        });
                    }
                }
            }else if(taskInfoBean.getTaskType()==(short)4){
                if (taskInfoBean.getPublicType() == (short) 1) {
                    List<EntInfoBean> entInfoBeanList=iEntInfoService.selectByEntIdList(newqyIdList);
                    List<String> toplist = new ArrayList<>();
                    toplist.add("企业编号");
                    toplist.add("原系统编号");
                    toplist.add("企业名称");
                    toplist.add("统一社会性用代码");
                    toplist.add("地址");
                    qyList.add(toplist);
                    if (entInfoBeanList.size()>0) {
                        entInfoBeanList.forEach(qyEntInfoBean -> {
                            List<String> qList = new ArrayList<>();
                            qList.add(qyEntInfoBean.getEntId());
                            qList.add(qyEntInfoBean.getOldEntId());
                            qList.add(qyEntInfoBean.getEntName());
                            qList.add(qyEntInfoBean.getTyshxydm());
                            qList.add(qyEntInfoBean.getEntAddress());
                            qyList.add(qList);
                        });
                    }
                }
            }

            List<List<String>> zjList = new ArrayList<>();
            if (taskInfoBean.getTaskType() == (short) 1) {
                if(qyZjIdList.size()!=0){
                    List<OrgZjUserBean> orgZjUserBeanList = iOrgZjUserService.selectOrgZjUserBeanByzjIdList(qyZjIdList);
                    List<String> toplist = new ArrayList<>();
                    toplist.add("专家编号");
                    toplist.add("专家名称");
                    toplist.add("所属单位");
                    toplist.add("所属领域");
                    zjList.add(toplist);
                    if (orgZjUserBeanList.size()>0) {
                        orgZjUserBeanList.forEach(orgZjUserBean -> {
                            List<String> zList = new ArrayList<>();
                            zList.add(orgZjUserBean.getId());
                            zList.add(orgZjUserBean.getZjName());
                            zList.add(orgZjUserBean.getZjUnitname());
                            zList.add(orgZjUserBean.getZjPszyxl());
                            zjList.add(zList);
                        });
                    }}

            }else if (taskInfoBean.getTaskType() == (short) 3) {
                if(jgZjIdList.size()!=0){
                    List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList = iOrgZjUserJyjcService.selectOrgZjUserJyjcBeanByzjIdList(jgZjIdList);
                    List<String> toplist = new ArrayList<>();
                    toplist.add("专家编号");
                    toplist.add("专家名称");
                    toplist.add("所属单位");
                    toplist.add("所属领域");
                    zjList.add(toplist);
                    if (orgZjUserJyjcBeanList.size()>0) {
                        orgZjUserJyjcBeanList.forEach(orgZjUserJyjcBean -> {
                            List<String> zList = new ArrayList<>();
                            zList.add(orgZjUserJyjcBean.getId());
                            zList.add(orgZjUserJyjcBean.getZjName());
                            zList.add(orgZjUserJyjcBean.getZjUnitname());
                            zList.add(orgZjUserJyjcBean.getZjZy());
                            zjList.add(zList);
                        });
                    }
                }

            }else if(taskInfoBean.getTaskType() == (short)4){
                if (taskInfoBean.getPublicType() == (short) 2) {
                    List<ExpertInfoBean> expertInfoBeanList= iExpertInfoServcie.selectByExpertIdList(zjIdList);
                    List<String> toplist = new ArrayList<>();
                    toplist.add("专家编号");
                    toplist.add("原系统编号");
                    toplist.add("专家名称");
                    toplist.add("所属单位");
                    toplist.add("所属领域");
                    zjList.add(toplist);
                    if (expertInfoBeanList.size()>0) {
                        expertInfoBeanList.forEach(orgZjUserBean -> {
                            List<String> zList = new ArrayList<>();
                            zList.add(orgZjUserBean.getExpertId());
                            zList.add(orgZjUserBean.getOldExpertId());
                            zList.add(orgZjUserBean.getExpertName());
                            zList.add(orgZjUserBean.getExpertUnitname());
                            zList.add(orgZjUserBean.getExpertType());
                            zjList.add(zList);
                        });
                    }
                }
            }
        exportResultExcel(response,qyList,zjList,taskInfoBean.getTaskName());
    }

    /**
     * 导出随机结果
     */
    @RequestMapping(value = "/exportResultExcel")
    public void exportResultExcel(HttpServletResponse res,List<List<String>> qyList,List<List<String>> zjList,String taskName) throws IOException {
        OutputStream out = res.getOutputStream();
        try {
            ExcelWriter writer = new ExcelWriter(out, ExcelTypeEnum.XLSX);
            if(qyList.size()!=0){
                //写第一个sheet, sheet1  数据全是List<String> 无模型映射关系
                Sheet sheet1 = new Sheet(1);
                sheet1.setSheetName("企业信息");
                //设置自适应宽度
                sheet1.setAutoWidth(Boolean.TRUE);
                writer.write0(qyList, sheet1);
            }
            if(zjList.size()!=0){
                //写第一个sheet, sheet1  数据全是List<String> 无模型映射关系
                Sheet sheet2 = new Sheet(2);
                sheet2.setSheetName("专家信息");
                //设置自适应宽度
                sheet2.setAutoWidth(Boolean.TRUE);
                writer.write0(zjList, sheet2);
            }
            //设置返回头
            res.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(taskName + ".xlsx", "UTF-8"));
            //设置返回头
            res.setHeader("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            //先关闭writer的输出流
            writer.finish();
            //再写入缓存
            out.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                out.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 导出随机结果
     */
    @RequestMapping(value = "/searchExportResultAll")
    public void searchExportResultAll(HttpServletResponse res) throws IOException {
        OutputStream out = res.getOutputStream();
        ExcelWriter writer = new ExcelWriter(out, ExcelTypeEnum.XLSX);
        //查任务
        List<TaskInfoBean> tasklist = iTaskInfoService.getAllTask();
        for (int i=0;i<tasklist.size();i++) {
            //循环任务产品名称去重“+”拼接
            //---------------------------------------------------------------------------------------------------
            //写第一个sheet, sheet1  数据全是List<String> 无模型映射关系
            Sheet sheet1 = new Sheet(i+1);
            StringBuffer sb = new StringBuffer();

            List<RandomResultsBean> entlist = iRandomResultsService.selectByTaskId(tasklist.get(i).getTaskId());

            List<List<String>> list = new ArrayList<>();
            List<String> listheaderqy = new ArrayList<>();
            listheaderqy.add("序号");
            listheaderqy.add("单位名称");
            listheaderqy.add("统一社会信用代码");
            listheaderqy.add("联系人");
            listheaderqy.add("联系电话");
            listheaderqy.add("法定代表人");
            listheaderqy.add("地址");
            listheaderqy.add("获证产品名称");
            listheaderqy.add("备注");
            list.add(listheaderqy);

            List<String> qyidlist = new ArrayList<>();
            List<String> zjidlist = new ArrayList<>();
            List<String> pronamelist  = new ArrayList<>();
            //企业信息序号、名称、地址、产品名称
            for (RandomResultsBean randomResultsBean : entlist) {
                if(randomResultsBean.getType()==1){
                    qyidlist.add(randomResultsBean.getRelateId());
//                    if(!pronamelist.contains(randomResultsBean.getProType())){
//                        pronamelist.add(randomResultsBean.getProType());
//                    }
                }else{
                    zjidlist.add(randomResultsBean.getRelateId());
                }
            }


            if(qyidlist.size()>0){
                List<QyEntInfoBean> qyEntInfoBeanList = iQyEntInfoService.selectQyEntInfoByqyIdList(qyidlist);
                for (int i1 = 0; i1 < qyEntInfoBeanList.size(); i1++) {
                    List<String> listqy = new ArrayList<>();
                    listqy.add(i1+1+"");
                    listqy.add(qyEntInfoBeanList.get(i1).getDecDwmc());
                    listqy.add(qyEntInfoBeanList.get(i1).getDecTyshxydm());
                    listqy.add(qyEntInfoBeanList.get(i1).getDecLxr());
                    listqy.add(qyEntInfoBeanList.get(i1).getDecLxrdh());
                    listqy.add(qyEntInfoBeanList.get(i1).getDecFddbrhfzr());
                    listqy.add(qyEntInfoBeanList.get(i1).getDecJycs());
//                    List<RandomResultsBean> entlist1 = iRandomResultsService.getEntResult(tasklist.get(i).getTaskId(),qyEntInfoBeanList.get(i1).getId());
//                    if(entlist1.size()>0){
//                        RandomResultsBean ent = entlist1.get(0);
//                        listqy.add(ent.getProType());
//                    }
                    listqy.add(qyEntInfoBeanList.get(i1).getTypeinfoId());
                    if(qyEntInfoBeanList.get(i1).getDoubleRandomState()==4){
                        listqy.add("备选");
                    }

                    if(!pronamelist.contains(qyEntInfoBeanList.get(i1).getTypeinfoId())){
                        pronamelist.add(qyEntInfoBeanList.get(i1).getTypeinfoId());
                    }

                    list.add(listqy);
                }
            }


            list.add(new ArrayList<>());
            list.add(new ArrayList<>());
            list.add(new ArrayList<>());
            if(zjidlist.size()>0){
                List<String> listheaderzj = new ArrayList<>();
                listheaderzj.add("序号");
                listheaderzj.add("专家姓名");
                listheaderzj.add("专家领域");
                listheaderzj.add("备注");
                list.add(listheaderzj);

            //专家信息间隔3行 序号、名称、领域

                List<OrgZjUserBean> orgZjUserBeanList = iOrgZjUserService.selectOrgZjUserBeanByzjIdList(zjidlist);
                for (int j = 0; j < orgZjUserBeanList.size(); j++) {
                    List<String> listzj = new ArrayList<>();
                    listzj.add(j+1+"");
                    listzj.add(orgZjUserBeanList.get(j).getZjName());
                    listzj.add(orgZjUserBeanList.get(j).getZjPszyxl());
                    if(orgZjUserBeanList.get(j).getIsAlternative()==3){
                        listzj.add("组长");
                    }else if(orgZjUserBeanList.get(j).getIsAlternative()==1){
                        listzj.add("备选");
                    }else{
                        listzj.add("组员");
                    }

                    list.add(listzj);
                }

            }

            list.add(new ArrayList<>());
            list.add(new ArrayList<>());
            list.add(new ArrayList<>());
            //证书信息
            if(qyidlist.size()>0){
                List<String> listheaderzs = new ArrayList<>();
                listheaderzs.add("序号");
                listheaderzs.add("证照编号");
                listheaderzs.add("证照持有主体");
                listheaderzs.add("证照持有主体代码");
                listheaderzs.add("发证日期");
                listheaderzs.add("有效期至");
                listheaderzs.add("产品单元");
                listheaderzs.add("产品品种");
                listheaderzs.add("住所");
                listheaderzs.add("生产地址");
                listheaderzs.add("产品名称");
                listheaderzs.add("联系人姓名");
                listheaderzs.add("联系人电话");
                listheaderzs.add("所属市州");
                listheaderzs.add("事项申报类型");
//                listheaderzs.add("事项名称");
                listheaderzs.add("申请类型");
                list.add(listheaderzs);

                if(("081").equals(tasklist.get(i).getFoodPack()) || ("082").equals(tasklist.get(i).getFoodPack())){
                    List<Map<String,Object>> qyZsInfoList = iQyEntInfoService.selectQySpzsInfoByqyIdList(qyidlist);
                    for (int k = 0; k < qyZsInfoList.size(); k++) {
                        List<String> listzs = new ArrayList<>();
                        listzs.add(k+1+"");
                        listzs.add(qyZsInfoList.get(k).get("LIC_NUMBER")==null?"":qyZsInfoList.get(k).get("LIC_NUMBER").toString());
                        listzs.add(qyZsInfoList.get(k).get("DEC_DWMC")==null?"":qyZsInfoList.get(k).get("DEC_DWMC").toString());
                        listzs.add(qyZsInfoList.get(k).get("DEC_TYSHXYDM")==null?"":qyZsInfoList.get(k).get("DEC_TYSHXYDM").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_VALID_TIME_BEGIN")==null?"":qyZsInfoList.get(k).get("LIC_VALID_TIME_BEGIN").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_VALID_TIME_END")==null?"":qyZsInfoList.get(k).get("LIC_VALID_TIME_END").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_F1_CPDY")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_F1_CPDY").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_F1_CPPZ")==null?"":ClobToString((Clob)qyZsInfoList.get(k).get("LIC_QGGYCP_F1_CPPZ")));
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_SP_ZS")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_SP_ZS").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_SP_SCDZ")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_SP_SCDZ").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_SP_CPMC")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_SP_CPMC").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_LXR")==null?"":qyZsInfoList.get(k).get("LIC_LXR").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_LXR_PHONE")==null?"":qyZsInfoList.get(k).get("LIC_LXR_PHONE").toString());
                        listzs.add(qyZsInfoList.get(k).get("XZQH_MC")==null?"":qyZsInfoList.get(k).get("XZQH_MC").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_TYPE")==null?"":qyZsInfoList.get(k).get("LIC_TYPE").toString());
//                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_F1_SXMC")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_F1_SXMC").toString());

                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_F1_SQLX")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_F1_SQLX").toString());

                        list.add(listzs);
                    }
                }else{
                    List<Map<String,Object>> qyZsInfoList = iQyEntInfoService.selectQyZsInfoByqyIdList(qyidlist);
                    for (int k = 0; k < qyZsInfoList.size(); k++) {
                        List<String> listzs = new ArrayList<>();
                        listzs.add(k+1+"");
                        listzs.add(qyZsInfoList.get(k).get("LIC_NUMBER")==null?"":qyZsInfoList.get(k).get("LIC_NUMBER").toString());
                        listzs.add(qyZsInfoList.get(k).get("DEC_DWMC")==null?"":qyZsInfoList.get(k).get("DEC_DWMC").toString());
                        listzs.add(qyZsInfoList.get(k).get("DEC_TYSHXYDM")==null?"":qyZsInfoList.get(k).get("DEC_TYSHXYDM").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_VALID_TIME_BEGIN")==null?"":qyZsInfoList.get(k).get("LIC_VALID_TIME_BEGIN").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_VALID_TIME_END")==null?"":qyZsInfoList.get(k).get("LIC_VALID_TIME_END").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_F1_CPDY")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_F1_CPDY").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_F1_CPPZ")==null?"":ClobToString((Clob)qyZsInfoList.get(k).get("LIC_QGGYCP_F1_CPPZ")));
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_ZS")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_ZS").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_SCDZ")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_SCDZ").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_CPMC")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_CPMC").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_LXR")==null?"":qyZsInfoList.get(k).get("LIC_LXR").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_LXR_PHONE")==null?"":qyZsInfoList.get(k).get("LIC_LXR_PHONE").toString());
                        listzs.add(qyZsInfoList.get(k).get("XZQH_MC")==null?"":qyZsInfoList.get(k).get("XZQH_MC").toString());
                        listzs.add(qyZsInfoList.get(k).get("LIC_TYPE")==null?"":qyZsInfoList.get(k).get("LIC_TYPE").toString());
//                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_F1_SXMC")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_F1_SXMC").toString());

                        listzs.add(qyZsInfoList.get(k).get("LIC_QGGYCP_F1_SQLX")==null?"":qyZsInfoList.get(k).get("LIC_QGGYCP_F1_SQLX").toString());

                        list.add(listzs);
                    }
                }

            }

            for (String s : pronamelist) {
                sb.append(s);
                sb.append("、");
            }
            String proname = "";
            if(sb.length()>0){
                proname = sb.substring(0,sb.length()-1);
            }
            sheet1.setSheetName(proname+(i+1));
            //设置自适应宽度
            sheet1.setAutoWidth(Boolean.TRUE);

            writer.write0(list, sheet1);
        }
//-----------------------------------------------------------------------------------------------------

        //设置返回头
        res.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode("2020年度生产许可获证企业“双随机、一公开”监督检查" + ".xlsx", "UTF-8"));
        //设置返回头
        res.setHeader("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        //先关闭writer的输出流
        writer.finish();
        //再写入缓存
        out.flush();
    }

    // 将字CLOB转成STRING类型
    public String ClobToString(Clob clob){

        String reString = "";
        try{
            java.io.Reader is = clob.getCharacterStream();// 得到流
            BufferedReader br = new BufferedReader(is);
            String s = br.readLine();
            StringBuffer sb = new StringBuffer();
            while (s != null) {// 执行循环将字符串全部取出付值给StringBuffer由StringBuffer转成STRING
                sb.append(s);
                s = br.readLine();
            }
            reString = sb.toString();
        }catch(Exception e){
            e.printStackTrace();
        }

        return reString;
    }
}
