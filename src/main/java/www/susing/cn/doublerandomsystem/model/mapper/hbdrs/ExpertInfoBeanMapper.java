package www.susing.cn.doublerandomsystem.model.mapper.hbdrs;


import org.apache.ibatis.annotations.Mapper;
import www.susing.cn.doublerandomsystem.model.bean.hbdrs.ExpertInfoBean;


@Mapper
public interface ExpertInfoBeanMapper {


    /**
     *
     * @mbg.generated 2019-08-05
     */
    int deleteByPrimaryKey(String expertId);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int insert(ExpertInfoBean record);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int insertSelective(ExpertInfoBean record);



    /**
     *
     * @mbg.generated 2019-08-05
     */
    ExpertInfoBean selectByPrimaryKey(String expertId);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int updateByPrimaryKeySelective(ExpertInfoBean record);

    /**
     *
     * @mbg.generated 2019-08-05
     */
    int updateByPrimaryKey(ExpertInfoBean record);
}