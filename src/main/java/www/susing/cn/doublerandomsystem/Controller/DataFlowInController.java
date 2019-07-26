package www.susing.cn.doublerandomsystem.controller;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserFzBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoFzBean;
import www.susing.cn.doublerandomsystem.service.IFilterConditionService;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserService;
import www.susing.cn.doublerandomsystem.service.IQyEntInfoService;
import www.susing.cn.doublerandomsystem.service.IRandomResultsService;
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
@RequestMapping("/dataFlowInController")
public class DataFlowInController {
    @Resource
    private IQyEntInfoService iQyEntInfoService;
    @Resource
    private IOrgZjUserService iOrgZjUserService;
    @Resource
    private IRandomResultsService iRandomResultsService;
    @Resource
    private IFilterConditionService iFilterConditionService;
        /**
         * 通过任务ID插入结果数据并返回企业和专家
         * @param
         * @mbg.generated 2019-06-27
         */
        @RequestMapping("/selectByQy")
        @ResponseBody
        private Object selectByQy(String taskId,Integer count1,Integer count2){
            if(count1==null){
                count1=1; }
            if(count2==null){
                count2=1; }
            ResultBean<JSONObject> result = new ResultBean<>();
            JSONObject data = new JSONObject();
            List<FilterConditionBean> filterConditionBeanList = iFilterConditionService.selectByTaskId(taskId);
            List <String> xzqhIdList=new ArrayList<>();
            List <String> protypeIdList=new ArrayList<>();
                filterConditionBeanList.forEach(filterConditionBean -> {
                    if(filterConditionBean.getType()==(short)1){
                        xzqhIdList.add(filterConditionBean.getRelateId());
                    }if (filterConditionBean.getType()==(short)2){
                        protypeIdList.add(filterConditionBean.getRelateId()); } });
            List<QyEntInfoBean> qyEntInfoBeanList = iQyEntInfoService.selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(xzqhIdList, protypeIdList);
            List<QyEntInfoBean> qyEntInfoBeanSjList=iQyEntInfoService.selectQySjByQyEntInfoBeanList(qyEntInfoBeanList,count1);
            iRandomResultsService.insertQyEntInfoBean(qyEntInfoBeanSjList,taskId);
            List<QyEntInfoFzBean> qyEntInfoFzBeans=new ArrayList<>();
            qyEntInfoBeanSjList.forEach(qyEntInfoBean -> {
                QyEntInfoFzBean qyEntInfoFzBean=new QyEntInfoFzBean();
                qyEntInfoFzBean.setId(qyEntInfoBean.getId());
                qyEntInfoFzBean.setDecDwmc(qyEntInfoBean.getDecDwmc());
                qyEntInfoFzBeans.add(qyEntInfoFzBean); });
            data.put("qyEntInfoFzBeans",qyEntInfoFzBeans);

            List<OrgZjUserBean> orgZjUserBeanList =iOrgZjUserService.selectOrgZjUserBeanOrderByAndProTypeInfoIdList(protypeIdList);
            List<OrgZjUserBean> orgZjSjUserBeanList=iOrgZjUserService.selectZjSjByorgZjUserBeanList(orgZjUserBeanList,count2);
            List <OrgZjUserFzBean> orgZjUserBeans =new ArrayList<>();
            orgZjSjUserBeanList.forEach(orgZjUserBean -> {
                OrgZjUserFzBean orgZjUserFzBean=new OrgZjUserFzBean();
                orgZjUserFzBean.setId(orgZjUserBean.getId());
                orgZjUserFzBean.setZjName(orgZjUserBean.getZjName());
                orgZjUserBeans.add(orgZjUserFzBean);
            });
            data.put("orgZjUserBeans",orgZjUserBeans);

            return result.success(data,"转换成功"); }


    /**
     * 通过任务ID插入结果数据并返回专家
     * @param
     * @mbg.generated 2019-06-27
     */
   /* @RequestMapping("/selectZj")
    @ResponseBody
    private Object selectZj(String taskId,Integer count){
        if(count==null){
            count=1; }
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        List <String> protypeIdList=new ArrayList<>();
        List<FilterConditionBean> filterConditionBeanList  =iFilterConditionService.selectByTaskId(taskId);
        filterConditionBeanList.forEach(filterConditionBean -> {
            if(filterConditionBean.getType().equals((short)2)){
                protypeIdList.add(filterConditionBean.getRelateId());
            } });
        List<OrgZjUserBean> orgZjUserBeanList =iOrgZjUserService.selectOrgZjUserBeanOrderByAndProTypeInfoIdList(protypeIdList);
        List<OrgZjUserBean> orgZjSjUserBeanList=iOrgZjUserService.selectZjSjByorgZjUserBeanList(orgZjUserBeanList,count);
        iRandomResultsService.insertOrgZjUserBean(orgZjSjUserBeanList,taskId);
        List <OrgZjUserFzBean> orgZjUserBeans =new ArrayList<>();
        orgZjSjUserBeanList.forEach(orgZjUserBean -> {
            OrgZjUserFzBean orgZjUserFzBean=new OrgZjUserFzBean();
            orgZjUserFzBean.setId(orgZjUserBean.getId());
            orgZjUserFzBean.setZjName(orgZjUserBean.getZjName());
            orgZjUserBeans.add(orgZjUserFzBean);
        });
        data.put("orgZjUserBeans",orgZjUserBeans);
        return result.success(data,"转换成功");
    }*/

}