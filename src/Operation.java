public class Operation {
    private ServiceRequest request;
    private String queueType;
    private String indicator;
    private String action;

    public Operation(ServiceRequest request, String queueType, String indicator, String action) {
        this.request = request;
        this.queueType = queueType;
        this.indicator = indicator;
        this.action = action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getAction() {
        return action;
    }

    public void setRequest(ServiceRequest opr) {
        this.request = opr;
    }

    public void setQueueType(String queueType) {
        this.queueType = queueType;
    }

    public void setIndicator(String indicator) {
        this.indicator = indicator;
    }

    public ServiceRequest getRequest() {
        return request;
    }

    public String getQueueType() {
        return queueType;
    }

    public String getIndicator() {
        return indicator;
    }

    public String toString() {
        return request + "\nAction: " + action + " on " + queueType
                + (queueType.equals("deque") ? " at " + indicator : "");
    }
}
