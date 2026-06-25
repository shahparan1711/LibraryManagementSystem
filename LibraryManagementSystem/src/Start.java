import fileio.BorrowFileHandler;
import frames.LoginFrame;

public class  Start {
    public static void main(String[] args) {
        BorrowFileHandler.updateFines();
        new LoginFrame();
    }
}
