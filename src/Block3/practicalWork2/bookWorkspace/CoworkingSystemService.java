package Block3.practicalWork2.bookWorkspace;

import java.util.List;

public interface CoworkingSystemService{

    Workspace addWorkspace(Workspace workspace);
    void removeWorkspace(Workspace workspace);

    User registerUser(User user);

    void bookWorkspace(User user, Workspace workspace);
    void cancelBooking(User user, Workspace workspace);
    List<Workspace> getAvailableWorkspaces();
}
