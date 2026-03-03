package www.susing.cn.doublerandomsystem.service;


import www.susing.cn.doublerandomsystem.model.bean.jyjc.HyflBean;

import java.util.List;

/**
 * describe:
 *
 * @author zbw
 * @date 2019/07/25
 */
public interface IHyflService {

    /**
     *查询所有的行业分类
     * @date  2019-07-29
     *  @return List<HyflBean>
     */
    List<HyflBean> selectAll();
    /**
     *通过Id查行业分类
     *  2019-07-29 HyflId
     *  @param  hyflId
     *  @return HyflBean
     *
     */
    HyflBean selectById(String hyflId);
}
