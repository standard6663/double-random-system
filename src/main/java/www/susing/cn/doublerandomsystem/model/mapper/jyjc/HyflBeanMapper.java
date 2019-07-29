package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.HyflBean;

@Mapper
public interface HyflBeanMapper {
    int deleteByPrimaryKey(String hyflDm);

    int insert(HyflBean record);

    int insertSelective(HyflBean record);

    HyflBean selectByPrimaryKey(String hyflDm);

    int updateByPrimaryKeySelective(HyflBean record);

    int updateByPrimaryKey(HyflBean record);
}