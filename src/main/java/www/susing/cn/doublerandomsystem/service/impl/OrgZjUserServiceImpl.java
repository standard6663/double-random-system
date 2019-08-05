package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.OrgZjUserBeanMapper;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserService;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
@Service
public class OrgZjUserServiceImpl implements IOrgZjUserService {
    @Resource
    private OrgZjUserBeanMapper orgZjUserBeanMapper;

    /**
     *通过行政的集合Id和企业证书类型ID集合查询专家
     * @param proTypeInfoBeanIdList  企业证书类型ID
     * @mbg.generated 2019-07-22
     * @return  List<OrgZjUserBean>
     */
    @Override
    public List<OrgZjUserBean> selectOrgZjUserBeanOrderByAndProTypeInfoIdList(List<String> proTypeInfoBeanIdList) {
        return orgZjUserBeanMapper.selectOrgZjUserBeanOrderByAndProTypeInfoIdList(proTypeInfoBeanIdList);
    }
    /**
     *通过分类Id和企业证书类型ID集合查询专家
     * @param protypeIdList 分类Id集合
     * @param count 数量
     * @mbg.generated 2019-07-22
     * @return  List<OrgZjUserBean>
     */
    @Override
    public List<OrgZjUserBean> selectZjSjByorgZjUserBeanList(List<String> protypeIdList, int count) {

        return orgZjUserBeanMapper.selectZjSjByorgZjUserBeanList(protypeIdList,count);
    }

    /**
     *通过专家Id集合查询企业
     * @param zjIdList 任务ID
     * @mbg.generated 2019-07-22
     * @return List<OrgZjUserBean>
     */
    @Override
    public List<OrgZjUserBean> selectOrgZjUserBeanByzjIdList(List<String> zjIdList) {
        return orgZjUserBeanMapper.selectOrgZjUserBeanByzjIdList(zjIdList);
    }

    /**
     *通过专家Id集合查询专家
     * @param qyZjIdList 专家Id集合
     * @param page 当前页
     *  @param size 每页大小
     * @mbg.generated 2019-07-22
     * @return List<OrgZjUserBean>
     */
    @Override
    public List<OrgZjUserBean> selectOrgZjUserBeanByzjIdListFy(List<String> qyZjIdList, Integer page, Integer size) {
        return orgZjUserBeanMapper.selectOrgZjUserBeanByzjIdListFy(qyZjIdList,page,size);
    }
}
