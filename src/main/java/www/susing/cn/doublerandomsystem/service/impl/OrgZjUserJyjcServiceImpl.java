package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.OrgZjUserJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.OrgZjUserJyjcBeanExample;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.OrgZjUserJyjcBeanMapper;
import www.susing.cn.doublerandomsystem.service.IOrgZjUserJyjcService;

import javax.annotation.Resource;
import java.util.List;
@Service
public class OrgZjUserJyjcServiceImpl implements IOrgZjUserJyjcService {
    @Resource
    private OrgZjUserJyjcBeanMapper orgZjUserJyjcBeanMapper;
    @Override
    public long countByExample(OrgZjUserJyjcBeanExample example) {
        return orgZjUserJyjcBeanMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(OrgZjUserJyjcBeanExample example) {
        return orgZjUserJyjcBeanMapper.deleteByExample(example);
    }

    @Override
    public int insert(OrgZjUserJyjcBean record) {
        return orgZjUserJyjcBeanMapper.insert(record);
    }

    @Override
    public int insertSelective(OrgZjUserJyjcBean record) {
        return orgZjUserJyjcBeanMapper.insertSelective(record);
    }

    @Override
    public List<OrgZjUserJyjcBean> selectByExample(OrgZjUserJyjcBeanExample example) {
        return orgZjUserJyjcBeanMapper.selectByExample(example);
    }
}
