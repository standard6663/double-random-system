package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.service.IFilterConditionService;
import www.susing.cn.doublerandomsystem.service.ITaskInfoService;
import www.susing.cn.doublerandomsystem.util.DateUtil;
import www.susing.cn.doublerandomsystem.util.ResultBean;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/31
 */
@CrossOrigin
@Controller
@RequestMapping("/SearchController")
public class SearchController {
    @Resource
    private IFilterConditionService iFilterConditionService;
    @Resource
    private ITaskInfoService iTaskInfoService;

    /**
     * 通过任务时间或者任务名称或者任务类型查询任务
     *@param taskType 任务类型
     *@param  taskName 任务名称
     *@param  createDate 创建时间
     * @date 2019-7-31
     */
    @RequestMapping("selectTaskInfo")
    @ResponseBody
    private Object selectTaskInfo(@RequestParam(value = "taskType") String taskType,@RequestParam(value = "taskName") String taskName,@RequestParam(value = "createDate")  String  createDate){
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();

        Date date =DateUtil.toDateFromYearMonthDayPattern(createDate);

        List<TaskInfoBean> taskInfoBeanList=iTaskInfoService.selectTaskInfoListBytaskTypeOrtaskNameOrcreateDate(Short.parseShort(taskType),taskName,date);
        data.put("taskInfoBeanList",taskInfoBeanList);

        return result.success(data, "查询成功");

    }

}
