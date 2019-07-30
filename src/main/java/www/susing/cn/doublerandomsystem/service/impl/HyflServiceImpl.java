package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;

import www.susing.cn.doublerandomsystem.model.bean.jyjc.HyflBean;

import www.susing.cn.doublerandomsystem.model.mapper.jyjc.HyflBeanMapper;
import www.susing.cn.doublerandomsystem.service.IHyflService;

import javax.annotation.Resource;
import java.util.List;
@Service
public class HyflServiceImpl implements IHyflService {
    @Resource
    private HyflBeanMapper hyflBeanMapper;

    /**
     *查询所有的行业分类
     * @mbg.generated 2019-07-29
     */
    @Override
    public List<HyflBean> selectAll() {
        return hyflBeanMapper.selectAll();
    }

    /**
     *通过Id查行业分类
     *  2019-07-29
     *  @return List<HyflBean>
     */
    @Override
    public HyflBean selectById(String hyflId) {
        return hyflBeanMapper.selectByPrimaryKey(hyflId);
    }


}
