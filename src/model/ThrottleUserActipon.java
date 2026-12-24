
package model;

public class ThrottleUserActipon implements DefenseAction {

    @Override
    public void execute(String ipAddress) {
        System.out.println("SECURITY:Request rate limited for IP;"+ipAddress);
    }

    @Override
    public String getActionName() {
        return "Throttle User";
    }
    
}
