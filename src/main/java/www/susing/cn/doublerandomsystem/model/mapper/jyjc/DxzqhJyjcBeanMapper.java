package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.DxzqhJyjcBean;

@Mapper
public interface DxzqhJyjcBeanMapper {
    int deleteByPrimaryKey(String xzqhDm);

    int insert(DxzqhJyjcBean record);

    int insertSelective(DxzqhJyjcBean record);

    DxzqhJyjcBean selectByPrimaryKey(String xzqhDm);

    int updateByPrimaryKeySelective(DxzqhJyjcBean record);

    int updateByPrimaryKey(DxzqhJyjcBean record);
}