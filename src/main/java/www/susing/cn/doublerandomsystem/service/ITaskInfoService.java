package www.susing.cn.doublerandomsystem.service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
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
}
