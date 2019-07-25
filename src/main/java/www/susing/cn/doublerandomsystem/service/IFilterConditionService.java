package www.susing.cn.doublerandomsystem.service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;

import java.util.List;

public interface IFilterConditionService {

    /**
     * 通过任务ID查询企业名称
     *@param taskId 任务Id
     * @mbg.generated 2019-07-23
     */
    List<FilterConditionBean> selectByTaskId(String taskId);


    void insert(List<FilterConditionBean> filter,String taskId);

}
