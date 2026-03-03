package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;
import www.susing.cn.doublerandomsystem.util.PageBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Mapper
public interface EntInfoBeanMapper {

    int deleteByPrimaryKey(String entId);


    int insert(EntInfoBean record);


    int insertSelective(EntInfoBean record);


    EntInfoBean selectByPrimaryKey(String entId);


    int updateByPrimaryKeySelective(EntInfoBean record);


    int updateByPrimaryKey(EntInfoBean record);

    /**
     * 通过任务id查询企业信息
     *@param taskId 任务Id
     * @date  2019-08-05
     * @return List<EntInfoBean>
     */
    List<EntInfoBean> selectByTaskId(String taskId);

    /**
     * 通过任务id查询随机企业信息
     *@param taskId 任务Id
     *@param  count 随机数量
     * @date  2019-08-05
     * @return List<EntInfoBean>
     */
    List<EntInfoBean> selectSjQyByTaskId(@Param("taskId") String taskId, @Param("count") Integer count);


    /**
     * 通过任务id查询企业信息
     *@param entInfoIdList 企业ID集合
     * @date  2019-08-05
     * @return List<EntInfoBean>
     */
    List<EntInfoBean> selectByEntIdList(@Param("entInfoIdList") List<String> entInfoIdList);

    /**
     * 通过任务ID和企业集合插入数据到数据库
     *@param newqyIdList 企业ID集合
     *@param pageBean 分页
     * @date  2019-08-15
     * @return  List<EntInfoBean>
     */
    List<EntInfoBean> selectQyEntInfoBeanByqyIdLisFy(@Param("newqyIdList") List<String> newqyIdList, @Param("pageBean")PageBean pageBean);

    int selectCountQyEntInfoBeanByqyIdLisFy(@Param("newqyIdList") List<String> newqyIdList);
}