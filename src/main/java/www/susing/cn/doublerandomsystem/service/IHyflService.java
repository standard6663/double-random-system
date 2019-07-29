package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.hbdrs.HyflBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.HyflBeanExample;

import java.util.List;

public interface IHyflService {
    /**
     *
     * @mbg.generated 2019-07-29
     */
    long countByExample(HyflBeanExample example);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int deleteByExample(HyflBeanExample example);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int insert(HyflBean record);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int insertSelective(HyflBean record);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    List<HyflBean> selectByExample(HyflBeanExample example);
    /**
     *查询所有的行业分类
     * @mbg.generated 2019-07-29
     */
    List<HyflBean> selectAll();
}
