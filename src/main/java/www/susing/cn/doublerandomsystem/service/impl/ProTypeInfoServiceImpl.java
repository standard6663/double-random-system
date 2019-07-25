package www.susing.cn.doublerandomsystem.service.impl;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import www.susing.cn.doublerandomsystem.model.bean.pqc.ProTypeInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.ProTypeInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IProTypeInfoService;

import javax.annotation.Resource;
import java.util.List;
@Service
@Transactional(isolation = Isolation.DEFAULT, propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
public class ProTypeInfoServiceImpl implements IProTypeInfoService {
    @Resource
    private ProTypeInfoBeanMapper proTypeInfoBeanMapper;
    /**
     *查询所有工业产品证书分类
     * @mbg.generated 2019-07-20
     * @return List 查询工业产品分类
     */
    @Override
    public List<ProTypeInfoBean> selectAll() {
        return proTypeInfoBeanMapper.selectAll();
    }
}
