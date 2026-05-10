package oracle.hr.adf.beans;

import java.io.Serializable;

import oracle.adf.controller.TaskFlowId;

public class RegionsBean implements Serializable {
    private String taskFlowId = "/WEB-INF/taskflows/fragments/Main-BTF.xml#Main-BTF";

    public RegionsBean() {
    }

    public TaskFlowId getDynamicTaskFlowId() {
        return TaskFlowId.parse(taskFlowId);
    }

    public void setDynamicTaskFlowId(String taskFlowId) {
        this.taskFlowId = taskFlowId;
    }

    public String mainBTF() {
        setDynamicTaskFlowId("/WEB-INF/taskflows/fragments/Main-BTF.xml#Main-BTF");
        return null;
    }

    public String ticketBookingBTF() {
        setDynamicTaskFlowId("/WEB-INF/taskflows/fragments/TicketBooking-BTF.xml#TicketBooking-BTF");
        return null;
    }

    public String userProfileBTF() {
        setDynamicTaskFlowId("/WEB-INF/taskflows/fragments/UserProfile-BTF.xml#UserProfile-BTF");
        return null;
    }
}
