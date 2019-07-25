package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.OrgZjUserBeanMapper;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserService;

import javax.annotation.Resource;
import java.util.List;
@Service
@Transactional(isolation = Isolation.DEFAULT, propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class OrgZjUserServiceImpl implements IOrgZjUserService {
    @Resource
    private OrgZjUserBeanMapper orgZjUserBeanMapper;

    /**
     *通过行政的集合Id和企业证书类型ID集合查询专家
     * @param proTypeInfoBeanIdList  企业证书类型ID
     * @mbg.generated 2019-07-22
     * @return  List 查询专家
     */
    @Override
    public List<OrgZjUserBean> selectOrgZjUserBeanOrderByAndProTypeInfoIdList(List<String> proTypeInfoBeanIdList) {
        return orgZjUserBeanMapper.selectOrgZjUserBeanOrderByAndProTypeInfoIdList(proTypeInfoBeanIdList);
    }
}
