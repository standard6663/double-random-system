package www.susing.cn.doublerandomsystem.controller;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.HyflBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.service.*;
import www.susing.cn.doublerandomsystem.util.ResultBean;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;


/**
 * 输出结果
 *
 * @author zbw
 */
@CrossOrigin
@Controller
@RequestMapping("/SelectJyjcjgAndZjController")
public class SelectJyjcjgAndZjController {

    @Resource
    private IFilterConditionService iFilterConditionService;
    @Resource
    private IJgLaboraInfoService iJgLaboraInfoService;
    @Resource
    private IRandomResultsService iRandomResultsService;
    @Resource
    private IOrgZjUserJyjcService iOrgZjUserJyjcService;
    @Resource
    private IHyflService iHyflService;
    /**
     * 通过任务ID插入随机结果数据
     * @param taskId 任务Id
     * @param count1 企业随机数量
     * @param  count2 专家随机数量
     * 2019-06-27
     */
    @RequestMapping("/insertSjjg")
    @ResponseBody
    private Object insertSjjg(String taskId,Integer count1,Integer count2){
        if(count1==null||count1.equals("")){
            count1=1; }else {
            count1=count1+1;
        }
        if(count2==null||count1.equals("")){
            count2=1; }else {
            count2=count2+1;
        }
        ResultBean<JSONObject> result = new ResultBean<>();
        List<FilterConditionBean> filterConditionBeanList = iFilterConditionService.selectByTaskId(taskId);
        List <String> xzqhIdList=new ArrayList<>();
        List <String> hyflIdList=new ArrayList<>();
        filterConditionBeanList.forEach(filterConditionBean -> {
            if(filterConditionBean.getType()==(short)1){
                xzqhIdList.add(filterConditionBean.getRelateId());
            }if (filterConditionBean.getType()==(short)4){
                HyflBean hyflBean=iHyflService.selectById(filterConditionBean.getRelateId());
                hyflIdList.add(hyflBean.getHyflMc()); } });
        List<JgLaboraInfoBean> jgLaboraInfoBeanList=iJgLaboraInfoService.selectJyjcjgSjOrderByxzqhIdListAndjgLaboraInfoIdListAndConut(xzqhIdList,hyflIdList,count1);
        iRandomResultsService.insertjgLaboraInfoBeanList(jgLaboraInfoBeanList,taskId);
      List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList=iOrgZjUserJyjcService.selectZjSjByorgZjUserJyjcBeanListAndCount(hyflIdList,count2);
        iRandomResultsService.insertorgZjUserJyjcBeanList(orgZjUserJyjcBeanList,taskId);
        return result.success(null,"转换成功");
    }


/**
 * 通过任务ID查询并返回检验检测机构和专家
 * @param taskId 任务ID
 * 2019-06-27
 *
 */
@RequestMapping("/selectQyAndZj")
@ResponseBody
private Object selectQyAndZj(String taskId){
    ResultBean<JSONObject> result = new ResultBean<>();
    JSONObject data = new JSONObject();
    List<RandomResultsBean> randomResultsBeanList = iRandomResultsService.selectByTaskId(taskId);
    List <String> jgIdList=new ArrayList<>();
    List <String> zjIdList=new ArrayList<>();
    randomResultsBeanList.forEach(randomResultsBean -> {
        if(randomResultsBean.getType()==(short)3){
            jgIdList.add(randomResultsBean.getRelateId());
        }if (randomResultsBean.getType()==(short)4){
            zjIdList.add(randomResultsBean.getRelateId()); }
    });
    List<JgLaboraInfoBean> jgLaboraInfoBeanList=iJgLaboraInfoService.selectJgLaboraInfoBeanByjgIdList(jgIdList);
    JSONArray jsonArray=new JSONArray();
    jgLaboraInfoBeanList.forEach(jgLaboraInfoBean -> {
        JSONObject data2 = new JSONObject();
        data2.put("id",jgLaboraInfoBean.getLiid());
        data2.put("dwmc",jgLaboraInfoBean.getLaboraname());
        jsonArray.add(data2);
    });
    data.put("jsonArray",jsonArray);
    JSONArray jsonArray1=new JSONArray();
    List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList = iOrgZjUserJyjcService.selectOrgZjUserJyjcBeanByzjIdList(zjIdList);
    orgZjUserJyjcBeanList.forEach(orgZjUserJyjcBean -> {
        JSONObject data3 = new JSONObject();
        data3.put("id",orgZjUserJyjcBean.getId());
        data3.put("zjName",orgZjUserJyjcBean.getZjName());
        jsonArray1.add(data3);
    });
    data.put("jsonArray1",jsonArray1);
    return result.success(data,"转换成功");
}
}