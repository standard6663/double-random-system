package www.susing.cn.doublerandomsystem.controller;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.ProTypeInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.service.IFilterConditionService;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserService;
import www.susing.cn.doublerandomsystem.service.IProTypeInfoService;
import www.susing.cn.doublerandomsystem.service.IQyEntInfoService;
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
@RequestMapping("/dataRandomController")
public class DataRandomController {
    @Resource
    private IFilterConditionService iFilterConditionService;
    @Resource
    private IQyEntInfoService iQyEntInfoService;
    @Resource
    private IOrgZjUserService iOrgZjUserService;
    @Resource
    private  IProTypeInfoService iProTypeInfoService;




    /**
     * 通过任务ID查询企业名称
     * @param taskId 任务ID
     * 2019-06-27
     */
    @RequestMapping(value ="/selectByQy" ,method = RequestMethod.POST)
    @ResponseBody
    public Object selectByQy(String taskId){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        List<FilterConditionBean> filterConditionBeanList  =iFilterConditionService.selectByTaskId(taskId);
        List <String> xzqhIdList=new ArrayList<>();
        List <String> protypeIdList=new ArrayList<>();
        filterConditionBeanList.forEach(filterConditionBean -> {
            if(filterConditionBean.getType()==((short)1)){
                xzqhIdList.add(filterConditionBean.getRelateId());
            }
            if(filterConditionBean.getType()==((short)2)){
                protypeIdList.add(filterConditionBean.getRelateId());
            } });
        List<QyEntInfoBean> qyEntInfoBeans = iQyEntInfoService.selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(xzqhIdList, protypeIdList);
        JSONArray jsonArray=new JSONArray();
        qyEntInfoBeans.forEach(qyEntInfoBean -> {
            JSONObject data2 = new JSONObject();
            data2.put("id",qyEntInfoBean.getId());
            data2.put("dwmc",qyEntInfoBean.getDecDwmc());
            data2.put("dz",qyEntInfoBean.getDecJycs());
            data2.put("xydm",qyEntInfoBean.getDecTyshxydm());
            jsonArray.add(data2);
        });
        data.put("jsonArray",jsonArray);
        data.put("listSize",qyEntInfoBeans.size());
        return result.success(data,"转换成功");
    }
        /**
         * 通过任务ID查询专家名称
         * @param taskId 任务ID
         * 2019-06-27
         */
        @RequestMapping("/selectByZjMc")
        @ResponseBody
        public Object selectByZjMc(String taskId){
            ResultBean<JSONObject> result = new ResultBean<>();
            JSONObject data = new JSONObject();
            List <String> protypeIdList=new ArrayList<>();
            List<FilterConditionBean> filterConditionBeanList  =iFilterConditionService.selectByTaskId(taskId);
            filterConditionBeanList.forEach(filterConditionBean -> {
                if(filterConditionBean.getType().equals((short)2)){
                    ProTypeInfoBean proTypeInfoBean = iProTypeInfoService.selectByPrimaryKey(filterConditionBean.getRelateId());
                    protypeIdList.add(proTypeInfoBean.getProTypecategory());

                } });
            List<OrgZjUserBean> orgZjUserBeans =iOrgZjUserService.selectOrgZjUserBeanOrderByAndProTypeInfoIdList(protypeIdList);
            JSONArray jsonArray=new JSONArray();
            orgZjUserBeans.forEach(orgZjUserBean -> {
                JSONObject data2 = new JSONObject();
                data2.put("id",orgZjUserBean.getId());
                data2.put("zjName",orgZjUserBean.getZjName());
                data2.put("zjUnitname",orgZjUserBean.getZjUnitname());
                data2.put("zjPszyxl",orgZjUserBean.getZjPszyxl());
                jsonArray.add(data2);
            });
            data.put("jsonArray", jsonArray);
            data.put("listSize",orgZjUserBeans.size());
            return result.success(data,"转换成功");
        }

}
