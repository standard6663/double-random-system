package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */

public interface IExpertInfoServcie {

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
    List<ExpertInfoBean> selectSjZjByTaskId(String taskId, Integer count);

    /**
     * 通过专家ID集合查询专家
     *@param expertInfoIdList 任务ID
     * @date  2019-08-05
     * @return   List<ExpertInfoBean>
     */
    List<ExpertInfoBean> selectByExpertIdList(List<String> expertInfoIdList);
    /**
     * 通过专家集合和任务ID插入专家
     *@param expertInfoBeanList 专家集合
     *@param taskIdByZj 任务ID
     *@date  2019-08-05
     */
    void insertExpertInfoBean(List<ExpertInfoBean> expertInfoBeanList,String taskIdByZj);

    /**
     * 通过专家集合ID分页
     *@param zjIdList 专家集合
     *@param page 当前页
     *@param size  每页大小
     *@date  2019-08-15
     *@return List<ExpertInfoBean>
     */
    List<ExpertInfoBean> selectExpertInfoBeanByzjIdListFy(List<String> zjIdList, int page, int size,int total);

    int selectCountExpertInfoBeanByzjIdListFy(List<String> zjIdList);
}
