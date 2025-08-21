
package Class;


public class Helper {
    
    private static boolean isTransactionSuccess = false;
    
    public static boolean getStatusTransactionSuccess() {
        return isTransactionSuccess;
    }
    
    public static void setStatusTransactionSuccess(boolean value) {
        isTransactionSuccess = value;
    }
    
}
