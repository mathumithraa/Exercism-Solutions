
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
      int[] lastWeek = {0,2,5,3,7,8,4};
      return lastWeek;
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length -1];
    }

    public void incrementTodaysCount() {
        int todaysCountIncrement = getToday() + 1;
        birdsPerDay[birdsPerDay.length - 1] = todaysCountIncrement;
    }

    public boolean hasDayWithoutBirds() {
        for(int birdsCount : birdsPerDay){
            if(birdsCount == 0){
                return true;
            }
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int count = 0;
        if(numberOfDays > 7){
            numberOfDays = 7;
        }
        for(int i=0; i< numberOfDays;i++){
            count = birdsPerDay[i] + count;
        }
        return count;
    }

    public int getBusyDays() {
        int count = 0;
        for(int birdsCount : birdsPerDay){
            if(birdsCount >= 5){
                count = count +1;
            }
        }
        return count;
    }
}
