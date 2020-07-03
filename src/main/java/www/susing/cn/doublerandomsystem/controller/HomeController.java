package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.DxzqhJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.HyflBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.*;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.TaskInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.*;
import www.susing.cn.doublerandomsystem.util.ResultBean;
import www.susing.cn.doublerandomsystem.util.StringUtil;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/31
 */
@RequestMapping("/HomeController")
@Controller
public class HomeController {
    @Resource
    private IDxzqhService iDxzqhService;
    @Resource
    private IDxzqhJyjcService iDxzqhJyjcService;
    @Resource
    private IProTypeInfoService iProTypeInfoService;
    @Resource
    private IHyflService iHyflService;
    @Resource
    private IQyEntInfoService iQyEntInfoService;
    @Resource
    private IJgLaboraInfoService iJgLaboraInfoService;
    @Resource
    private IFilterConditionService iFilterConditionService;
    @Resource
    private ITaskInfoService iTaskInfoService;
    @Resource
    private IOrgZjUserJyjcService iOrgZjUserJyjcService;
    @Resource
    private IOrgZjUserService iOrgZjUserService;
    @Resource
    private IRandomResultsService iRandomResultsService;

    @Resource
    private TaskInfoBeanMapper taskInfoBeanMapper;
    private final static String One = "1"; //获证企业类型参数

    private final static String Three = "3";//检验检测类型参数

