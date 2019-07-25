package www.susing.cn.doublerandomsystem.model.mapper.pqc;

import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.pqc.QyEntInfoBean;

@Mapper
public interface QyEntInfoBeanMapper {
    int deleteByPrimaryKey(String id);

    int insert(QyEntInfoBean record);

    int insertSelective(QyEntInfoBean record);

    QyEntInfoBean selectByPrimaryKey(String id);

    int updateByPrimaryKeySelective(QyEntInfoBean record);

    int updateByPrimaryKey(QyEntInfoBean record);
}