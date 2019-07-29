package www.susing.cn.doublerandomsystem.controller;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserFzBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoFzBean;
import www.susing.cn.doublerandomsystem.service.IFilterConditionService;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserService;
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




    /**
     * 通过任务ID查询企业名称
     * @param
     * @mbg.generated 2019-06-27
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
        List<QyEntInfoFzBean> qyEntInfoFzBeans=new ArrayList<>();
        qyEntInfoBeans.forEach(qyEntInfoBean -> {
            QyEntInfoFzBean qyEntInfoFzBean=new QyEntInfoFzBean();
            qyEntInfoFzBean.setId(qyEntInfoBean.getId());
            qyEntInfoFzBean.setDecDwmc(qyEntInfoBean.getDecDwmc());
            qyEntInfoFzBean.setDecJycs(qyEntInfoBean.getDecJycs());
            qyEntInfoFzBean.setDecTyshxydm(qyEntInfoBean.getDecTyshxydm());
            qyEntInfoFzBeans.add(qyEntInfoFzBean);
        });
        data.put("qyEntInfoFzBeans",qyEntInfoFzBeans);
        data.put("qyEntInfoFzBeanSize",qyEntInfoFzBeans.size());

        return result.success(data,"转换成功");
    }
        /**
         * 通过任务ID查询专家名称
         * @param
         * @mbg.generated 2019-06-27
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
                    protypeIdList.add(filterConditionBean.getRelateId());
                } });
            List<OrgZjUserBean> orgZjUserBeans =iOrgZjUserService.selectOrgZjUserBeanOrderByAndProTypeInfoIdList(protypeIdList);
            List<OrgZjUserFzBean> orgZjUserFzBeans =new ArrayList<>();

            orgZjUserBeans.forEach(orgZjUserBean -> {
                OrgZjUserFzBean orgZjUserFzBean =new OrgZjUserFzBean();
                orgZjUserFzBean.setId(orgZjUserBean.getId());
                orgZjUserFzBean.setZjUnitname(orgZjUserBean.getZjUnitname());
                orgZjUserFzBean.setZjName(orgZjUserBean.getZjName());
                orgZjUserFzBean.setZjPszyxl(orgZjUserBean.getZjPszyxl());
                orgZjUserFzBeans.add(orgZjUserFzBean);
            });
            data.put("orgZjUserFzBeans", orgZjUserFzBeans);
            data.put("OrgZjUserBeanCount",orgZjUserBeans.size());
            return result.success(data,"转换成功");
        }

}
