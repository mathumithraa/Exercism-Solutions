public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double production;
        double cars_produced = 221 * speed;
        if((speed >=5) && (speed<=8)){
            production = cars_produced *0.90;
        }else if((speed ==9)){
            production = cars_produced *0.80;
        }else if((speed ==10)){
            production = cars_produced *0.77;
        }else{
           production = cars_produced; 
        }
        return production;
    }

    public int workingItemsPerMinute(int speed) {
        double working_cars;
        double cars_produced_per_minute = (221.0/60)* speed;
        if((speed >=5) && (speed<=8)){
            working_cars = cars_produced_per_minute * 0.90;
        }else if((speed ==9)){
            working_cars = cars_produced_per_minute * 0.80;
        }else if((speed ==10)){
            working_cars = cars_produced_per_minute * 0.77;
        }else{
           working_cars = cars_produced_per_minute; 
        }
        return (int) working_cars;
    }
}
