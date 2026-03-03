package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.pqc.ProTypeInfoBean;

import java.util.List;
/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */


@Mapper
public interface ProTypeInfoBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(ProTypeInfoBean record);

    int insertSelective(ProTypeInfoBean record);

    ProTypeInfoBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(ProTypeInfoBean record);

    int updateByPrimaryKey(ProTypeInfoBean record);

    /**
     *查询所有工业产品证书分类
     * @date 2019-07-20
     * @return List<ProTypeInfoBean>
     */
    List<ProTypeInfoBean> selectAll();
}