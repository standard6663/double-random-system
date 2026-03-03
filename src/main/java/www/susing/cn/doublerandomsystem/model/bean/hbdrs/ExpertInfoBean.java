package www.susing.cn.doublerandomsystem.model.bean.hbdrs;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class ExpertInfoBean {
    /**
     * null
     */
    private String expertId;

    /**
     * 原系统ID
     */
    private String oldExpertId;

    /**
     * 专家名称
     */
    private String expertName;

    /**
     * 专家所属单位
     */
    private String expertUnitname;

    /**
     * 专家所属领域
     */
    private String expertType;

    /**
     * 任务id,关联 任务信息（TASK_INFO） taskId
     */
    private String taskId;

    /**
     * 创建时间，时间格式“YYYY-MM-DD HH:mm:ss”
     */
    private Date createDate;

    /**
     * 有效状态：1.现行有效  2.删除状态
     */
    private Short usageState;
}