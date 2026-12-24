
package model;

public class BlockIpAction implements DefenseAction {

    @Override
    public void execute(String ipAddress) {
        System.out.println("SECURITY:IP blocked:"+ipAddress);
    }

    @Override
    public String getActionName() {
        return"Block IP";
    }
    
}
