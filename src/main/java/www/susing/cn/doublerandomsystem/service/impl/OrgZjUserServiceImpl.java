package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.OrgZjUserBeanMapper;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserService;
import www.susing.cn.doublerandomsystem.util.PageBean;

import javax.annotation.Resource;
import java.util.List;
/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Service
public class OrgZjUserServiceImpl implements IOrgZjUserService {
    @Resource
    private OrgZjUserBeanMapper orgZjUserBeanMapper;

    /**
     *通过行政的集合Id和企业证书类型ID集合查询专家
     * @param proTypeInfoBeanIdList  企业证书类型ID
     * @date  2019-07-22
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
     * @date  2019-07-22
     * @return  List<OrgZjUserBean>
     */
    @Override
    public List<OrgZjUserBean> selectZjSjByorgZjUserBeanList(List<String> protypeIdList,List<String> ranTypeList, int count) {
        return orgZjUserBeanMapper.selectZjSjByorgZjUserBeanList(protypeIdList,ranTypeList,count);
    }

    /**
     *通过专家Id集合查询企业
     * @param zjIdList 任务ID
     * @date  2019-07-22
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
     * @param size 每页大小
     * @date 2019-07-22
     * @return List<OrgZjUserBean>
     */
    @Override
    public List<OrgZjUserBean> selectOrgZjUserBeanByzjIdListFy(List<String> qyZjIdList, int page, int size,int total) {
        PageBean pageBean = new PageBean(page,size,total);
        return orgZjUserBeanMapper.selectOrgZjUserBeanByzjIdListFy(qyZjIdList,pageBean);
    }

    @Override
    public int selectCountOrgZjUserBeanByzjIdListFy(List<String> qyZjIdList) {
        return orgZjUserBeanMapper.selectCountOrgZjUserBeanByzjIdListFy(qyZjIdList);
    }
}
