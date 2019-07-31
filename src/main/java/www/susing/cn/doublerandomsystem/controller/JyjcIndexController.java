package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;


import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.DxzqhJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.HyflBean;
import www.susing.cn.doublerandomsystem.service.*;
import www.susing.cn.doublerandomsystem.util.ResultBean;


import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;


/**
 * 输出结果
 *
 * @author zbwc
 */
@CrossOrigin
@Controller
@RequestMapping("JyjcIndexController")
public class JyjcIndexController {
    @Resource
    private IDxzqhJyjcService iDxzqhJyjcService;
    @Resource
    private IHyflService iHyflService;
    @Resource
    private IJgLaboraInfoService iJgLaboraInfoService;
    @Resource
    private ITaskInfoService iTaskInfoService;
    @Resource
    private IFilterConditionService iFilterConditionService;
    /**
     * 跳转首页查询行政区划名称和Id
     * @param
     * @mbg.generated 2019-06-27
     */
    @SuppressWarnings("all")
    @ResponseBody
    @RequestMapping(value = "/getXzqhIdAndMc")
    public Object getXzqhIdAndMc(){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data1 = new JSONObject();
        JSONArray jsonArray=new JSONArray();
        List<DxzqhJyjcBean> dxzqhJyjcBeanList = iDxzqhJyjcService.selectByXzquhId("420000");
        dxzqhJyjcBeanList.forEach(dxzqhJyjcBean -> {
            JSONObject data2 = new JSONObject();
            data2.put("relateId",dxzqhJyjcBean.getXzqhDm());
            data2.put("name",dxzqhJyjcBean.getXzqhMc());
            data2.put("type","1");
            jsonArray.add(data2);
        });
        data1.put("jsonArray",jsonArray);
        return result.success(data1,"转换成功"); }

    /**
     * 跳转首页查询行业分类名称和Id
     * @param
     * @mbg.generated 2019-06-27
     */
    @ResponseBody
    @RequestMapping(value = "/getHyflIdAndMc")
    public Object getHyflIdAndMc(){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data1 = new JSONObject();
        List<HyflBean> hyflBeanList=iHyflService.selectAll();
        JSONArray jsonArray=new JSONArray();
        hyflBeanList.forEach(hyflBean -> {
            JSONObject data2 = new JSONObject();
            data2.put("relateId",hyflBean.getHyflDm());
            data2.put("name",hyflBean.getHyflMc());
            data2.put("type","4");
            jsonArray.add(data2);
        });
        data1.put("jsonArray",jsonArray);
        return result.success(data1,"转换成功"); }

    /**
     * 查询市级和市级下所有的检验检测机构
     * @param
     * @mbg.generated 2019-06-27
     */
    @ResponseBody
    @RequestMapping(value = "/getJyjcjgCount")
    private Object getJyjcjgCount(){
        List<DxzqhJyjcBean> dxzqhJyjcBeanList = iDxzqhJyjcService.selectByXzquhId("420000");
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data1 = new JSONObject();
        dxzqhJyjcBeanList.forEach(dxzqhJyjcBean -> {
            Integer count = iJgLaboraInfoService.selectCountOrderByXzqhId(dxzqhJyjcBean.getXzqhDm());
            data1.put(dxzqhJyjcBean.getXzqhDm(),count);
        });
        return result.success(data1,"转换成功"); }


    /**
     * 查询行业分类检验检测数量
     * @param
     * @mbg.generated 2019-7-29
     */
    @ResponseBody
    @RequestMapping(value = "/getHyflCount",method = RequestMethod.POST)
    private Object getHyflCount(HttpServletRequest request){
        List<String> xzqhList = JSON.parseArray(request.getParameter("xzqhList"),String.class);
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        List<HyflBean> hyflBeans = iHyflService.selectAll();
        if(xzqhList!=null){
            hyflBeans.forEach(hyflBean -> {
                String hyflDm = hyflBean.getHyflMc();
                Integer count=iJgLaboraInfoService.selectByXzqhIdListAndHyflDm(xzqhList,hyflDm);
                data.put(hyflBean.getHyflDm(), count);
            });
        }else {
            hyflBeans.forEach(hyflBean -> {
                String hyflDm = hyflBean.getHyflMc();
                int count=iJgLaboraInfoService.selectByXzqhIdListAndHyflDm(null,hyflDm);
                data.put(hyflBean.getHyflDm(), count);
            });
        }
        return result.success(data,"转换成功");

    }

    /**
     * 通过任务ID和查询过滤条件集合保存
     * @param
     * @mbg.generated 2019-06-27
     */
    @ResponseBody
    @RequestMapping(value = "/HyflIdList",method = RequestMethod.POST)
    public Object saveFilter(HttpServletRequest request
    ){
        String  taskId=request.getParameter("taskId");
        String filter = request.getParameter("filter");
        List<FilterConditionBean> filterConditionBeans = JSONObject.parseArray(filter, FilterConditionBean.class);
        ResultBean<Object> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        if(taskId==null||taskId.equals("")){

            String taskInfoId = iTaskInfoService.insertJyjc();
            iFilterConditionService.insert(filterConditionBeans,taskInfoId);
            data.put("taskInfoId",taskInfoId);
        }else{
            TaskInfoBean taskInfoBean = iTaskInfoService.selectByPrimaryKey(taskId);
            iFilterConditionService.insert(filterConditionBeans,taskInfoBean.getTaskId());
            data.put("taskInfoId",taskInfoBean.getTaskId());
        }
        return result.success(data,"转换成功"); }
}
