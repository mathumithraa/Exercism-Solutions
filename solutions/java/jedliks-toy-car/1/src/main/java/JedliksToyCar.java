public class JedliksToyCar {

    public int distanceCovered;
    public int batteryPercentage = 100;
    
    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public String distanceDisplay() {
        String displayDistance = "Driven " + distanceCovered + " meters";
        return displayDistance;
    }

    public String batteryDisplay() {
        if(batteryPercentage > 0){
            String displayBattery = "Battery at "+batteryPercentage + "%";
            return displayBattery;
        }else{
            return "Battery empty";
        }
    }

    public void drive() {
        if(batteryPercentage != 0){
            distanceCovered = distanceCovered + 20;
            batteryPercentage = batteryPercentage - 1;
        }
    }
}
