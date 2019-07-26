package www.susing.cn.doublerandomsystem.service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;

import java.util.List;

public interface IFilterConditionService {

    /**
     * 通过任务ID查询企业名称
     *@param taskId 任务Id
     * @mbg.generated 2019-07-23
     * @return List 过滤条件集合
     */
    List<FilterConditionBean> selectByTaskId(String taskId);

    /**
     * 插入过滤条件到数据库
     *@param taskId 任务Id
     *@param filter 过滤条件集合
     * @mbg.generated 2019-07-23
     */
    void insert(List<FilterConditionBean> filter,String taskId);

}
