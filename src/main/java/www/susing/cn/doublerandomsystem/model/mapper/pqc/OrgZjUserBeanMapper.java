package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.util.PageBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */

@Mapper
public interface OrgZjUserBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(OrgZjUserBean record);

    int insertSelective(OrgZjUserBean record);

    OrgZjUserBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(OrgZjUserBean record);

    int updateByPrimaryKey(OrgZjUserBean record);
    /**
     *通过行政的集合Id和企业证书类型ID集合查询专家
     * @param proTypeInfoBeanIdList  企业证书类型ID
     * @date  2019-07-22
     * @return  List 查询专家
     */
    List<OrgZjUserBean> selectOrgZjUserBeanOrderByAndProTypeInfoIdList(@Param("proTypeInfoBeanIdList") List<String> proTypeInfoBeanIdList);

    /**
     *通过分类Id和企业证书类型ID集合查询专家
     * @param protypeIdList 分类Id集合
     * @param count 数量
     * @date  2019-07-22
     * @return  List 查询专家
     */
    List<OrgZjUserBean> selectZjSjByorgZjUserBeanList(@Param("protypeIdList") List<String> protypeIdList,@Param("ranTypeList") List<String> ranTypeList,@Param("count") Integer count);

    /**
     *通过专家Id集合查询企业
     * @param zjIdList 任务ID
     * @date 2019-07-22
     * @return List
     */
    List<OrgZjUserBean> selectOrgZjUserBeanByzjIdList(@Param("zjIdList") List<String> zjIdList);

    /**
     *通过专家Id集合查询企业
     * @param qyZjIdList 专家Id集合
     * @param pageBean 分页
     * @date 2019-07-22
     * @return List<OrgZjUserBean>
     */
    List<OrgZjUserBean> selectOrgZjUserBeanByzjIdListFy(@Param("qyZjIdList") List<String> qyZjIdList, @Param("pageBean")PageBean pageBean);

    int selectCountOrgZjUserBeanByzjIdListFy(@Param("qyZjIdList") List<String> qyZjIdList);
}