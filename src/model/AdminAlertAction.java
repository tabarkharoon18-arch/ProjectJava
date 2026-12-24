
package model;

public class AdminAlertAction implements DefenseAction {

    @Override
    public void execute(String ipAddress) {
        System.out.println("WARNING: Admin alerted about IP:"+ipAddress);
    }

    @Override
    public String getActionName() {
        return "Admin Alert";
    }
    
}
