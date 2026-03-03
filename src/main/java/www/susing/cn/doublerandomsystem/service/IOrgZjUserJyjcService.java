package www.susing.cn.doublerandomsystem.service;


import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface IOrgZjUserJyjcService {

    /**
     *通过行业分类集合查询专家
     * @param HyflIdList 行业分类Id集合
     * @date  2019-07-29
     *  @return List<OrgZjUserJyjcBean>
     */
    List<OrgZjUserJyjcBean> selectOrgZjUserJyjcOrderByJgLaboraInfoIdList(List<String> HyflIdList);

    /**
     *随机查询专家数量
     * @param hyflIdList 机构Id集合
     * @param  count2 随机数量
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<OrgZjUserJyjcBean> selectZjSjByorgZjUserJyjcBeanListAndCount(List<String> hyflIdList, Integer count2);

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param zjIdList 行政企划Id集合
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<OrgZjUserJyjcBean> selectOrgZjUserJyjcBeanByzjIdList(List<String> zjIdList);

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param jgZjIdList 行政企划Id集合
     * @param size 每页大小
     * @param page 当前页
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<OrgZjUserJyjcBean> selectOrgZjUserJyjcBeanByzjIdListFy(List<String> jgZjIdList, int page, int size,int total);

    int selectCountOrgZjUserJyjcBeanByzjIdListFy(List<String> jgZjIdList);
}
