package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.HyflBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.service.IFilterConditionService;
import www.susing.cn.doublerandomsystem.service.IHyflService;
import www.susing.cn.doublerandomsystem.service.IJgLaboraInfoService;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserJyjcService;
import www.susing.cn.doublerandomsystem.util.ResultBean;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 输出结果
 *
 * @author zbw
 */
@Controller
@CrossOrigin
@RequestMapping("/JyjcjgSjController")
public class JyjcjgSjController {

     @Resource
     private IFilterConditionService iFilterConditionService;
     @Resource
     private IJgLaboraInfoService iJgLaboraInfoService;
     @Resource
     private IOrgZjUserJyjcService iOrgZjUserJyjcService;
     @Resource
     private IHyflService iHyflService;



    /**
     * 通过任务ID查询检验检测机构
     * @param
     * @mbg.generated 2019-06-27
     */
    @RequestMapping(value ="/selectJyjcjg" ,method = RequestMethod.POST)
    @ResponseBody
    public Object selectJyjcjg(String taskId) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        List<FilterConditionBean> filterConditionBeanList = iFilterConditionService.selectByTaskId(taskId);
        List<String> xzqhIdList = new ArrayList<>();
        List<String> hyflIdList = new ArrayList<>();
        filterConditionBeanList.forEach(filterConditionBean -> {
            if (filterConditionBean.getType() == ((short) 1)) {
                xzqhIdList.add(filterConditionBean.getRelateId());
            }
            if (filterConditionBean.getType() == ((short) 4)) {
                HyflBean hyflBean=iHyflService.selectById(filterConditionBean.getRelateId());
                hyflIdList.add(hyflBean.getHyflMc());
            }
        });
        List<JgLaboraInfoBean> jgLaboraInfoBeanList = iJgLaboraInfoService.selectIJgLaboraInfoOrderByxzqhIdListAndjgLaboraInfoIdList(xzqhIdList, hyflIdList);
        JSONArray jsonArray=new JSONArray();
        jgLaboraInfoBeanList.forEach(jgLaboraInfoBean -> {
            JSONObject data2 = new JSONObject();
            data2.put("id",jgLaboraInfoBean.getLiid());
            data2.put("dwmc",jgLaboraInfoBean.getLaboraname());
            data2.put("xydm",jgLaboraInfoBean.getDecTyshxydm());
            data2.put("dz",jgLaboraInfoBean.getLaboraaddress());
            jsonArray.add(data2);
            });
        data.put("jsonArray", jsonArray);
        data.put("listSize",jgLaboraInfoBeanList.size());
        return result.success(data, "转换成功");

    }

    /**
     * 通过任务ID查询专家名称
     * @param
     * @mbg.generated 2019-06-27
     */
    @RequestMapping("/selectZj")
    @ResponseBody
    public Object selectZj(String taskId){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        List <String> HyflIdList=new ArrayList<>();
        List<FilterConditionBean> filterConditionBeanList  =iFilterConditionService.selectByTaskId(taskId);
        filterConditionBeanList.forEach(filterConditionBean -> {
            if(filterConditionBean.getType().equals((short)4)){
                HyflBean hyflBean=iHyflService.selectById(filterConditionBean.getRelateId());
                HyflIdList.add(hyflBean.getHyflMc());
            } });
        List<OrgZjUserJyjcBean> orgZjUserBeans=iOrgZjUserJyjcService.selectOrgZjUserJyjcOrderByJgLaboraInfoIdList(HyflIdList);
        JSONArray jsonArray=new JSONArray();
        orgZjUserBeans.forEach(orgZjUserJyjcBean -> {
            JSONObject data2 = new JSONObject();
            data2.put("id",orgZjUserJyjcBean.getId());
            data2.put("zjName",orgZjUserJyjcBean.getZjName());
            data2.put("zjUnitname",orgZjUserJyjcBean.getZjUnitname());
            data2.put("zjPszyxl",orgZjUserJyjcBean.getZjZy());
            jsonArray.add(data2);
        });
        data.put("jsonArray", jsonArray);
        data.put("listSize",orgZjUserBeans.size());
        return result.success(data,"转换成功");
    }


}