    /**
     * 根据类型跳转首页查询行政区划名称和Id
     *
     * @param type 类型
     * @date 2019-7-31
     */
    @ResponseBody
    @RequestMapping("/selectXzqhByType")
    public Object selectXzqhByType(HttpServletRequest request, @RequestParam(value = "type") String type) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        switch (type) {
            case One:
                List<DxzqhBean> dxzqhBeans = iDxzqhService.selectByXzquhId("420000");
                dxzqhBeans.forEach(dxzqhBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("relateId", dxzqhBean.getId());
                    data2.put("name", dxzqhBean.getXzqhMc());
                    data2.put("type", "1");
                    jsonArray.add(data2);
                });
                break;
            case Three:
                List<DxzqhJyjcBean> dxzqhJyjcBeanList = iDxzqhJyjcService.selectByXzquhId("420000");
                dxzqhJyjcBeanList.forEach(dxzqhJyjcBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("relateId", dxzqhJyjcBean.getXzqhDm());
                    data2.put("name", dxzqhJyjcBean.getXzqhMc());
                    data2.put("type", "1");
                    jsonArray.add(data2);
                });
                break;
            default:
                break;
        }
        data.put("jsonArray", jsonArray);
        return result.success(data, "查询成功");
    }

    /**
     * 根据类型跳转首页查询行业分类名称和Id
     *
     * @param type 类型
     * @date 2019-06-27
     */

    @ResponseBody
    @RequestMapping("/selectFlByType")
    public Object selectFlByType(HttpServletRequest request, @RequestParam(value = "type") String type) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        switch (type) {
            case One:
                List<ProTypeInfoBean> proTypeInfoBeans = iProTypeInfoService.selectAll();
                proTypeInfoBeans.forEach(proTypeInfoBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("relateId", proTypeInfoBean.getId());
                    data2.put("name", proTypeInfoBean.getProTypecategory());
                    data2.put("type", "2");
                    jsonArray.add(data2);
                });

                break;
            case Three:
                List<HyflBean> hyflBeanList = iHyflService.selectAll();
                hyflBeanList.forEach(hyflBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("relateId", hyflBean.getHyflDm());
                    data2.put("name", hyflBean.getHyflMc());
                    data2.put("type", "4");
                    jsonArray.add(data2);
                });

                break;
            default:
                break;
        }
        data.put("jsonArray", jsonArray);
        return result.success(data, "查询成功");
    }

    /**
     * 根据通过行政区划的集合查询每个行政区划的企业数量或机构数量
     *
     * @param type 类型
     * @date 2019-7-27
     */
    @ResponseBody
    @RequestMapping("/selectQyOrJyjcjgCountOrderByXzquList")
    public Object selectQyOrJyjcjgCountOrderByXzquList(HttpServletRequest request, @RequestParam(value = "type") String type) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();

        switch (type) {
            case One:
                List<DxzqhBean> dxzqhBeanList = iDxzqhService.selectByXzquhId("420000");
                dxzqhBeanList.forEach(dxzqhBean -> {
                    Integer count = iQyEntInfoService.selectCountOrderByXzqhId(dxzqhBean.getId());
                    data.put(dxzqhBean.getId(), count);
                });

                break;
            case Three:
                List<DxzqhJyjcBean> dxzqhJyjcBeanList = iDxzqhJyjcService.selectByXzquhId("420000");
                dxzqhJyjcBeanList.forEach(dxzqhJyjcBean -> {
                    Integer count = iJgLaboraInfoService.selectCountOrderByXzqhId(dxzqhJyjcBean.getXzqhDm());
                    data.put(dxzqhJyjcBean.getXzqhDm(), count);
                });
                break;
            default:
                break;
        }
        return result.success(data, "查询成功");
    }

    /**
     * 根据类型通过行政区划的集合查询企业或者机构数量
     *
     * @param type 类型
     *             2019-06-27
     */
    @ResponseBody
    @RequestMapping("/selectQyOrJgOrderByLx")
    public Object selectQyOrJgOrderByLx(HttpServletRequest request, @RequestParam(value = "type") String type) {
        List<String> xzqhList = JSON.parseArray(request.getParameter("xzqhList"), String.class);
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        switch (type) {
            case One:
                List<ProTypeInfoBean> proTypeInfoBeans = iProTypeInfoService.selectAll();
                if (xzqhList != null) {
                    proTypeInfoBeans.forEach(proTypeInfoBean -> {
                        String proTypeInfoBeanId = proTypeInfoBean.getId();
                        Integer count = iQyEntInfoService.selectByXzqhIdListAndProTypeInfoBeanId(xzqhList, proTypeInfoBeanId);
                        data.put(proTypeInfoBean.getId(), count);
                    });
                } else {
                    proTypeInfoBeans.forEach(proTypeInfoBean -> {
                        String proTypeInfoBeanId = proTypeInfoBean.getId();
                        Integer count = iQyEntInfoService.selectByXzqhIdListAndProTypeInfoBeanId(null, proTypeInfoBeanId);
                        data.put(proTypeInfoBean.getId(), count);
                    });
                }


                break;
            case Three:
                List<HyflBean> hyflBeans = iHyflService.selectAll();
                if (xzqhList != null) {
                    hyflBeans.forEach(hyflBean -> {
                        String hyflDm = hyflBean.getHyflMc();
                        Integer count = iJgLaboraInfoService.selectByXzqhIdListAndHyflDm(xzqhList, hyflDm);
                        data.put(hyflBean.getHyflDm(), count);
                    });
                } else {
                    hyflBeans.forEach(hyflBean -> {
                        String hyflDm = hyflBean.getHyflMc();
                        int count = iJgLaboraInfoService.selectByXzqhIdListAndHyflDm(null, hyflDm);
                        data.put(hyflBean.getHyflDm(), count);
                    });
                }

                break;
            default:
                break;
        }
        return result.success(data, "查询成功");
    }

    /**
     * 通过任务ID和查询过滤条件集合保存
     * taskId 任务ID
     * filter 过滤条件集合
     * 2019-06-27
     */
    @ResponseBody
    @RequestMapping(value = "/saveFilter", method = RequestMethod.POST)
    public Object saveFilter(HttpServletRequest request
            , @RequestParam(value = "type") String type) {
        String taskId = request.getParameter("taskId");
        String filter = request.getParameter("filter");
        List<FilterConditionBean> filterConditionBeans = JSONObject.parseArray(filter, FilterConditionBean.class);
        ResultBean<Object> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        switch (type) {
            case One:
                if (StringUtil.isEmpty(taskId)) {
                    String taskInfoId = iTaskInfoService.insert(request);
                    iFilterConditionService.insert(filterConditionBeans, taskInfoId);
                    data.put("taskInfoId", taskInfoId);
                } else {
                    TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
                    if (taskInfoBean != null) {
                        iFilterConditionService.insert(filterConditionBeans, taskInfoBean.getTaskId());
                        data.put("taskInfoId", taskInfoBean.getTaskId());
                    }
                }

                for(FilterConditionBean bean:filterConditionBeans){
                    //包含食包类型的任务
                    if(bean.getRelateId().equals("10674C3CB84C4DA79CBCB2B3FBFF8B8F")){
                        TaskInfoBean taskInfo = iTaskInfoService.selectByPrimaryKey(data.get("taskInfoId").toString());
                        //查询已完成的最新的任务的食包类型
                        TaskInfoBean sbtaskInfo = iTaskInfoService.selectFoodPackTask();
                        if(sbtaskInfo!=null && sbtaskInfo.getFoodPack().equals("081")){
                            taskInfo.setFoodPack("082");
                        }else{
                            taskInfo.setFoodPack("081");
                        }
                        iTaskInfoService.updateByPrimaryKeySelective(taskInfo);
                    }
                }

                break;
            case Three:
                if (StringUtil.isEmpty(taskId)) {
                    String taskInfoId = iTaskInfoService.insertJyjc(request);
                    iFilterConditionService.insert(filterConditionBeans, taskInfoId);
                    data.put("taskInfoId", taskInfoId);
                } else {
                    TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
                    if (taskInfoBean != null) {
                        iFilterConditionService.insert(filterConditionBeans, taskInfoBean.getTaskId());
                        data.put("taskInfoId", taskInfoBean.getTaskId());
                    }
                }


                break;
            default:
                break;
        }

        return result.success(data, "添加成功");
    }

    /**
     * 通过任务ID查询企业或机构
     *
     * @param type   类型
     * @param taskId 任务id
     * @date 2019-06-27
     */
    @ResponseBody
    @RequestMapping("/selectQyOrJgOrderByTaskId")
    public Object selectQyOrJgOrderByTaskId(HttpServletRequest request, @RequestParam(value = "type") String type, @RequestParam(value = "taskId") String taskId) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        List<FilterConditionBean> filterConditionBeanList = iFilterConditionService.selectByTaskId(taskId);
        List<String> xzqhIdList = new ArrayList<>();

        switch (type) {
            case One:
                List<String> protypeIdList = new ArrayList<>();
                filterConditionBeanList.forEach(filterConditionBean -> {
                    if (filterConditionBean.getType() == ((short) 1)) {
                        xzqhIdList.add(filterConditionBean.getRelateId());
                    }
                    if (filterConditionBean.getType() == ((short) 2)) {
                        protypeIdList.add(filterConditionBean.getRelateId());
                    }
                });
                List<QyEntInfoBean> qyEntInfoBeans = iQyEntInfoService.selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(xzqhIdList, protypeIdList);

                qyEntInfoBeans.forEach(qyEntInfoBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("id", qyEntInfoBean.getId());
                    data2.put("dwmc", qyEntInfoBean.getDecDwmc());
                    data2.put("dz", qyEntInfoBean.getDecJycs());
                    data2.put("xydm", qyEntInfoBean.getDecTyshxydm());
                    jsonArray.add(data2);
                });
                data.put("jsonArray", jsonArray);
                data.put("listSize", qyEntInfoBeans.size());
                break;
            case Three:
                List<String> hyflIdList = new ArrayList<>();
                filterConditionBeanList.forEach(filterConditionBean -> {
                    if (filterConditionBean.getType() == ((short) 1)) {
                        xzqhIdList.add(filterConditionBean.getRelateId());
                    }
                    if (filterConditionBean.getType() == ((short) 4)) {
                        String i = filterConditionBean.getRelateId();
                        HyflBean hyflBean = iHyflService.selectById(i);
                        hyflIdList.add(hyflBean.getHyflMc());
                    }
                });
                List<JgLaboraInfoBean> jgLaboraInfoBeanList = iJgLaboraInfoService.selectIJgLaboraInfoOrderByxzqhIdListAndjgLaboraInfoIdList(xzqhIdList, hyflIdList);

                jgLaboraInfoBeanList.forEach(jgLaboraInfoBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("id", jgLaboraInfoBean.getLiid());
                    data2.put("dwmc", jgLaboraInfoBean.getLaboraname());
                    data2.put("xydm", jgLaboraInfoBean.getDecTyshxydm());
                    data2.put("dz", jgLaboraInfoBean.getLaboraaddress());
                    jsonArray.add(data2);
                });
                data.put("jsonArray", jsonArray);
                data.put("listSize", jgLaboraInfoBeanList.size());
                break;
            default:
                break;
        }
        return result.success(data, "查询成功");
    }

    /**
     * 通过任务ID查询专家名称
     *
     * @param taskId 任务ID
     * @param type   类型
     *               2019-06-27
     */
    @ResponseBody
    @RequestMapping("/selectZjByTaskId")
    public Object selectZjByTaskId(HttpServletRequest request, @RequestParam(value = "type") String type, @RequestParam(value = "taskId") String taskId) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        List<FilterConditionBean> filterConditionBeanList = iFilterConditionService.selectByTaskId(taskId);
        switch (type) {
            case One:
                List<String> protypeIdList = new ArrayList<>();

                filterConditionBeanList.forEach(filterConditionBean -> {
                    if (filterConditionBean.getType().equals((short) 2)) {
                        ProTypeInfoBean proTypeInfoBean = iProTypeInfoService.selectByPrimaryKey(filterConditionBean.getRelateId());
                        protypeIdList.add(proTypeInfoBean.getProTypecategory());
                    }
                });
                List<OrgZjUserBean> orgZjUserBeans = iOrgZjUserService.selectOrgZjUserBeanOrderByAndProTypeInfoIdList(protypeIdList);

                orgZjUserBeans.forEach(orgZjUserBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("id", orgZjUserBean.getId());
                    data2.put("zjName", orgZjUserBean.getZjName());
                    data2.put("zjUnitname", orgZjUserBean.getZjUnitname());
                    data2.put("zjPszyxl", orgZjUserBean.getZjPszyxl());
                    jsonArray.add(data2);
                });
                data.put("jsonArray", jsonArray);
                data.put("listSize", orgZjUserBeans.size());

                break;
            case Three:
                List<String> hyflIdList = new ArrayList<>();

                filterConditionBeanList.forEach(filterConditionBean -> {
                    if (filterConditionBean.getType().equals((short) 4)) {
                        HyflBean hyflBean = iHyflService.selectById(filterConditionBean.getRelateId());
                        hyflIdList.add(hyflBean.getHyflMc());
                    }
                });
                List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList = iOrgZjUserJyjcService.selectOrgZjUserJyjcOrderByJgLaboraInfoIdList(hyflIdList);
                orgZjUserJyjcBeanList.forEach(orgZjUserJyjcBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("id", orgZjUserJyjcBean.getId());
                    data2.put("zjName", orgZjUserJyjcBean.getZjName());
                    data2.put("zjUnitname", orgZjUserJyjcBean.getZjUnitname());
                    data2.put("zjPszyxl", orgZjUserJyjcBean.getZjZy());
                    jsonArray.add(data2);
                });
                data.put("jsonArray", jsonArray);
                data.put("listSize", orgZjUserJyjcBeanList.size());

                break;
            default:
                break;
        }
        return result.success(data, "查询成功");
    }

    /**
     * 通过任务ID插入随机结果数据
     *
     * @param taskId 任务Id
     * @param count1 企业或机构随机数量
     * @param count2 专家随机数量
     *               2019-06-27
     */
    @ResponseBody
    @RequestMapping("/insertToRandomResultsBean")
    public Object insertToRandomResultsBean(HttpServletRequest request, @RequestParam(value = "type") String type, @RequestParam(value = "count1") int count1, @RequestParam(value = "count3") int count3, @RequestParam(value = "count2") int count2, @RequestParam(value = "taskId") String taskId) {
        TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
        taskInfoBean.setUsageState((short) 2);
        iTaskInfoService.updateByPrimaryKeySelective(taskInfoBean);

        ResultBean<JSONObject> result = new ResultBean<>();
        if (count1 == 0) {
            count1 = 1;
        } else {
            count1 = count1 + 1;
        }
        if (count3 == 0) {
            count3 = 1;
        } else {
            count3 = count3 + 1;
        }
        if (count2 == 0) {
            count2 = 1;
        } else {
            count2 = count2 + 1;
        }
        List<String> xzqhIdList = new ArrayList<>();
        List<FilterConditionBean> filterConditionBeanList = iFilterConditionService.selectByTaskId(taskId);
        switch (type) {
            case One:
                List<String> protypeIdList = new ArrayList<>();
                List<String> protypeIdList1 = new ArrayList<>();
                List<String> ranTypeList = new ArrayList<>();
                filterConditionBeanList.forEach(filterConditionBean -> {
                    if (filterConditionBean.getType() == (short) 1) {
                        xzqhIdList.add(filterConditionBean.getRelateId());
                    }
                    if (filterConditionBean.getType() == (short) 2) {
                        ProTypeInfoBean proTypeInfoBean = iProTypeInfoService.selectByPrimaryKey(filterConditionBean.getRelateId());
                        protypeIdList.add(proTypeInfoBean.getProTypecategory());
                        protypeIdList1.add(filterConditionBean.getRelateId());
                        ranTypeList.add("00");
                        if(proTypeInfoBean.getProTypecategory().equals("建筑用钢筋")){
                            ranTypeList.add("01");
                        }else if(proTypeInfoBean.getProTypecategory().equals("危险化学品包装物及容器")){
                            ranTypeList.add("02");
                        }else if(proTypeInfoBean.getProTypecategory().equals("水泥")){
                            ranTypeList.add("03");
                        }else if(proTypeInfoBean.getProTypecategory().equals("电线电缆")){
                            ranTypeList.add("04");
                        }else if(proTypeInfoBean.getProTypecategory().equals("广播电视传输设备")){
                            ranTypeList.add("05");
                        }else if(proTypeInfoBean.getProTypecategory().equals("危险化学品 ")){
                            ranTypeList.add("06");
                        }else if(proTypeInfoBean.getProTypecategory().equals("化肥")){
                            ranTypeList.add("07");
                        }else if(proTypeInfoBean.getProTypecategory().equals("直接接触食品的材料等相关产品")){
                            if(taskInfoBean.getFoodPack().equals("081")){
                                ranTypeList.add("081");
                            }else if(taskInfoBean.getFoodPack().equals("082")){
                                ranTypeList.add("082");
                            }

                        }
                    }
                });
                //去重
                List<String> protypeIdList10 = protypeIdList1.stream().distinct().collect(Collectors.toList());
                List<String> ranTypeList0 = ranTypeList.stream().distinct().collect(Collectors.toList());
                List<String> protypeIdList0 = protypeIdList.stream().distinct().collect(Collectors.toList());
                List<QyEntInfoBean> qyEntInfoBeanSjList = iQyEntInfoService.selectQySjByQyEntInfoBeanList(xzqhIdList, protypeIdList10,ranTypeList0, count1,count3);
                iRandomResultsService.insertQyEntInfoBean(qyEntInfoBeanSjList, taskId);
                List<OrgZjUserBean> orgZjSjUserBeanList = iOrgZjUserService.selectZjSjByorgZjUserBeanList(protypeIdList0,ranTypeList0, count2);
                iRandomResultsService.insertOrgZjUserBean(orgZjSjUserBeanList, taskId);
                break;
            case Three:
                List<String> hyflIdList = new ArrayList<>();
                filterConditionBeanList.forEach(filterConditionBean -> {
                    if (filterConditionBean.getType() == (short) 1) {
                        xzqhIdList.add(filterConditionBean.getRelateId());
                    }
                    if (filterConditionBean.getType() == (short) 4) {
                        HyflBean hyflBean = iHyflService.selectById(filterConditionBean.getRelateId());
                        hyflIdList.add(hyflBean.getHyflMc());
                    }
                });
                List<JgLaboraInfoBean> jgLaboraInfoBeanList = iJgLaboraInfoService.selectJyjcjgSjOrderByxzqhIdListAndjgLaboraInfoIdListAndConut(xzqhIdList, hyflIdList, count1);
                iRandomResultsService.insertjgLaboraInfoBeanList(jgLaboraInfoBeanList, taskId);
                List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList = iOrgZjUserJyjcService.selectZjSjByorgZjUserJyjcBeanListAndCount(hyflIdList, count2);
                iRandomResultsService.insertorgZjUserJyjcBeanList(orgZjUserJyjcBeanList, taskId);
                break;
            default:
                break;
        }
        return result.success(null, "查询成功");
    }

    /**
     * 通过任务ID查询并返回企业和专家信息
     *
     * @param taskId 任务Id
     * @param type   类型
     * @date 2019-06-27
     */
    @ResponseBody
    @RequestMapping("/selectQyORJgAndZj")
    public Object selectQyORJgAndZj(HttpServletRequest request, @RequestParam(value = "type") String type, @RequestParam(value = "taskId") String taskId) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        List<String> zjIdList = new ArrayList<>();
        List<RandomResultsBean> randomResultsBeanList = iRandomResultsService.selectByTaskId(taskId);
        JSONArray jsonArray = new JSONArray();
        JSONArray jsonArray1 = new JSONArray();
        switch (type) {
            case One:

                List<String> qyIdList = new ArrayList<>();

                randomResultsBeanList.forEach(randomResultsBean -> {
                    if (randomResultsBean.getType() == (short) 1) {
                        qyIdList.add(randomResultsBean.getRelateId());
                    }
                    if (randomResultsBean.getType() == (short) 2) {
                        zjIdList.add(randomResultsBean.getRelateId());
                    }
                });
                if(qyIdList.size()>0){
                List<QyEntInfoBean> qyEntInfoBeanList = iQyEntInfoService.selectQyEntInfoByqyIdListOrder(qyIdList);
                qyEntInfoBeanList.forEach(qyEntInfoBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("id", qyEntInfoBean.getId());
                    data2.put("dwmc", qyEntInfoBean.getDecDwmc());
                    data2.put("doubleState", qyEntInfoBean.getDoubleRandomState());
                    jsonArray.add(data2);
                });
                data.put("jsonArray", jsonArray);}
                if(zjIdList.size()>0){
                List<OrgZjUserBean> orgZjUserBeanList = iOrgZjUserService.selectOrgZjUserBeanByzjIdList(zjIdList);
                orgZjUserBeanList.forEach(orgZjUserBean -> {
                    JSONObject data3 = new JSONObject();
                    data3.put("id", orgZjUserBean.getId());
                    data3.put("zjName", orgZjUserBean.getZjName());
                    data3.put("doubleState", orgZjUserBean.getIsAlternative());
                    jsonArray1.add(data3);
                });
                data.put("jsonArray1", jsonArray1);}
                break;
            case Three:
                List<String> jgIdList = new ArrayList<>();
                randomResultsBeanList.forEach(randomResultsBean -> {
                    if (randomResultsBean.getType() == (short) 3) {
                        jgIdList.add(randomResultsBean.getRelateId());
                    }
                    if (randomResultsBean.getType() == (short) 4) {
                        zjIdList.add(randomResultsBean.getRelateId());
                    }
                });
                if(jgIdList.size()>0){
                List<JgLaboraInfoBean> jgLaboraInfoBeanList = iJgLaboraInfoService.selectJgLaboraInfoBeanByjgIdList(jgIdList);
                jgLaboraInfoBeanList.forEach(jgLaboraInfoBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("id", jgLaboraInfoBean.getLiid());
                    data2.put("dwmc", jgLaboraInfoBean.getLaboraname());
                    jsonArray.add(data2);
                });
                data.put("jsonArray", jsonArray);}
                if(zjIdList.size()>0){
                List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList = iOrgZjUserJyjcService.selectOrgZjUserJyjcBeanByzjIdList(zjIdList);
                orgZjUserJyjcBeanList.forEach(orgZjUserJyjcBean -> {
                    JSONObject data3 = new JSONObject();
                    data3.put("id", orgZjUserJyjcBean.getId());
                    data3.put("zjName", orgZjUserJyjcBean.getZjName());
                    jsonArray1.add(data3);
                });
                data.put("jsonArray1", jsonArray1);}
                break;
            default:
                break;
        }
        return result.success(data, "查询成功");
    }

}


