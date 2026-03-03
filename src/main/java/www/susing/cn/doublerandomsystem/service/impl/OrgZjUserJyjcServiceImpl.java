package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;

import www.susing.cn.doublerandomsystem.model.bean.jyjc.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.model.mapper.jyjc.OrgZjUserJyjcBeanMapper;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserJyjcService;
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

    /**
     *随机查询专家数量
     * @param hyflIdList 机构Id集合
     * @param  count2 随机数量
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    @Override
    public List<OrgZjUserJyjcBean> selectZjSjByorgZjUserJyjcBeanListAndCount(List<String> hyflIdList, Integer count2) {
        return orgZjUserJyjcBeanMapper.selectZjSjByorgZjUserJyjcBeanListAndCount(hyflIdList,count2);
    }

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param zjIdList 行政企划Id集合
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    @Override
    public List<OrgZjUserJyjcBean> selectOrgZjUserJyjcBeanByzjIdList(List<String> zjIdList) {
        return orgZjUserJyjcBeanMapper.selectOrgZjUserJyjcBeanByzjIdList(zjIdList);
    }

    /**
     *通过检验检测机构Id集合查询检验检测机构
     * @param jgZjIdList 行政企划Id集合
     * @param size 每页大小
     * @param page 当前页
     *  2019-07-29
     *  @return List<JgLaboraInfoBean>
     */
    @Override
    public List<OrgZjUserJyjcBean> selectOrgZjUserJyjcBeanByzjIdListFy(List<String> jgZjIdList, int page, int size,int total) {
        PageBean pageBean = new PageBean(page,size,total);
        return orgZjUserJyjcBeanMapper.selectOrgZjUserJyjcBeanByzjIdListFy(jgZjIdList,pageBean);
    }

    @Override
    public int selectCountOrgZjUserJyjcBeanByzjIdListFy(List<String> jgZjIdList) {
        return orgZjUserJyjcBeanMapper.selectCountOrgZjUserJyjcBeanByzjIdListFy(jgZjIdList);
    }
}
