package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;

@Mapper
public interface JgLaboraInfoBeanMapper {
    int deleteByPrimaryKey(String liid);

    int insert(JgLaboraInfoBean record);

    int insertSelective(JgLaboraInfoBean record);

    JgLaboraInfoBean selectByPrimaryKey(String liid);

    int updateByPrimaryKeySelective(JgLaboraInfoBean record);

    int updateByPrimaryKey(JgLaboraInfoBean record);
}