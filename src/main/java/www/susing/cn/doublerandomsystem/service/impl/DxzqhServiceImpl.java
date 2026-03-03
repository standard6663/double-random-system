package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.bean.pqc.DxzqhBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.DxzqhBeanMapper;
import www.susing.cn.doublerandomsystem.service.IDxzqhService;

import javax.annotation.Resource;
import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
@Service
public class DxzqhServiceImpl implements IDxzqhService {
    @Resource
    private DxzqhBeanMapper dxzqhBeanMapper;
    /**
     * 通过行政区划父级Id查行政区划
     * @param xzqhId 行政区划ID
     * @return List<DxzqhBean>
     */
    @Override
    public List<DxzqhBean> selectByXzquhId(String xzqhId) {
        return dxzqhBeanMapper.selectByXzquhId(xzqhId);
    }


}