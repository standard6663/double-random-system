package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.HyflBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.HyflBeanExample;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.HyflBeanMapper;
import www.susing.cn.doublerandomsystem.service.IHyflService;

import javax.annotation.Resource;
import java.util.List;
@Service
public class HyflServiceImpl implements IHyflService {
    @Resource
    private HyflBeanMapper hyflBeanMapper;
    @Override
    public long countByExample(HyflBeanExample example) {
        return hyflBeanMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(HyflBeanExample example) {
        return hyflBeanMapper.deleteByExample(example);
    }

    @Override
    public int insert(HyflBean record) {
        return hyflBeanMapper.insert(record);
    }

    @Override
    public int insertSelective(HyflBean record) {
        return hyflBeanMapper.insertSelective(record);
    }

    @Override
    public List<HyflBean> selectByExample(HyflBeanExample example) {
        return hyflBeanMapper.selectByExample(example);
    }
    /**
     *查询所有的行业分类
     * @mbg.generated 2019-07-29
     */
    @Override
    public List<HyflBean> selectAll() {
        return hyflBeanMapper.selectAll();
    }
}
