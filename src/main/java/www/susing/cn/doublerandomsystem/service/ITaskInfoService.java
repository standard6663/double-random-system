package www.susing.cn.doublerandomsystem.service;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;

import java.util.Date;
import java.util.List;

public interface ITaskInfoService {



    /**
     * 插入过滤条件到任务表
     * @mbg.generated 2019-07-23
     * @return String 任务Id
     */
    String insert();


    /**
     *  通过任务Id查询实体
     *@param id 任务Id
     * @mbg.generated 2019-07-23
     * @return TaskInfoBean 实体
     */
    TaskInfoBean selectByPrimaryKey(String id);
    /**
     * 插入过滤条件到任务表
     * @mbg.generated 2019-07-23
     * @return String 任务Id
     */

    String insertJyjc();

    /**
     * 通过任务时间或者任务名称或者任务类型查询任务
     * @date 2019-07-23
     * @param  taskType 任务类型
     * @param  createDate 创建时间
     * @param   taskName 任务名称
     * @return List<TaskInfoBean>
     */
    List<TaskInfoBean> selectTaskInfoListBytaskTypeOrtaskNameOrcreateDate( short taskType, String taskName, Date createDate);

    /**
     * 通过Ip查询任务
     * @param ipAddress
     * @date 2019-8-2
     * @return  TaskInfoBean
     */
    TaskInfoBean selectByIpAddress(String ipAddress);
}
