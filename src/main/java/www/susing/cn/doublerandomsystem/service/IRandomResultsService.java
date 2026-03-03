package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.hbdrs.EntInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.RandomResultsBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface IRandomResultsService {
    /**
     *  企业随机结果插入数据到数据库
     * @param taskId 任务ID
     * @param qyEntInfoBeanSjList 企业集合
     * @date  2019-07-22
     */
    void insertQyEntInfoBean(List<QyEntInfoBean> qyEntInfoBeanSjList,String taskId);

    /**
     *专家随机结果插入数据到数据库
     * @param taskId 任务ID
     * @param orgZjSjUserBeanList 专家集合
     * @date 2019-07-22
     */
    void insertOrgZjUserBean(List<OrgZjUserBean> orgZjSjUserBeanList, String taskId);

    /**
     *通过任务Id查询结果数据
     * @param taskId 任务ID
     * @date 2019-07-22
     * @return List<RandomResultsBean>
     */
    List<RandomResultsBean> selectByTaskId(String taskId);

    /**
     *检验检测机构随机结果插入数据到数据库
     * @param taskId 任务ID
     * @param jgLaboraInfoBeanList 检验检测机构随机结果
     * @date  2019-07-22
     *
     */
    void insertjgLaboraInfoBeanList(List<JgLaboraInfoBean> jgLaboraInfoBeanList, String taskId);

    /**
     *专家随机结果插入数据到数据库
     * @param taskId 任务ID
     * @param orgZjUserJyjcBeanList 专家集合
     * @date  2019-07-22
     */
    void insertorgZjUserJyjcBeanList(List<OrgZjUserJyjcBean> orgZjUserJyjcBeanList, String taskId);
    /**
     *专家随机结果插入数据到数据库
     * @param taskInfoIdList 任务ID集合
     *  @date 2019-07-22
     * @return  List<RandomResultsBean>
     */

    List<RandomResultsBean> selectRandomResultsBytaskInfoIdList(List<String> taskInfoIdList);

    /**
     *企业随机结果插入数据到数据库
     * @param entInfoBeanList 企业集合
     * @param taskId 任务ID
     *  @date 2019-08-06
     */
    void insertEntInfoBean(List<EntInfoBean> entInfoBeanList,String taskId);
    /**
     *企业随机结果插入数据到数据库
     * @param expertInfoBeanList 企业集合
     * @param taskId 任务ID
     *  @date 2019-08-06
     */
    void insertExpertInfoBean(List<ExpertInfoBean> expertInfoBeanList, String taskId);

    List<RandomResultsBean> getEntResult(String taskId,String entId);

}
