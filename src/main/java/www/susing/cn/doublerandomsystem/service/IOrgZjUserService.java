package www.susing.cn.doublerandomsystem.service;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;

import java.util.List;

public interface IOrgZjUserService {

    /**
     *通过行政的集合Id和企业证书类型ID集合查询专家
     * @param proTypeInfoBeanIdList  企业证书类型ID
     * @mbg.generated 2019-07-22
     * @return  List 查询专家
     */
    List<OrgZjUserBean> selectOrgZjUserBeanOrderByAndProTypeInfoIdList(List<String> proTypeInfoBeanIdList);
    /**
     *通过行政的集合Id和企业证书类型ID集合查询专家
     * @param
     * @param count 数量
     * @mbg.generated 2019-07-22
     * @return  List 查询专家
     */
    List<OrgZjUserBean> selectZjSjByorgZjUserBeanList(List<String> protypeIdList, int count);

    List<OrgZjUserBean> selectOrgZjUserBeanByzjIdList(List<String> zjIdList);
}