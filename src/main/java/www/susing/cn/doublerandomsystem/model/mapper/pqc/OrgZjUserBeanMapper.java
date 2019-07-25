package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;

import java.util.List;

@Mapper
public interface OrgZjUserBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(OrgZjUserBean record);

    int insertSelective(OrgZjUserBean record);

    OrgZjUserBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(OrgZjUserBean record);

    int updateByPrimaryKey(OrgZjUserBean record);

    List<OrgZjUserBean> selectOrgZjUserBeanOrderByAndProTypeInfoIdList(@Param("proTypeInfoBeanIdList") List<String> proTypeInfoBeanIdList);
}