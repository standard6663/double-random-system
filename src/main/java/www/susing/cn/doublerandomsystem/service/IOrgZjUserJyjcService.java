package www.susing.cn.doublerandomsystem.service;


import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;

import java.util.List;

public interface IOrgZjUserJyjcService {

    /**
     *通过行业分类集合查询专家
     * @param HyflIdList 行业分类Id集合
     *  2019-07-29
     *  @return List<OrgZjUserJyjcBean>
     */
    List<OrgZjUserJyjcBean> selectOrgZjUserJyjcOrderByJgLaboraInfoIdList(List<String> HyflIdList);
}
