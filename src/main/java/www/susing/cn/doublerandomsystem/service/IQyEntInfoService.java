package www.susing.cn.doublerandomsystem.service;




import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;

import java.util.List;
import java.util.Map;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface IQyEntInfoService {
    /**
     *通过行政Id查询行政Id下的所有企业
     * @param xzqhId  行政ID
     * @date  2019-07-20
     * @return int
     */
    Integer selectCountOrderByXzqhId(String xzqhId);


    /**
     *  通过行政区划集合和工业生产许可证分类ID
     *  注：市级查询总数包含区县的数量
     *  @param proTypeInfoBeanId 工业生产许可证分类ID
     *  @param xzquIdList 行政区划集合
     * @return int 查询的数量
     */
    Integer selectByXzqhIdListAndProTypeInfoBeanId(List<String> xzquIdList, String proTypeInfoBeanId );


    /**
     *  通过行政区划集合和工业生产许可证分类ID集合
     *  注：市级查询总数包含区县的数量
     *  @param  xzquIdList 行政区划集合
     *  @param  proTypeInfoBeanIdList 工业生产许可证分类ID
     * @return List 查询企业
     */

    List<QyEntInfoBean> selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(List<String> xzquIdList, List<String> proTypeInfoBeanIdList);


    /**
     *  通过企业Id集合和和行政区划Id数量查询企业
     *  @param xzqhIdList 行政区划集合Id
     *  @param  protypeIdList 分类Id集合
     *  @param  count 数量
     *  @param  count3 备选数量
     * @return List<QyEntInfoBean>
     */
    List<QyEntInfoBean> selectQySjByQyEntInfoBeanList(List<String> xzqhIdList,List<String> protypeIdList,List<String> ranTypeList, int count,int count3);

    /**
     *通过企业Id集合查询企业
     * @param qyIdList 任务ID
     * @date 2019-07-22
     * @return List<QyEntInfoBean>
     */
    List<QyEntInfoBean> selectQyEntInfoByqyIdList(List<String> qyIdList);

    List<Map<String,Object>> selectQyZsInfoByqyIdList(List<String> qyIdList);

    List<Map<String,Object>> selectQySpzsInfoByqyIdList(List<String> qyIdList);

    List<QyEntInfoBean> selectQyEntInfoByqyIdListOrder(List<String> qyIdList);
    /**
     *通过企业Id集合查询企业
     * @param qyIdList 任务ID
     * @param  page 当前页
     * @param  size 每页大小
     * @date  2019-07-22
     * @return List<QyEntInfoBean>
     */
    List<QyEntInfoBean> selectQyEntInfoByqyIdListFy( List<String> qyIdList,int page,int size,int total);
    /**
     *通过企业Id集合查询企业总数
     * @param qyIdList 任务ID
     */
    int selectCountQyEntInfoByqyIdListFy(List<String> qyIdList);

    /**
     * 市州随机
     * @param xzqhCode  行政区划
     * @param randomNumber 随机数量
     * @return List<QyEntInfoBean>
     */
    List<QyEntInfoBean> selectQyEntInfoListByXzqh(String xzqhCode, int randomNumber);
}
