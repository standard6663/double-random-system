package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.FilterConditionBeanMapper;
import www.susing.cn.doublerandomsystem.service.IFilterConditionService;
import www.susing.cn.doublerandomsystem.util.DateUtil;
import www.susing.cn.doublerandomsystem.util.StringUtil;
import javax.annotation.Resource;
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
public class FilterConditionServiceImpl implements IFilterConditionService {
    @Resource
    private FilterConditionBeanMapper filterConditionBeanMapper;

    /**
     * 通过任务ID查询企业名称
     *
     * @param taskId 任务Id
     * @return List<FilterConditionBean>
     * @date  2019-07-23
     */
    @Override
    public List<FilterConditionBean> selectByTaskId(String taskId) {
        return filterConditionBeanMapper.selectByTaskId(taskId);
    }

    /**
     * 插入过滤条件到数据库
     *
     * @param taskId 任务Id
     * @param filter 过滤条件集合
     * @date  2019-07-23
     */
    @Override
    public void insert(List<FilterConditionBean> filter, String taskId) {
        if (filter == null || filter.size() <= 0) {
            return;
        }
        if ( StringUtil.isEmpty(taskId)) {
            return;
        }

        filter.forEach(filterConditionBean -> {
            filterConditionBean.setTaskAreaId(UUID.randomUUID().toString());
            filterConditionBean.setCreateDate(new Date());
            filterConditionBean.setTaskId(taskId);
            filterConditionBean.setUsageState((short) 1);
            filterConditionBeanMapper.insertSelective(filterConditionBean);
        });

    }
}
