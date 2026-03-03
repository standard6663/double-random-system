package www.susing.cn.doublerandomsystem.controller;

import com.alibaba.excel.EasyExcelFactory;
import com.alibaba.excel.metadata.Sheet;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import www.susing.cn.doublerandomsystem.model.bean.jyjc.DxzqhJyjcBean;
import www.susing.cn.doublerandomsystem.model.bean.pqc.DxzqhBean;
import www.susing.cn.doublerandomsystem.model.mapper.hbdrs.TaskInfoBeanMapper;
import www.susing.cn.doublerandomsystem.model.mapper.jyjc.HyflBeanMapper;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.DxzqhBeanMapper;
import www.susing.cn.doublerandomsystem.service.IDxzqhJyjcService;
import www.susing.cn.doublerandomsystem.service.IDxzqhService;
import www.susing.cn.doublerandomsystem.util.ResultBean;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

//import static org.apache.tomcat.util.file.ConfigFileLoader.getInputStream;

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

    @Resource
    private IDxzqhService iDxzqhService;

    @Resource
    private IDxzqhJyjcService iDxzqhJyjcService;

    @ResponseBody
    @RequestMapping("/testXzqh")
    public Object testXzqh(HttpServletRequest request) {
        System.out.println("type = " + request.getParameter("type"));
        return mDxzqhBeanMapper.selectAll();
    }

    @ResponseBody
    @RequestMapping("/testXzqh1")
    public Object testXzqh1(HttpServletRequest request) {
        System.out.println("type = " + request.getParameter("type"));
        return mDxzqhBeanMapper.selectByXzquhId("420000");
    }

    @ResponseBody
    @RequestMapping("/testTaskInfo")
    public Object testTaskInfo(HttpServletRequest request) {
        System.out.println("type = " + request.getParameter("type"));
        return mTaskInfoBeanMapper.selectByPrimaryKey("1");
    }

    @ResponseBody
    @RequestMapping("/testHyfl")
    public Object testHyfl(HttpServletRequest request) {
        System.out.println("type = " + request.getParameter("type"));
        return mHyflBeanMapper.selectByPrimaryKey("00");
    }


    @ResponseBody
    @RequestMapping("/testXzqhByType")
    public Object testXzqhByType(HttpServletRequest request, @RequestParam(value = "type") int type) {
        ResultBean<JSONObject> result = new ResultBean<>();
        JSONObject data = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        switch (type) {
            case 1:
                List<DxzqhBean> dxzqhBeans = iDxzqhService.selectByXzquhId("420000");
                dxzqhBeans.forEach(dxzqhBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("relateId", dxzqhBean.getId());
                    data2.put("name", dxzqhBean.getXzqhMc());
                    data2.put("type", "1");
                    jsonArray.add(data2);
                });
                break;
            case 2:
                List<DxzqhJyjcBean> dxzqhJyjcBeanList = iDxzqhJyjcService.selectByXzquhId("420000");
                dxzqhJyjcBeanList.forEach(dxzqhJyjcBean -> {
                    JSONObject data2 = new JSONObject();
                    data2.put("relateId", dxzqhJyjcBean.getXzqhDm());
                    data2.put("name", dxzqhJyjcBean.getXzqhMc());
                    data2.put("type", "1");
                    jsonArray.add(data2);
                });
                break;
            default:
                break;
        }
        data.put("jsonArray", jsonArray);
        return result.success(data, "查询成功");
    }


//    @ResponseBody
//    @RequestMapping("/test001")
//    public Object test001(){
//        try {
//            InputStream inputStream = getInputStream("D:\\aa.xlsx");
//            List<Object> read = EasyExcelFactory.read(inputStream, new Sheet(1, 0));
//            System.out.print(read);
//            return read;
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        return "0";
//    }
}
