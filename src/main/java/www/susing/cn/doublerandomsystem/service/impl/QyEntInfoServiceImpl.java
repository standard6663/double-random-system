package www.susing.cn.doublerandomsystem.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;
import www.susing.cn.doublerandomsystem.model.mapper.pqc.QyEntInfoBeanMapper;
import www.susing.cn.doublerandomsystem.service.IQyEntInfoService;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class QyEntInfoServiceImpl implements IQyEntInfoService {
    @Resource
    private QyEntInfoBeanMapper qyEntInfoBeanMapper;

    /**
     *通过行政Id查询行政Id下的所有企业
     * @param xzqhId  行政ID
     * @mbg.generated 2019-07-20
     * @return int
     */
    @Override
    public Integer selectCountOrderByXzqhId(String xzqhId) {
        return qyEntInfoBeanMapper.selectCountOrderByXzqhId(xzqhId);
    }
    /**
     *  通过行政区划集合和工业生产许可证分类ID
     *  注：市级查询总数包含区县的数量
     *  @param proTypeInfoBeanId 工业生产许可证分类ID
     *  @param xzquIdList 行政区划集合
     * @return int 查询的数量
     */
    @Override
    public Integer selectByXzqhIdListAndProTypeInfoBeanId(List<String> xzquIdList, String proTypeInfoBeanId) {
        return qyEntInfoBeanMapper.selectByXzqhIdListAndProTypeInfoBeanId(xzquIdList,proTypeInfoBeanId);
    }

    /**
     *  通过行政区划集合和工业生产许可证分类ID集合
     *  注：市级查询总数包含区县的数量
     *  @param  xzquIdList 行政区划集合
     *  @param  proTypeInfoBeanIdList 工业生产许可证分类ID
     * @return List 查询企业
     */
    @Override
    public List<QyEntInfoBean> selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(List<String> xzquIdList, List<String> proTypeInfoBeanIdList) {
        return qyEntInfoBeanMapper.selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(xzquIdList,proTypeInfoBeanIdList);
    }
    /**
     *  通过企业集合和数量查询企业
     *  @param  qyEntInfoBeanList 企业集合
     *  @param  count 数量
     * @return List 企业集合
     */
    @Override
    public List<QyEntInfoBean> selectQySjByQyEntInfoBeanList(List<QyEntInfoBean> qyEntInfoBeanList, int count) {
        List<String> qyEntInfoIdList=new ArrayList<>();
        qyEntInfoBeanList.forEach(qyEntInfoBean -> {
            qyEntInfoIdList.add(qyEntInfoBean.getId());
        });
        return qyEntInfoBeanMapper.selectQySjByQyEntInfoBeanList(qyEntInfoIdList,count);
    }

}
