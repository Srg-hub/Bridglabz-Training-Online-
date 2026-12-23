
public class AccessRights {
    
    public static void main(String[] args) {

        int code = 5;

        // Check individual permissions
        boolean view = (code & 1) != 0;

        boolean edit = (code & 2) != 0;

        boolean delete = (code & 4) != 0;

        // Convert boolean values into Yes/No
        String viewStatus = view ? "Yes" : "No";

        String editStatus = edit ? "Yes" : "No";

        String deleteStatus = delete ? "Yes" : "No";

        System.out.println(
                "Code " + code
                + " -> View: " + viewStatus
                + " | Edit: " + editStatus
                + " | Delete: " + deleteStatus);
    }
}

