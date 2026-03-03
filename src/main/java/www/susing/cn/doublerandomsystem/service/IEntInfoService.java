package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface IEntInfoService {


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
    List<EntInfoBean> selectSjQyByTaskId(String taskId,Integer count);
    /**
     * 通过任务id查询企业信息
     *@param entInfoIdList 企业ID集合
     * @date  2019-08-05
     * @return List<EntInfoBean>
     */
    List<EntInfoBean> selectByEntIdList(List<String> entInfoIdList);

    /**
     * 通过任务ID和企业集合插入数据到数据库
     *@param entInfoBeanList 企业ID集合
     *@param taskIdByqy 任务ID
     * @date  2019-08-05
     */
    void insertEntInfoBean(List<EntInfoBean> entInfoBeanList, String taskIdByqy);
    /**
     * 通过任务ID和企业集合插入数据到数据库
     *@param newqyIdList 企业ID集合
     *@param page 当前页
     *@param size 每页条数
     * @date  2019-08-15
     */
    List<EntInfoBean> selectQyEntInfoBeanByqyIdListFy(List<String> newqyIdList, int page, int size,int total);

    int selectCountQyEntInfoBeanByqyIdListFy(List<String> newqyIdList);
}
