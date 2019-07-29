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
     *通过分类Id和企业证书类型ID集合查询专家
     * @param protypeIdList 分类Id集合
     * @param count 数量
     * @mbg.generated 2019-07-22
     * @return  List 查询专家
     */
    List<OrgZjUserBean> selectZjSjByorgZjUserBeanList(List<String> protypeIdList, int count);

    /**
     *通过专家Id集合查询企业
     * @param zjIdList 任务ID
     * @mbg.generated 2019-07-22
     * @return List
     */
    List<OrgZjUserBean> selectOrgZjUserBeanByzjIdList(List<String> zjIdList);
}