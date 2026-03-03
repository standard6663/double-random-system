package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;

import www.susing.cn.doublerandomsystem.model.bean.jyjc.DxzqhJyjcBean;

import www.susing.cn.doublerandomsystem.model.mapper.jyjc.DxzqhJyjcBeanMapper;
import www.susing.cn.doublerandomsystem.service.IDxzqhJyjcService;

import javax.annotation.Resource;
import java.util.List;
/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Service
public class DxzqhJyjcServiceImpl implements IDxzqhJyjcService {
    @Resource
    private DxzqhJyjcBeanMapper dxzqhJyjcBeanMapper;


    /**
     * 通过行政区划ID查询行政区划的名称和ID
     *@param xzqhId 行政区划的ID
     * @date 2019-07-29
     * @return  List<DxzqhJyjcBean>
     */
    @Override
    public List<DxzqhJyjcBean> selectByXzquhId(String xzqhId) {
        return dxzqhJyjcBeanMapper.selectByXzquhId(xzqhId);
    }


}
