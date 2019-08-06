package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;

import java.util.List;
/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */

@Mapper
public interface OrgZjUserJyjcBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(OrgZjUserJyjcBean record);

    int insertSelective(OrgZjUserJyjcBean record);

    OrgZjUserJyjcBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(OrgZjUserJyjcBean record);

    int updateByPrimaryKey(OrgZjUserJyjcBean record);

    /**
     *通过行业分类集合查询专家
     * @param HyflIdList 行业分类Id集合
     *  2019-07-29
     *  @return List<OrgZjUserJyjcBean>
     */
    List<OrgZjUserJyjcBean> selectOrgZjUserJyjcOrderByJgLaboraInfoIdList(@Param("HyflIdList") List<String> HyflIdList);

    /**
     *随机查询专家数量
     * @param hyflIdList 机构Id集合
     * @param  count2 随机数量
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<OrgZjUserJyjcBean> selectZjSjByorgZjUserJyjcBeanListAndCount(@Param("hyflIdList") List<String> hyflIdList, @Param("count2") Integer count2);

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param zjIdList 行政企划Id集合
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<OrgZjUserJyjcBean> selectOrgZjUserJyjcBeanByzjIdList(@Param("zjIdList") List<String> zjIdList);

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param jgZjIdList 行政企划Id集合
     * @param size 每页大小
     * @param page 当前页
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<OrgZjUserJyjcBean> selectOrgZjUserJyjcBeanByzjIdListFy(@Param("jgZjIdList") List<String> jgZjIdList, @Param("page") Integer page,@Param("size") Integer size);
}