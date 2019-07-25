package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.TaskInfoBean;

@Mapper
public interface TaskInfoBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(TaskInfoBean record);

    int insertSelective(TaskInfoBean record);

    TaskInfoBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(TaskInfoBean record);

    int updateByPrimaryKey(TaskInfoBean record);

}