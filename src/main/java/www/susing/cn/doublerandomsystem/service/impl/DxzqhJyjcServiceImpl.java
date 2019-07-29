package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.DxzqhJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.DxzqhJyjcBeanExample;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.DxzqhJyjcBeanMapper;
import www.susing.cn.doublerandomsystem.service.IDxzqhJyjcService;

import javax.annotation.Resource;
import java.util.List;
@Service
public class DxzqhJyjcServiceImpl implements IDxzqhJyjcService {
    @Resource
    private DxzqhJyjcBeanMapper dxzqhJyjcBeanMapper;
    @Override
    public long countByExample(DxzqhJyjcBeanExample example) {
        return dxzqhJyjcBeanMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(DxzqhJyjcBeanExample example) {
        return dxzqhJyjcBeanMapper.deleteByExample(example);
    }

    @Override
    public int insert(DxzqhJyjcBean record) {
        return dxzqhJyjcBeanMapper.insert(record);
    }

    @Override
    public int insertSelective(DxzqhJyjcBean record) {
        return dxzqhJyjcBeanMapper.insertSelective(record);
    }

    @Override
    public List<DxzqhJyjcBean> selectByExample(DxzqhJyjcBeanExample example) {
        return dxzqhJyjcBeanMapper.selectByExample(example);
    }

    /**
     * 通过行政区划ID查询行政区划的名称和ID
     *@param xzqhId 行政区划的ID
     * @mbg.generated 2019-07-29
     * @return  List
     */
    @Override
    public List<DxzqhJyjcBean> selectByXzquhId(String xzqhId) {
        return dxzqhJyjcBeanMapper.selectByXzquhId(xzqhId);
    }
}
