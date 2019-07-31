package www.susing.cn.doublerandomsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.TaskInfoBeanMapper;
import www.susing.cn.doublerandomsystem.model.mapper.jyjc.HyflBeanMapper;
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

    @Resource
    private HyflBeanMapper mHyflBeanMapper;

    @ResponseBody
    @RequestMapping("/testXzqh")
    public Object testXzqh(){
        return mDxzqhBeanMapper.selectAll();
    }

    @ResponseBody
    @RequestMapping("/testXzqh1")
    public Object testXzqh1(){
        return mDxzqhBeanMapper.selectByXzquhId("420000");
    }

    @ResponseBody
    @RequestMapping("/testTaskInfo")
    public Object testTaskInfo(){
        return mTaskInfoBeanMapper.selectByPrimaryKey("1");
    }

    @ResponseBody
    @RequestMapping("/testHyfl")
    public Object testHyfl(){
        return mHyflBeanMapper.selectByPrimaryKey("00");
    }

}
