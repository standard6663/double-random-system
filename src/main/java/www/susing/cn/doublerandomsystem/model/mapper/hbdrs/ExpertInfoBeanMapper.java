package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;

import java.util.List;
/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */

@Mapper
public interface ExpertInfoBeanMapper {


    int deleteByPrimaryKey(String expertId);


    int insert(ExpertInfoBean record);


    int insertSelective(ExpertInfoBean record);




    ExpertInfoBean selectByPrimaryKey(String expertId);


    int updateByPrimaryKeySelective(ExpertInfoBean record);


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

    /**
     * 通过专家集合ID分页
     *@param qyZjIdList 专家集合
     *@param page 当前页
     *@param size  每页大小
     *@date  2019-08-15
     *@return List<ExpertInfoBean>
     */
    List<ExpertInfoBean> selectExpertInfoBeanByzjIdListFy(@Param("qyZjIdList") List<String> qyZjIdList, @Param("page") int page, @Param("size") int size);
}