package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.TaskInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.ITaskInfoService;
import www.susing.cn.doublerandomsystem.util.DateUtil;
import www.susing.cn.doublerandomsystem.util.IpAddress;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;
/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Service
public class TaskInfoServiceImpl implements ITaskInfoService {
    @Resource
    private TaskInfoBeanMapper taskInfoBeanMapper;


    /**
     * 插入过滤条件到任务表
     * @date  2019-07-23
     * @return String 任务Id
     */
    @Override
    public String insert(HttpServletRequest request) {
        TaskInfoBean taskInfoBean=new TaskInfoBean();
        taskInfoBean.setTaskId(UUID.randomUUID().toString());
        Date date = new Date();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMddHHmmss");
        taskInfoBean.setTaskName("证后监督检查"+fmt.format(date));
        taskInfoBean.setTaskType((short)1);
        taskInfoBean.setCreateDate(new Date());
        taskInfoBean.setUsageState((short)1);
        taskInfoBean.setIpAddress(IpAddress.getIpAddr(request));
        taskInfoBeanMapper.insertSelective(taskInfoBean);
        return taskInfoBean.getTaskId();
    }

    /**
     *  通过任务Id查询实体
     *@param id 任务Id
     * @date 2019-07-23
     * @return TaskInfoBean 实体
     */
    @Override
    public TaskInfoBean selectByPrimaryKey(String id) {
        return taskInfoBeanMapper.selectByPrimaryKey(id);
    }

    @Override
    public TaskInfoBean selectFoodPackTask(){
        TaskInfoBean task = null;
        List<TaskInfoBean> list = taskInfoBeanMapper.selectFoodPackTask();
        if(list.size()>0){
            task = list.get(0);
        }
        return task;
    }

    @Override
    public String insertJyjc(HttpServletRequest request) {
        TaskInfoBean taskInfoBean=new TaskInfoBean();
        taskInfoBean.setTaskId(UUID.randomUUID().toString());
        Date date = new Date();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMddHHmmss");
        taskInfoBean.setTaskName("检验检测机构资质认定飞行检查"+ fmt.format(date));
        taskInfoBean.setTaskType((short)3);
        taskInfoBean.setCreateDate(new Date());
        taskInfoBean.setUsageState((short)1);
        taskInfoBean.setIpAddress(IpAddress.getIpAddr(request));
        taskInfoBeanMapper.insertSelective(taskInfoBean);
        return taskInfoBean.getTaskId();

    }

    /**
     * 通过任务时间或者任务名称或者任务类型查询任务
     * @date 2019-07-23
     * @param  taskType 任务类型
     * @param  createDate 创建时间
     * @param   taskName 任务名称
     * @param   usageState 任务状态
     * @return List<TaskInfoBean>
     */
    @Override
    public List<TaskInfoBean> selectTaskInfoListBytaskTypeOrtaskNameOrcreateDate(short taskType, String taskName, Date createDate, Short usageState) {
        return taskInfoBeanMapper.selectTaskInfoListBytaskTypeOrtaskNameOrcreateDate(taskType,taskName,createDate,usageState);
    }

    /**
     * 通过Ip查询任务
     * @param ipAddress ip地址
     * @date 2019-8-2
     * @return List<TaskInfoBean>
     */
    @Override
    public List<TaskInfoBean> selectByIpAddress(String ipAddress) {
        return taskInfoBeanMapper.selectByIpAddress(ipAddress);
    }
    /**
     * 通过Ip查询任务
     * @param taskInfoBean 任务实体
     * @date 2019-8-6
     * @return  int
     */
    @Override
    public int updateByPrimaryKeySelective(TaskInfoBean taskInfoBean) {
        return taskInfoBeanMapper.updateByPrimaryKeySelective(taskInfoBean);
    }

    /**
     * 插入企业任务
     * @date  2019-8-6
     */
    @Override
    public String insertEntInfoBean(HttpServletRequest request) {
        TaskInfoBean taskInfoBean=new TaskInfoBean();
        taskInfoBean.setUsageState((short)1);
        taskInfoBean.setTaskId(UUID.randomUUID().toString());
        taskInfoBean.setCreateDate(new Date());
        taskInfoBean.setTaskType((short)4);
        Date date = new Date();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMddHHmmss");
        taskInfoBean.setTaskName("企业"+fmt.format(date));
        taskInfoBean.setIpAddress(IpAddress.getIpAddr(request));
        taskInfoBean.setPublicType((short)1);
        taskInfoBeanMapper.insertSelective(taskInfoBean);
        return taskInfoBean.getTaskId();

    }

    /**
     * 插入专家任务
     * @date  2019-8-6
     * @return String
     */
    @Override
    public String insertExpertInfoBean(HttpServletRequest request) {
        TaskInfoBean taskInfoBean=new TaskInfoBean();
        taskInfoBean.setUsageState((short)1);
        taskInfoBean.setTaskId(UUID.randomUUID().toString());
        taskInfoBean.setCreateDate(new Date());
        taskInfoBean.setTaskType((short)4);
        Date date = new Date();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMddHHmmss");
        taskInfoBean.setTaskName("专家"+fmt.format(date));
        taskInfoBean.setIpAddress(IpAddress.getIpAddr(request));
        taskInfoBean.setPublicType((short)2);
        taskInfoBeanMapper.insertSelective(taskInfoBean);
        return taskInfoBean.getTaskId();
    }

    /**
     * 插入任务
     * @date  2019-8-6
     * @return String
     */
    @Override
    public String insertTaskInfoBean(HttpServletRequest request) {
        TaskInfoBean taskInfoBean=new TaskInfoBean();
        taskInfoBean.setUsageState((short)1);
        taskInfoBean.setTaskId(UUID.randomUUID().toString());
        taskInfoBean.setCreateDate(new Date());
        taskInfoBean.setTaskType((short)4);
        taskInfoBean.setIpAddress(IpAddress.getIpAddr(request));
        taskInfoBeanMapper.insertSelective(taskInfoBean);
        return taskInfoBean.getTaskId();
    }

    @Override
    public List<TaskInfoBean> getAllTask() {
        return taskInfoBeanMapper.getAllTask();
    }

}
