package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;

import java.util.List;
/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Mapper
public interface FilterConditionBeanMapper {
    int deleteByPrimaryKey(String taskAreaId);

    int insert(FilterConditionBean record);

    int insertSelective(FilterConditionBean record);

    FilterConditionBean selectByPrimaryKey(String taskAreaId);

    int updateByPrimaryKeySelective(FilterConditionBean record);

    int updateByPrimaryKey(FilterConditionBean record);

    /**
     * 通过任务ID查询企业名称
     *@param taskId 任务Id
     * @date 2019-07-23
     * @return List<FilterConditionBean>
     */
    List<FilterConditionBean> selectByTaskId(String taskId);
}