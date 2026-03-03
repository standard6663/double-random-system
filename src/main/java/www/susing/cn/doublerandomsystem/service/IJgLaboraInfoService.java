package www.susing.cn.doublerandomsystem.service;


import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface IJgLaboraInfoService {

    /**
     *通过行政Id查询行政Id下的所有检验检测机构
     * @param xzqhDm  行政ID
     * 2019-07-20
     * @return Integer
     */
    Integer selectCountOrderByXzqhId(String xzqhDm);

    /**
     *查询所有的行业分类
     * @param xzqhList 行政企划Id集合
     * @param hyflDm 行业分类
     *  2019-07-29
     *  @return int
     */
    int selectByXzqhIdListAndHyflDm(List<String> xzqhList, String hyflDm);

    /**
     *查询所有的行业分类
     * @param xzqhIdList 行政企划Id集合
     * @param hyflIdList 机构Id集合
     *  @date 2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<JgLaboraInfoBean> selectIJgLaboraInfoOrderByxzqhIdListAndjgLaboraInfoIdList(List<String> xzqhIdList, List<String> hyflIdList);

    /**
     *随机查询检验检测机构
     * @param xzqhIdList 行政企划Id集合
     * @param hyflIdList 机构Id集合
     * @param  count1 随机数量
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<JgLaboraInfoBean> selectJyjcjgSjOrderByxzqhIdListAndjgLaboraInfoIdListAndConut(List<String> xzqhIdList, List<String> hyflIdList, Integer count1);

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param jgIdList 行政企划Id集合
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<JgLaboraInfoBean> selectJgLaboraInfoBeanByjgIdList(List<String> jgIdList);

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param jgIdList 行政企划Id集合
     * @param  page 当前页
     * @param  size 每页大小
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    List<JgLaboraInfoBean> selectJgLaboraInfoBeanByjgIdListFy(List<String> jgIdList,int page,int size,int total);

    int selectCountJgLaboraInfoBeanByjgIdListFy(List<String> jgIdList);
}
