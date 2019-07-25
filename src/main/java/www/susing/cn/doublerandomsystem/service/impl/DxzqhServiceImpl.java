package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import www.susing.cn.doublerandomsystem.model.bean.pqc.DxzqhBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.DxzqhBeanMapper;
import www.susing.cn.doublerandomsystem.service.IDxzqhService;

import javax.annotation.Resource;
import java.util.List;


@Service
@Transactional(isolation = Isolation.DEFAULT, propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class DxzqhServiceImpl implements IDxzqhService {
    @Resource
    private DxzqhBeanMapper dxzqhBeanMapper;
    /**
     * 通过行政区划父级Id查行政区划
     * @param xzqhId 行政区划ID
     * @return List 查询行政区划
     */
    @Override
    public List<DxzqhBean> selectByXzquhId(String xzqhId) {
        return dxzqhBeanMapper.selectByXzquhId(xzqhId);
    }


}