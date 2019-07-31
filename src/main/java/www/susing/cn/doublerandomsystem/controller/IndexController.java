package www.susing.cn.doublerandomsystem.controller;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.DxzqhBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.ProTypeInfoBean;
import www.susing.cn.doublerandomsystem.service.*;
import www.susing.cn.doublerandomsystem.util.ResultBean;
import www.susing.cn.doublerandomsystem.util.StringUtil;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.*;

/**
 * 输出结果
 *
 * @author zbw
 */
@Controller
@CrossOrigin
@RequestMapping("/indexController")
public class IndexController {

    @Resource
    private IQyEntInfoService iQyEntInfoService;
    @Resource
    private IProTypeInfoService iProTypeInfoService;
    @Resource
    private IDxzqhService iDxzqhService;
    @Resource
    private ITaskInfoService iTaskInfoService;
    @Resource
    private IFilterConditionService iFilterConditionService;


    /**
     * 跳转首页查询行政区划名称和Id
     * @mbg.generated 2019-06-27
     */
    @SuppressWarnings("all")
    @ResponseBody
    @RequestMapping(value = "/getXzqhIdAndMc")
    public Object getXzqhIdAndMc(){
            ResultBean<JSONObject> result = new ResultBean<>();
            JSONObject data1 = new JSONObject();
            JSONArray jsonArray=new JSONArray();
            List<DxzqhBean> dxzqhBeanList = iDxzqhService.selectByXzquhId("420000");
            dxzqhBeanList.forEach(dxzqhBean -> {
                JSONObject data2 = new JSONObject();
                data2.put("relateId",dxzqhBean.getId());
                data2.put("name",dxzqhBean.getXzqhMc());
                data2.put("type","1");
                jsonArray.add(data2);
            });
            data1.put("jsonArray",jsonArray);
            return result.success(data1,"转换成功"); }

    /**
     * 跳转首页查询分类名称和Id
     *  2019-06-27
     */
    @ResponseBody
    @RequestMapping(value = "/getProtypeInfoIdAndMc")
    public Object getProtypeInfoIdAndMc(){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        JSONArray jsonArray=new JSONArray();
        List<ProTypeInfoBean> proTypeInfoBeans = iProTypeInfoService.selectAll();

        proTypeInfoBeans.forEach(proTypeInfoBean -> {
            JSONObject data2 = new JSONObject();
            data2.put("relateId",proTypeInfoBean.getId());
            data2.put("name",proTypeInfoBean.getProTypecategory());
            data2.put("type","2");
            jsonArray.add(data2);
            });
        data.put("jsonArray",jsonArray);
        return result.success(data,"转换成功");
    }

    /**
     * 通过行政区划的集合查询每个行政区划的获证企业数量
     *  2019-7-27
     */
    @ResponseBody
    @RequestMapping(value = "/getXzqhBeanAndCount")
    public Object getXzqhBeanAndCount(){

        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data1 = new JSONObject();
        List<DxzqhBean> dxzqhBeanList = iDxzqhService.selectByXzquhId("420000");
        dxzqhBeanList.forEach(dxzqhBean -> {
            Integer count = iQyEntInfoService.selectCountOrderByXzqhId(dxzqhBean.getId());
            data1.put(dxzqhBean.getId(),count);
            });
        return result.success(data1,"转换成功"); }


    /**
     * 通过行政区划的集合查询每个行政区划的获证企业数量
     *  xzqhList 行政企划集合
     *  2019-06-27
     */
    @RequestMapping(value = "/getProTypeInfoCount",method = RequestMethod.POST)
    @ResponseBody
    public Object getProTypeBeanAndCount(HttpServletRequest request){
        List<String> xzqhList = JSON.parseArray(request.getParameter("xzqhList"),String.class);
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
            List<ProTypeInfoBean> proTypeInfoBeans = iProTypeInfoService.selectAll();
        if(xzqhList!=null){
            proTypeInfoBeans.forEach(proTypeInfoBean -> {
                        String proTypeInfoBeanId = proTypeInfoBean.getId();
                        Integer count = iQyEntInfoService.selectByXzqhIdListAndProTypeInfoBeanId(xzqhList, proTypeInfoBeanId);
                        data.put(proTypeInfoBean.getId(), count);
            }); }else {
            proTypeInfoBeans.forEach(proTypeInfoBean -> {
                        String proTypeInfoBeanId = proTypeInfoBean.getId();
                        Integer count = iQyEntInfoService.selectByXzqhIdListAndProTypeInfoBeanId(null, proTypeInfoBeanId);
                        data.put(proTypeInfoBean.getId(), count);
                    }); }
                    return result.success(data,"转换成功"); }


    /**
     * 通过任务ID和查询过滤条件集合保存
     * taskId 任务ID
     * filter 过滤条件集合
     *2019-06-27
     */
    @ResponseBody
    @RequestMapping(value = "/saveFilter",method = RequestMethod.POST)
    public Object saveFilter(HttpServletRequest request
    ){

        String  taskId=request.getParameter("taskId");
        String filter = request.getParameter("filter");
        List<FilterConditionBean> filterConditionBeans = JSONObject.parseArray(filter, FilterConditionBean.class);
        ResultBean<Object> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        if(StringUtil.isEmpty(taskId)){
            String taskInfoId = iTaskInfoService.insert();
            iFilterConditionService.insert(filterConditionBeans,taskInfoId);
            data.put("taskInfoId",taskInfoId);
        }else{
            TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
            if(taskInfoBean!=null){
                iFilterConditionService.insert(filterConditionBeans,taskInfoBean.getTaskId());
                data.put("taskInfoId",taskInfoBean.getTaskId());
            }
        }
        return result.success(data,"转换成功");
        }}


