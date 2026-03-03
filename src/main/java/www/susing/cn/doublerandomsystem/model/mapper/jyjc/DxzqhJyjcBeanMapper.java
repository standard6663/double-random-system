package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.DxzqhJyjcBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */

@Mapper
public interface DxzqhJyjcBeanMapper {
    int deleteByPrimaryKey(String xzqhDm);

    int insert(DxzqhJyjcBean record);

    int insertSelective(DxzqhJyjcBean record);

    DxzqhJyjcBean selectByPrimaryKey(String xzqhDm);

    int updateByPrimaryKeySelective(DxzqhJyjcBean record);

    int updateByPrimaryKey(DxzqhJyjcBean record);

    /**
     * 通过行政区划ID查询行政区划的名称和ID
     * 行政区划的ID
     * @date 2019-07-29
     * @return  List<DxzqhJyjcBean>
     */
    List<DxzqhJyjcBean> selectByXzquhId(String xzqhId);


}