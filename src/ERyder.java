public class ERyder {
    private String bikeID;
    private int batteryLevel;
    private boolean isAvailable;
    private double kmDriven;

   public ERyder(){

   }
   public ERyder(String bikeID,int batteryLevel,boolean isAvailable,double kmDriven){
       this.bikeID=bikeID;
       this.batteryLevel=batteryLevel;
       this.isAvailable=isAvailable;
       this.kmDriven=kmDriven;
   }
   public void ride(){
       if(batteryLevel>0&&batteryLevel<=100&&isAvailable){
           System.out.println("The bike is available.");
       }else{
           System.out.println("The bike is not available");
       }
   }
   public void printBikeDetails(){
       System.out.println("bikeID: "+bikeID);
       System.out.println("batteryLevel: "+batteryLevel+"%");
       System.out.println("isAvailable: "+isAvailable);
       System.out.println("kmDriven: "+kmDriven+"km");
    }


    public String getBikeID() {
        return bikeID;
    }

    public void setBikeID(String bikeID) {
        this.bikeID = bikeID;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel) {
       if(batteryLevel>=0&&batteryLevel<=100) {
           this.batteryLevel = batteryLevel;
       }else{
           System.out.println("Error");
       }
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
       this.isAvailable = available;
    }

    public double getKmDriven() {
        return kmDriven;
    }

    public void setKmDriven(double kmDriven) {
        this.kmDriven = kmDriven;
    }

    public static void main(String[] args ){
        ERyder eryder1=new ERyder("001",60,true,126.8);
        eryder1.ride();
        eryder1.printBikeDetails();
        ERyder eryder2=new ERyder();
        eryder2.setBikeID("002");
        eryder2.setBatteryLevel(25);
        eryder2.setAvailable(false);
        eryder2.setKmDriven(12.3);
        eryder2.printBikeDetails();


    }
}
