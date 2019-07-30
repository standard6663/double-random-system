package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;

import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.model.mapper.jyjc.OrgZjUserJyjcBeanMapper;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserJyjcService;

import javax.annotation.Resource;
import java.util.List;
@Service
public class OrgZjUserJyjcServiceImpl implements IOrgZjUserJyjcService {
    @Resource
    private OrgZjUserJyjcBeanMapper orgZjUserJyjcBeanMapper;

    /**
     *通过行业分类集合查询专家
     * @param HyflIdList 行业分类Id集合
     *  2019-07-29
     *  @return List<OrgZjUserJyjcBean>
     */

    @Override
    public List<OrgZjUserJyjcBean> selectOrgZjUserJyjcOrderByJgLaboraInfoIdList(List<String> HyflIdList) {
        return orgZjUserJyjcBeanMapper.selectOrgZjUserJyjcOrderByJgLaboraInfoIdList(HyflIdList);
    }
}
