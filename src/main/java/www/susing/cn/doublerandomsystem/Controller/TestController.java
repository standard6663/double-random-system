package www.susing.cn.doublerandomsystem.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.TaskInfoBeanMapper;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.DxzqhBeanMapper;

import javax.annotation.Resource;

/**
 * describe:
 *
 * @author czq
 * @date 2019/07/25
 */
@RequestMapping("/TestController")
@Controller
public class TestController {

    @Resource
    private DxzqhBeanMapper mDxzqhBeanMapper;

    @Resource
    private TaskInfoBeanMapper mTaskInfoBeanMapper;

    @ResponseBody
    @RequestMapping("/testXzqh")
    public Object testXzqh(){
        return mDxzqhBeanMapper.selectAll();
    }

    @ResponseBody
    @RequestMapping("/testTaskInfo")
    public Object testTaskInfo(){
        return mTaskInfoBeanMapper.selectByPrimaryKey("1");
    }

}
