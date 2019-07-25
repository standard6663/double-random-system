package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.FilterConditionBean;

import java.util.List;

@Mapper
public interface FilterConditionBeanMapper {
    int deleteByPrimaryKey(String taskAreaId);

    int insert(FilterConditionBean record);

    int insertSelective(FilterConditionBean record);

    FilterConditionBean selectByPrimaryKey(String taskAreaId);

    int updateByPrimaryKeySelective(FilterConditionBean record);

    int updateByPrimaryKey(FilterConditionBean record);

    List<FilterConditionBean> selectByTaskId(String taskId);
}