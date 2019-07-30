package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;

import java.util.List;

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
}