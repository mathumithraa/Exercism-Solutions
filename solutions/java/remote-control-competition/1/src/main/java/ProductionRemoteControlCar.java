class ProductionRemoteControlCar implements RemoteControlCar,Comparable<ProductionRemoteControlCar>{

    private int distanceCovered;
    private int victoriesCount; 
    
    public void drive() {
        distanceCovered = distanceCovered + 10;
    }

    public int getDistanceTravelled() {
        return distanceCovered;
    }

    public int getNumberOfVictories() {
        return victoriesCount;
    }

    public void setNumberOfVictories(int numberOfVictories) {
        victoriesCount = numberOfVictories;
    }

    @Override
    public int compareTo(ProductionRemoteControlCar other) {
        return Integer.compare(other.getNumberOfVictories(), this.victoriesCount);
    }
}
