package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.util.PageBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */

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
    /**
     *随机查询检验检测机构
     * @param xzqhIdList 行政企划Id集合
     * @param hyflIdList 机构Id集合
     * @param  count1 随机数量
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<JgLaboraInfoBean> selectJyjcjgSjOrderByxzqhIdListAndjgLaboraInfoIdListAndConut(@Param("xzqhIdList") List<String> xzqhIdList, @Param("hyflIdList") List<String> hyflIdList,@Param("count1") Integer count1);

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param jgIdList 行政企划Id集合
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<JgLaboraInfoBean> selectJgLaboraInfoBeanByjgIdList(@Param("jgIdList") List<String> jgIdList);
    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param jgIdList 行政企划Id集合
     * @param  pageBean 分页
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<JgLaboraInfoBean> selectJgLaboraInfoBeanByjgIdListFy(@Param("jgIdList") List<String> jgIdList, @Param("page")PageBean pageBean);

    int selectCountJgLaboraInfoBeanByjgIdListFy(@Param("jgIdList") List<String> jgIdList);
}