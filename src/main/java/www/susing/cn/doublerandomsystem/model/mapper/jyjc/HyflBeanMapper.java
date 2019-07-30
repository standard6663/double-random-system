package www.susing.cn.doublerandomsystem.model.mapper.jyjc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.HyflBean;

import java.util.List;

@Mapper
public interface HyflBeanMapper {
    int deleteByPrimaryKey(String hyflDm);

    int insert(HyflBean record);

    int insertSelective(HyflBean record);

    HyflBean selectByPrimaryKey(String hyflDm);

    int updateByPrimaryKeySelective(HyflBean record);

    int updateByPrimaryKey(HyflBean record);
    /**
     *查询所有的行业分类
     * @mbg.generated 2019-07-29
     */
    List<HyflBean> selectAll();

    /**
     *查询所有的行业分类
     * @param xzqhList 行政企划Id集合
     * @param hyflDm 行业分类
     *  2019-07-29
     *  @return Integer
     */

}