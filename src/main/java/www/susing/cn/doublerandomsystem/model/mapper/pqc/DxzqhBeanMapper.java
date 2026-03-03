package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.pqc.DxzqhBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */


@Mapper
public interface DxzqhBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(DxzqhBean record);

    int insertSelective(DxzqhBean record);

    DxzqhBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(DxzqhBean record);

    int updateByPrimaryKey(DxzqhBean record);

    List<DxzqhBean> selectAll();


    /**
     * 通过行政区划父级Id查行政区划
     * @param xzqhId 行政区划ID
     * List<DxzqhBean>
     */
    List<DxzqhBean> selectByXzquhId(String xzqhId);

}