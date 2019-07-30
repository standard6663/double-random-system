package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;

import java.util.List;

@Mapper
public interface JgLaboraInfoBeanMapper {
    int deleteByPrimaryKey(String liid);

    int insert(JgLaboraInfoBean record);

    int insertSelective(JgLaboraInfoBean record);

    JgLaboraInfoBean selectByPrimaryKey(String liid);

    int updateByPrimaryKeySelective(JgLaboraInfoBean record);

    int updateByPrimaryKey(JgLaboraInfoBean record);

    /**
     *通过行政Id查询行政Id下的所有检验检测机构
     * @param xzqhDm  行政ID
     * 2019-07-20
     * @return int
     */
    Integer selectCountOrderByXzqhId(@Param("xzqhDm") String xzqhDm);

    /**
     *查询所有的行业分类
     * @param xzqhList 行政企划Id集合
     * @param hyflDm 行业分类
     *  2019-07-29
     *  @return Integer
     */
    int selectByXzqhIdListAndHyflDm(@Param("xzqhList") List<String> xzqhList, @Param("hyflDm") String hyflDm);

    /**
     *查询所有的行业分类
     * @param xzqhIdList 行政企划Id集合
     * @param hyflIdList 机构Id集合
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<JgLaboraInfoBean> selectIJgLaboraInfoOrderByxzqhIdListAndjgLaboraInfoIdList(@Param("xzqhIdList") List<String> xzqhIdList, @Param("hyflIdList") List<String> hyflIdList);

    List<JgLaboraInfoBean> selectJyjcjgSjOrderByxzqhIdListAndjgLaboraInfoIdListAndConut(@Param("xzqhIdList") List<String> xzqhIdList, @Param("hyflIdList") List<String> hyflIdList,@Param("count1") Integer count1);
}