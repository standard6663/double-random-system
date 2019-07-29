package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.hbdrs.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.JgLaboraInfoBeanExample;

import java.util.List;

public interface IJgLaboraInfoService {
    /**
     *
     * @mbg.generated 2019-07-29
     */
    long countByExample(JgLaboraInfoBeanExample example);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int deleteByExample(JgLaboraInfoBeanExample example);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int insert(JgLaboraInfoBean record);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int insertSelective(JgLaboraInfoBean record);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    List<JgLaboraInfoBean> selectByExample(JgLaboraInfoBeanExample example);
}
