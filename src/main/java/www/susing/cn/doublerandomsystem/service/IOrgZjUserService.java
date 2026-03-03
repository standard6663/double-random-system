package www.susing.cn.doublerandomsystem.service;
import www.susing.cn.doublerandomsystem.model.bean.pqc.OrgZjUserBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface IOrgZjUserService {

    /**
     *通过行政的集合Id和企业证书类型ID集合查询专家
     * @param proTypeInfoBeanIdList  企业证书类型ID
     * @date  2019-07-22
     * @return  List<OrgZjUserBean>
     */
    List<OrgZjUserBean> selectOrgZjUserBeanOrderByAndProTypeInfoIdList(List<String> proTypeInfoBeanIdList);
    /**
     *通过分类Id和企业证书类型ID集合查询专家
     * @param protypeIdList 分类Id集合
     * @param count 数量
     * @date  2019-07-22
     * @return   List<OrgZjUserBean>
     */
    List<OrgZjUserBean> selectZjSjByorgZjUserBeanList(List<String> protypeIdList,List<String> ranTypeList, int count);

    /**
     *通过专家Id集合查询企业
     * @param zjIdList 任务ID
     * @date  2019-07-22
     * @return List<OrgZjUserBean>
     */
    List<OrgZjUserBean> selectOrgZjUserBeanByzjIdList(List<String> zjIdList);

    /**
     *通过专家Id集合查询专家
     * @param qyZjIdList 专家Id集合
     * @param page 当前页
     *  @param size 每页大小
     * @date  2019-07-22
     * @return List<OrgZjUserBean>
     */
    List<OrgZjUserBean> selectOrgZjUserBeanByzjIdListFy(List<String> qyZjIdList, int page, int size,int total);

    int selectCountOrgZjUserBeanByzjIdListFy(List<String> qyZjIdList);
}