package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;

import java.util.List;

@Mapper
public interface QyEntInfoBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(QyEntInfoBean record);

    int insertSelective(QyEntInfoBean record);

    QyEntInfoBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(QyEntInfoBean record);

    int updateByPrimaryKey(QyEntInfoBean record);

    Integer selectCountOrderByXzqhId(String xzqhId);

    Integer selectByXzqhIdListAndProTypeInfoBeanId(List<String> xzquIdList, String proTypeInfoBeanId);

    List<QyEntInfoBean> selectQyEntInfoOrderByXzqhIdListAndProTypeInfoIdList(List<String> xzquIdList, List<String> proTypeInfoBeanIdList);
}