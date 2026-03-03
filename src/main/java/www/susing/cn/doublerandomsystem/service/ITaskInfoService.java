package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface ITaskInfoService {



    /**
     * 插入过滤条件到任务表
     * @date  2019-07-23
     * @return String 任务Id
     */
    String insert(HttpServletRequest request);


    /**
     *  通过任务Id查询实体
     *@param id 任务Id
     * @date  2019-07-23
     * @return TaskInfoBean 实体
     */
    TaskInfoBean selectByPrimaryKey(String id);
    /**
     * 插入过滤条件到任务表
     * @date 2019-07-23
     * @return String 任务Id
     */

    TaskInfoBean selectFoodPackTask();

    String insertJyjc(HttpServletRequest request);

    /**
     * 通过任务时间或者任务名称或者任务类型查询任务
     * @date 2019-07-23
     * @param  taskType 任务类型
     * @param  createDate 创建时间
     * @param   taskName 任务名称
     * @param usageState 任务状态
     * @return List<TaskInfoBean>
     */
    List<TaskInfoBean> selectTaskInfoListBytaskTypeOrtaskNameOrcreateDate( short taskType, String taskName, Date createDate, Short usageState);

    /**
     * 通过Ip查询任务
     * @param ipAddress ip地址
     * @date 2019-8-2
     * @return  List<TaskInfoBean>
     */
    List<TaskInfoBean> selectByIpAddress(String ipAddress);

    /**
     * 通过Ip查询任务
     * @param taskInfoBean 任务实体
     * @date  2019-8-6
     * @return  int
     */
    int updateByPrimaryKeySelective(TaskInfoBean taskInfoBean);

    /**
     * 插入企业任务
     * @date  2019-8-6
     * @return String
     */
    String insertEntInfoBean(HttpServletRequest request);
    /**
     * 插入专家任务
     * @date  2019-8-6
     * @return String
     */
    String insertExpertInfoBean(HttpServletRequest request);

    String insertTaskInfoBean(HttpServletRequest request);

    List<TaskInfoBean> getAllTask();

}
