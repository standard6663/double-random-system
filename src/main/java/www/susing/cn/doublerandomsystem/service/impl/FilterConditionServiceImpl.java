package www.susing.cn.doublerandomsystem.service.impl;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBeanExample;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.FilterConditionBeanMapper;
import www.susing.cn.doublerandomsystem.service.IFilterConditionService;
import www.susing.cn.doublerandomsystem.util.DateUtil;

import javax.annotation.Resource;
import java.util.List;
@Service
@Transactional(isolation = Isolation.DEFAULT, propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class FilterConditionServiceImpl implements IFilterConditionService {
    @Resource
    private FilterConditionBeanMapper filterConditionBeanMapper;
    /**
     * 通过任务ID查询企业名称
     *@param taskId 任务Id
     * @mbg.generated 2019-07-23
     */
    @Override
    public List<FilterConditionBean> selectByTaskId(String taskId) {
        return filterConditionBeanMapper.selectByTaskId(taskId);
    }

    @Override
    public void insert(List<FilterConditionBean> filter,String taskId) {
        filter.forEach(filterConditionBean -> {
            filterConditionBean.setCreateDate(DateUtil.getNowPreciseToSecond());
            filterConditionBean.setTaskId(taskId);
            filterConditionBean.setUsageState((short)1);
            filterConditionBeanMapper.insert(filterConditionBean);
        });

    }
}
