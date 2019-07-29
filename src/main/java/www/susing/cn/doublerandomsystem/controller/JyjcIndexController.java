package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import www.susing.cn.doublerandomsystem.model.bean.hbdrs.DxzqhJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.HyflBean;
import www.susing.cn.doublerandomsystem.service.IDxzqhJyjcService;
import www.susing.cn.doublerandomsystem.service.IHyflService;
import www.susing.cn.doublerandomsystem.util.ResultBean;


import javax.annotation.Resource;
import java.util.List;


/**
 * 输出结果
 *
 * @author zbw
 */
@CrossOrigin
@Controller
@RequestMapping("JyjcIndexController")
public class JyjcIndexController {
    @Resource
    private IDxzqhJyjcService iDxzqhJyjcService;
    @Resource
    private IHyflService iHyflService;

    /**
     * 跳转首页查询行政区划名称和Id
     * @param
     * @mbg.generated 2019-06-27
     */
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
            data2.put("type","4");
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
            data2.put("type","2");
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
        return result.success(data1,"转换成功");

    }




}
