package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.hbdrs.DxzqhJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.DxzqhJyjcBeanExample;
import www.susing.cn.doublerandomsystem.model.bean.pqc.DxzqhBean;

import java.util.List;

public interface IDxzqhJyjcService {
    /**
     *
     * @mbg.generated 2019-07-29
     */
    long countByExample(DxzqhJyjcBeanExample example);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int deleteByExample(DxzqhJyjcBeanExample example);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int insert(DxzqhJyjcBean record);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int insertSelective(DxzqhJyjcBean record);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    List<DxzqhJyjcBean> selectByExample(DxzqhJyjcBeanExample example);

    /**
     * 通过行政区划ID查询行政区划的名称和ID
     *@param xzqhId 行政区划的ID
     * @mbg.generated 2019-07-29
     * @return  List
     */
    List<DxzqhJyjcBean> selectByXzquhId(String xzqhId);
}
