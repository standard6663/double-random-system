package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.pqc.ResDecQysjgycpBean;

@Mapper
public interface ResDecQysjgycpBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(ResDecQysjgycpBean record);

    int insertSelective(ResDecQysjgycpBean record);

    ResDecQysjgycpBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(ResDecQysjgycpBean record);

    int updateByPrimaryKey(ResDecQysjgycpBean record);
}