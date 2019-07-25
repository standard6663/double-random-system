package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.pqc.DxzqhBean;

import java.util.List;

@Mapper
public interface DxzqhBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(DxzqhBean record);

    int insertSelective(DxzqhBean record);

    DxzqhBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(DxzqhBean record);

    int updateByPrimaryKey(DxzqhBean record);

    List<DxzqhBean> selectAll();

    List<DxzqhBean> selectByXzquhId(String xzqhId);

    List<DxzqhBean> selectByXzquhIdNew(String xzqhId);
}