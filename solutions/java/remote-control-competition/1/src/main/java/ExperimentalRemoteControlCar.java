public class ExperimentalRemoteControlCar implements RemoteControlCar{

    private int distanceCovered;
    
    public void drive() {
        distanceCovered = distanceCovered + 20;
    }

    public int getDistanceTravelled() {
        return distanceCovered;
    }
}
