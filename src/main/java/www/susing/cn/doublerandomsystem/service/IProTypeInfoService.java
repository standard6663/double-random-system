package www.susing.cn.doublerandomsystem.service;


import www.susing.cn.doublerandomsystem.model.bean.pqc.ProTypeInfoBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface IProTypeInfoService {
    /**
     *查询所有工业产品证书分类
     * @date  2019-07-20
     * @return List<ProTypeInfoBean>
     */
    List<ProTypeInfoBean> selectAll();
    ProTypeInfoBean selectByPrimaryKey(String id);
}
