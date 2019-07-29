package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;

import java.util.List;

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
     * @mbg.generated 2019-07-20
     * @return int
     */
    Integer selectCountOrderByXzqhId(@Param("xzqhId") String xzqhId);
    /**
     *  通过行政区划集合和工业生产许可证分类ID
     *  注：市级查询总数包含区县的数量
     *  @param proTypeInfoBeanId 工业生产许可证分类ID
     *  @param xzquIdList 行政区划集合
     * @return int 查询的数量
     */
    Integer selectByXzqhIdListAndProTypeInfoBeanId(@Param("xzquIdList") List<String> xzquIdList, @Param("proTypeInfoBeanId") String proTypeInfoBeanId);
    /**
     *  通过行政区划集合和工业生产许可证分类ID集合
     *  注：市级查询总数包含区县的数量
     *  @param  xzquIdList 行政区划集合
     *  @param  proTypeInfoBeanIdList 工业生产许可证分类ID
     * @return List 查询企业
     */
    List<QyEntInfoBean> selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(@Param("xzquIdList") List<String> xzquIdList, @Param("proTypeInfoBeanIdList") List<String> proTypeInfoBeanIdList);

    /**
     *  通过企业集合和数量查询企业
     *  @param
     *  @param  count 数量
     * @return List 企业集合
     */
    List<QyEntInfoBean> selectQySjByQyEntInfoBeanList(@Param("xzqhIdList") List<String> xzqhIdList,@Param("protypeIdList") List<String> protypeIdList, @Param("count") int count);

    List<QyEntInfoBean> selectQyEntInfoByqyIdList(@Param("qyIdList") List<String> qyIdList);
}