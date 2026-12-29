import java.util.*; 
class UndergroundSystem {
    HashMap<Integer, Pair > checkInMap;
    HashMap<String, int[]> journeyMap;

    class Pair{
        String station ;
        int time;
        Pair(String station,int time) {
            this.station=station;
            this.time=time;
        }
    }   

    public UndergroundSystem() {
        checkInMap= new HashMap<>();
        journeyMap = new HashMap <>();
        
    }
    
    public void checkIn(int id, String stationName, int t) {
        checkInMap.put(id, new Pair(stationName, t));
        
    }
    
    public void checkOut(int id, String stationName, int t) {
        Pair p = checkInMap.get(id);
        String route = p.station + "->" + stationName;

        int travelTime = t - p.time;

        int[] data = journeyMap.getOrDefault(route, new int[2]);

        data[0] += travelTime;
        data[1]++;

        journeyMap.put(route, data);
    }
    
    public double getAverageTime(String startStation, String endStation) {
        String route = startStation + "->" + endStation;

        int[] data = journeyMap.get(route);

        return (double) data[0] / data[1];
        
    }
}

