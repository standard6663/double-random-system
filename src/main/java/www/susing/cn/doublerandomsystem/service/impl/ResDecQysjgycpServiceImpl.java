package www.susing.cn.doublerandomsystem.service.impl;
import org.springframework.stereotype.Service;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.ResDecQysjgycpBeanMapper;
import www.susing.cn.doublerandomsystem.service.IResDecQysjgycpService;

import javax.annotation.Resource;

@Service
public class ResDecQysjgycpServiceImpl  implements IResDecQysjgycpService{
    @Resource
    private ResDecQysjgycpBeanMapper resDecQysjgycpBeanMapper;

}
