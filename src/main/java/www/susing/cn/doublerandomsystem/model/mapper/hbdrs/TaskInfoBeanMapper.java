package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;

import java.util.Date;
import java.util.List;


/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Mapper
public interface TaskInfoBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(TaskInfoBean record);

    int insertSelective(TaskInfoBean record);

    TaskInfoBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(TaskInfoBean record);

    int updateByPrimaryKey(TaskInfoBean record);

    /**
     * 通过任务时间或者任务名称或者任务类型查询任务
     * @date 2019-07-23
     * @param  taskType 任务类型
     * @param  createDate 创建时间
     * @param   taskName 任务名称
     * @return List<TaskInfoBean>
     */
    List<TaskInfoBean>  selectTaskInfoListBytaskTypeOrtaskNameOrcreateDate(@Param("taskType") short taskType, @Param("taskName") String taskName, @Param("createDate") Date createDate,@Param("usageState") Short usageState);

    /**
     * 通过Ip查询任务
     * @param ipAddress ip地址
     * @date 2019-8-2
     * @return  List<TaskInfoBean>
     */
    List<TaskInfoBean> selectByIpAddress(@Param("ipAddress") String ipAddress);

    List<TaskInfoBean> selectFoodPackTask();

    List<TaskInfoBean> getAllTask();
}