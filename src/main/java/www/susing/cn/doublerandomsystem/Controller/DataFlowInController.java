package www.susing.cn.doublerandomsystem.controller;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserService;
import www.susing.cn.doublerandomsystem.service.IQyEntInfoService;
import www.susing.cn.doublerandomsystem.util.ResultBean;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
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

    /**
     * 通过任务ID和查询过滤条件集合查询企业
     * @param
     * @mbg.generated 2019-06-27
     */
    @RequestMapping("/selectQy")
    @ResponseBody
    private Object selectQy(HttpServletRequest request){
        String filter = request.getParameter("filter");
        List<FilterConditionBean> filterConditionBeanList = JSONObject.parseArray(filter, FilterConditionBean.class);
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        List<String> xzqhIdList=new ArrayList<>();
        List<String> proTypeIdList=new ArrayList<>();
        filterConditionBeanList.forEach(filterConditionBean -> {
            if(filterConditionBean.getType()==(short)1){
                xzqhIdList.add(filterConditionBean.getRelateId());
            }
            if(filterConditionBean.getType()==(short)2){
                proTypeIdList.add(filterConditionBean.getRelateId());
            }
            List<QyEntInfoBean> qyEntInfoBeans = iQyEntInfoService.selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(xzqhIdList, proTypeIdList);
            data.put("qyEntInfoBeans",qyEntInfoBeans);
            data.put("QyEntInfoBeanCount",qyEntInfoBeans.size());
        });
        return result.success(data,"转换成功");
    }

    /**
     * 查询过滤条件集合查询专家
     * @param
     * @mbg.generated 2019-06-27
     */
    @RequestMapping("/selectZj")
    @ResponseBody
    private Object selectZj(HttpServletRequest request){
        String filter = request.getParameter("filter");
        List<FilterConditionBean> filterConditionBeanList = JSONObject.parseArray(filter, FilterConditionBean.class);
        ResultBean<JSONObject> result = new ResultBean<>();;
        JSONObject data = new JSONObject();
        List<String> proTypeIdList=new ArrayList<>();
        filterConditionBeanList.forEach(filterConditionBean -> {
            if(filterConditionBean.getType()==(short)2){
                proTypeIdList.add(filterConditionBean.getRelateId());
            } });
        List<OrgZjUserBean> orgZjUserBeans =iOrgZjUserService.selectOrgZjUserBeanOrderByAndProTypeInfoIdList(proTypeIdList);
        data.put("orgZjUserBeans", orgZjUserBeans);
        data.put("OrgZjUserBeanCount",orgZjUserBeans.size());
        return result.success(data,"转换成功");
    }
}