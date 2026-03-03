package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;

import www.susing.cn.doublerandomsystem.model.bean.jyjc.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.jyjc.JgLaboraInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IJgLaboraInfoService;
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
public class JgLaboraInfoServiceImpl implements IJgLaboraInfoService {
    @Resource
    private JgLaboraInfoBeanMapper jgLaboraInfoBeanMapper;

    /**
     *通过行政Id查询行政Id下的所有检验检测机构
     * @param xzqhDm  行政ID
     * 2019-07-20
     * @return Integer
     */
    @Override
    public Integer selectCountOrderByXzqhId(String xzqhDm) {
        return jgLaboraInfoBeanMapper.selectCountOrderByXzqhId(xzqhDm);
    }

    /**
     *查询所有的行业分类
     * @param xzqhList 行政企划Id集合
     * @param hyflDm 行业分类
     *  2019-07-29
     *  @return int
     */
    @Override
    public int selectByXzqhIdListAndHyflDm(List<String> xzqhList, String hyflDm) {
        return jgLaboraInfoBeanMapper.selectByXzqhIdListAndHyflDm(xzqhList,hyflDm);
    }

    /**
     *查询所有的行业分类
     * @param xzqhIdList 行政企划Id集合
     * @param hyflIdList 机构Id集合
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    @Override
    public List<JgLaboraInfoBean> selectIJgLaboraInfoOrderByxzqhIdListAndjgLaboraInfoIdList(List<String> xzqhIdList, List<String> hyflIdList) {
        return jgLaboraInfoBeanMapper.selectIJgLaboraInfoOrderByxzqhIdListAndjgLaboraInfoIdList(xzqhIdList,hyflIdList);
    }
    /**
     *随机查询检验检测机构
     * @param xzqhIdList 行政企划Id集合
     * @param hyflIdList 机构Id集合
     * @param  count1 随机数量
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    @Override
    public List<JgLaboraInfoBean> selectJyjcjgSjOrderByxzqhIdListAndjgLaboraInfoIdListAndConut(List<String> xzqhIdList, List<String> hyflIdList, Integer count1) {
        return jgLaboraInfoBeanMapper.selectJyjcjgSjOrderByxzqhIdListAndjgLaboraInfoIdListAndConut(xzqhIdList,hyflIdList,count1);
    }

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param jgIdList 行政企划Id集合
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    @Override
    public List<JgLaboraInfoBean> selectJgLaboraInfoBeanByjgIdList(List<String> jgIdList) {
        return jgLaboraInfoBeanMapper.selectJgLaboraInfoBeanByjgIdList(jgIdList);
    }

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param jgIdList 行政企划Id集合
     * @param  page 当前页
     * @param  size 每页大小
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    @Override
    public List<JgLaboraInfoBean> selectJgLaboraInfoBeanByjgIdListFy(List<String> jgIdList,int page,int size,int total) {
        PageBean pageBean = new PageBean(page,size,total);
        return jgLaboraInfoBeanMapper.selectJgLaboraInfoBeanByjgIdListFy(jgIdList,pageBean);
    }

    @Override
    public int selectCountJgLaboraInfoBeanByjgIdListFy(List<String> jgIdList) {
        return jgLaboraInfoBeanMapper.selectCountJgLaboraInfoBeanByjgIdListFy(jgIdList);
    }
}
