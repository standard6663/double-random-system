package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.hbdrs.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.OrgZjUserJyjcBeanExample;

import java.util.List;

public interface IOrgZjUserJyjcService {
    /**
     *
     * @mbg.generated 2019-07-29
     */
    long countByExample(OrgZjUserJyjcBeanExample example);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int deleteByExample(OrgZjUserJyjcBeanExample example);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int insert(OrgZjUserJyjcBean record);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    int insertSelective(OrgZjUserJyjcBean record);

    /**
     *
     * @mbg.generated 2019-07-29
     */
    List<OrgZjUserJyjcBean> selectByExample(OrgZjUserJyjcBeanExample example);
}
