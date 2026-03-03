package www.susing.cn.doublerandomsystem.service;
import www.susing.cn.doublerandomsystem.model.bean.pqc.DxzqhBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface IDxzqhService {
    /**
     * 通过行政区划父级Id查行政区划
     * @param xzqhId 行政区划ID
     * @return List<DxzqhBean>
     */
    List<DxzqhBean> selectByXzquhId(String xzqhId);
}
