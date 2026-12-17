class Solution {
    static class Car{
        int position;
        int speed;
    
        Car(int pos, int s){
        this.position = pos;
        this.speed = s;
    }
    }
    public int carFleet(int target, int[] position, int[] speed) {

        Car[] cars = new Car[position.length];

        for(int i = 0; i < position.length; i++){
                cars[i] = new Car(position[i], speed[i]);
        }

        Arrays.sort(cars,
            (a,b) -> Integer.compare(b.position, a.position)
        );
        double currentTime = 0;
        int fleet = 0;
        double previousFleetTime = 0;

        for(int i = 0; i < cars.length; i++){
            double arrivalTime = (double)(target - cars[i].position) /       cars[i].speed;
            if(arrivalTime > previousFleetTime ){
                fleet++;
                previousFleetTime = arrivalTime;
            }


        }
        return fleet;
        
    }

}
