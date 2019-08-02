package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;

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
     * 通过任务Id查询结果数据
     *
     * @param taskId 任务ID
     * @param
     * @return List
     * @mbg.generated 2019-07-22
     */
    List<RandomResultsBean> selectByTaskId(String taskId);
    /**
     *专家随机结果插入数据到数据库
     * @param taskInfoIdList 任务ID集合
     *  @date 2019-07-22
     * @return List<RandomResultsBean>
     */
    List<RandomResultsBean> selectRRandomResultsBytaskInfoIdList(@Param("taskInfoIdList") List<String> taskInfoIdList);



}