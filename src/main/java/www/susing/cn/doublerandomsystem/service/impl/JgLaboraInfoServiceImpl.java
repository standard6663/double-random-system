package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.JgLaboraInfoBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.JgLaboraInfoBeanExample;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.JgLaboraInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IJgLaboraInfoService;

import javax.annotation.Resource;
import java.util.List;
@Service
public class JgLaboraInfoServiceImpl implements IJgLaboraInfoService {
    @Resource
    private JgLaboraInfoBeanMapper jgLaboraInfoBeanMapper;
    @Override
    public long countByExample(JgLaboraInfoBeanExample example) {
        return jgLaboraInfoBeanMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(JgLaboraInfoBeanExample example) {
        return jgLaboraInfoBeanMapper.deleteByExample(example);
    }

    @Override
    public int insert(JgLaboraInfoBean record) {
        return jgLaboraInfoBeanMapper.insert(record);
    }

    @Override
    public int insertSelective(JgLaboraInfoBean record) {
        return jgLaboraInfoBeanMapper.insertSelective(record);
    }

    @Override
    public List<JgLaboraInfoBean> selectByExample(JgLaboraInfoBeanExample example) {
        return jgLaboraInfoBeanMapper.selectByExample(example);
    }
}
