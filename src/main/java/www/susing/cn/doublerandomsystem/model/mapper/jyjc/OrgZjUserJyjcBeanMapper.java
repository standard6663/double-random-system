package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;

@Mapper
public interface OrgZjUserJyjcBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(OrgZjUserJyjcBean record);

    int insertSelective(OrgZjUserJyjcBean record);

    OrgZjUserJyjcBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(OrgZjUserJyjcBean record);

    int updateByPrimaryKey(OrgZjUserJyjcBean record);
}