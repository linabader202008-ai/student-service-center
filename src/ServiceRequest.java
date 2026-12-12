public class ServiceRequest {
    private int requestID;
    private String studentName;
    private String serviceType;
    private int priority;
    private String description;

    public ServiceRequest(int requestID, String studentName, String serviceType, int priority, String description) {
        this.requestID = requestID;
        this.studentName = studentName;
        this.serviceType = serviceType;
        this.priority = priority;
        this.description = description;
    }

    public int getRequestID() {
        return requestID;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public int getPriority() {
        return priority;
    }

    public String getDescription() {
        return description;
    }

    public void setRequestID(int requestID) {
        this.requestID = requestID;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString() {
        return "\nRequest ID: " + requestID
                + "\nStudent Name: " + studentName
                + "\nStudent Service Type: " + serviceType
                + "\nStudent priority: " + priority
                + "\nStudent Description: " + description;
    }
}
