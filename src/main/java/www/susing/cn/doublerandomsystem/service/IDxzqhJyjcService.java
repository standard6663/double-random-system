package www.susing.cn.doublerandomsystem.service;

import www.susing.cn.doublerandomsystem.model.bean.jyjc.DxzqhJyjcBean;


import java.util.List;

public interface IDxzqhJyjcService {


    /**
     * 通过行政区划ID查询行政区划的名称和ID
     *@param xzqhId 行政区划的ID
     * @mbg.generated 2019-07-29
     * @return  List
     */
    List<DxzqhJyjcBean> selectByXzquhId(String xzqhId);

}
