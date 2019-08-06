package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;

import java.util.List;


@Mapper
public interface ExpertInfoBeanMapper {


    /**
     *
     * @mbg.generated 2019-08-05
     */
    int deleteByPrimaryKey(String expertId);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int insert(ExpertInfoBean record);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int insertSelective(ExpertInfoBean record);



    /**
     *
     * @mbg.generated 2019-08-05
     */
    ExpertInfoBean selectByPrimaryKey(String expertId);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int updateByPrimaryKeySelective(ExpertInfoBean record);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int updateByPrimaryKey(ExpertInfoBean record);

    /**
     * 通过任务id查询专家
     *@param taskId 任务ID
     * @date  2019-08-05
     * @return   List<ExpertInfoBean>
     */
    List<ExpertInfoBean> selectByTaskId(String taskId);

    /**
     * 通过任务id查询专家
     *@param taskId 任务ID
     *@param count  随机数
     * @date  2019-08-05
     * @return   List<ExpertInfoBean>
     */
    List<ExpertInfoBean> selectSjZjByTaskId(@Param("taskId") String taskId, @Param("count") Integer count);

    /**
     * 通过专家ID集合查询专家
     *@param expertInfoIdList 任务ID
     * @date  2019-08-05
     * @return   List<ExpertInfoBean>
     */
    List<ExpertInfoBean> selectByExpertIdList(@Param("expertInfoIdList") List<String> expertInfoIdList);
}