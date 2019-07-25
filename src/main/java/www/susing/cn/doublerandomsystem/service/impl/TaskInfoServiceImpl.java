package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.TaskInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.ITaskInfoService;
import www.susing.cn.doublerandomsystem.util.DateUtil;
import javax.annotation.Resource;
import java.util.Date;
import java.util.UUID;
@Service
@Transactional(isolation = Isolation.DEFAULT, propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class TaskInfoServiceImpl implements ITaskInfoService {
    @Resource
    private TaskInfoBeanMapper taskInfoBeanMapper;

    @Override
    public String insert() {
        TaskInfoBean taskInfoBean=new TaskInfoBean();
        taskInfoBean.setTaskId(UUID.randomUUID().toString());
        taskInfoBean.setTaskName("证后监督检查"+ DateUtil.toStringInYearMonthDayHourMinSszPattern(new Date()));
        taskInfoBean.setTaskType((short)1);
        taskInfoBean.setCreateDate(DateUtil.getNowPreciseToSecond());
        taskInfoBean.setUsageState((short)1);
        taskInfoBeanMapper.insert(taskInfoBean);
        return taskInfoBean.getTaskId();
    }

    @Override
    public TaskInfoBean selectByPrimaryKey(String id) {
        return taskInfoBeanMapper.selectByPrimaryKey(id);
    }


}
