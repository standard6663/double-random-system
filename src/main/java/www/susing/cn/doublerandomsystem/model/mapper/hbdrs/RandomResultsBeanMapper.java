package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;

import java.util.List;

@Mapper
public interface RandomResultsBeanMapper {
    int deleteByPrimaryKey(String randomResultId);

    int insert(RandomResultsBean record);

    int insertSelective(RandomResultsBean record);

    RandomResultsBean selectByPrimaryKey(String randomResultId);

    int updateByPrimaryKeySelective(RandomResultsBean record);

    int updateByPrimaryKey(RandomResultsBean record);

    /**
     *通过任务Id查询结果数据
     * @param taskId 任务ID
     * @param
     * @mbg.generated 2019-07-22
     * @return List
     */
    List<RandomResultsBean> selectByTaskId(String taskId);


}