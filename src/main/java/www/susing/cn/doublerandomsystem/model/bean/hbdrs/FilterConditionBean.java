package www.susing.cn.doublerandomsystem.model.bean.hbdrs;

import java.util.Date;

public class FilterConditionBean {
    private String taskAreaId;

    private String taskId;

    private String relateId;

    private Short type;

    private Date createDate;

    private Short usageState;

    public String getTaskAreaId() {
        return taskAreaId;
    }

    public void setTaskAreaId(String taskAreaId) {
        this.taskAreaId = taskAreaId;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getRelateId() {
        return relateId;
    }

    public void setRelateId(String relateId) {
        this.relateId = relateId;
    }

    public Short getType() {
        return type;
    }

    public void setType(Short type) {
        this.type = type;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Short getUsageState() {
        return usageState;
    }

    public void setUsageState(Short usageState) {
        this.usageState = usageState;
    }
}