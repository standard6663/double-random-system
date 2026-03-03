package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.util.PageBean;

import java.util.List;
import java.util.Map;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */



@Mapper
public interface QyEntInfoBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(QyEntInfoBean record);

    int insertSelective(QyEntInfoBean record);

    QyEntInfoBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(QyEntInfoBean record);

    int updateByPrimaryKey(QyEntInfoBean record);
    /**
     *通过行政Id查询行政Id下的所有企业
     * @param xzqhId  行政ID
     * @date  2019-07-20
     * @return Integer
     */
    Integer selectCountOrderByXzqhId(@Param("xzqhId") String xzqhId);
    /**
     *  通过行政区划集合和工业生产许可证分类ID
     *  注：市级查询总数包含区县的数量
     *  @param proTypeInfoBeanId 工业生产许可证分类ID
     *  @param xzquIdList 行政区划集合
     * @return Integer 查询的数量
     */
    Integer selectByXzqhIdListAndProTypeInfoBeanId(@Param("xzquIdList") List<String> xzquIdList, @Param("proTypeInfoBeanId") String proTypeInfoBeanId);
    /**
     *  通过行政区划集合和工业生产许可证分类ID集合
     *  注：市级查询总数包含区县的数量
     *  @param  xzquIdList 行政区划集合
     *  @param  proTypeInfoBeanIdList 工业生产许可证分类ID
     * @return List<QyEntInfoBean>
     */
    List<QyEntInfoBean> selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(@Param("xzquIdList") List<String> xzquIdList, @Param("proTypeInfoBeanIdList") List<String> proTypeInfoBeanIdList);

    /**
     *  通过企业Id集合和和行政区划Id数量查询企业
     *  @param xzqhIdList 行政区划集合Id
     *  @param  protypeIdList 分类Id集合
     *  @param  count 数量
     * @return List<QyEntInfoBean>
     */
    List<QyEntInfoBean> selectQySjByQyEntInfoBeanList(@Param("xzqhIdList") List<String> xzqhIdList,@Param("protypeIdList") List<String> protypeIdList, @Param("count") int count);

    /**
     *通过企业Id集合查询企业
     * @param qyIdList 任务ID
     * @date  2019-07-22
     * @return  List<QyEntInfoBean>
     */
    List<QyEntInfoBean> selectQyEntInfoByqyIdList(@Param("qyIdList") List<String> qyIdList);

    List<Map<String,Object>> selectQyZsInfoByqyIdList(@Param("qyIdList") List<String> qyIdList);

    List<Map<String,Object>> selectQySpzsInfoByqyIdList(@Param("qyIdList") List<String> qyIdList);


    List<QyEntInfoBean> selectQyEntInfoByqyIdListOrder(@Param("qyIdList") List<String> qyIdList);
    /**
     *通过企业Id集合查询企业
     * @param qyIdList 任务ID
     * @param  pageBean 分页
     * @date  2019-07-22
     * @return List<QyEntInfoBean>
     */
    List<QyEntInfoBean> selectQyEntInfoByqyIdListFy(@Param("qyIdList") List<String> qyIdList, @Param("page")PageBean pageBean);
    /**
     *通过企业Id集合查询企业总数
     * @param qyIdList 任务ID
     * @date  2019-07-22
     * @return List<QyEntInfoBean>
     */
    int selectCountQyEntInfoByqyIdListFy(@Param("qyIdList") List<String> qyIdList);

    int selectCount(String fieldName,String notes);

    List<QyEntInfoBean> selectQyEntInfoListByXzqh(@Param("xzqhCode") String xzqhCode,@Param("randomNumber") int randomNumber);
}