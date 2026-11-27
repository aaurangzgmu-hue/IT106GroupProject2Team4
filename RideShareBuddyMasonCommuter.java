/*
   IT-106 Group Project #2 Team 45 Members Alamzeb Aurangzeb, Emanuel Sosa, Husnain Azam, Abdurrahman Sahgir, Daman Sandhu
   This is the RideShareBuddyMasonCommuter Program
   The goal of this program is to help students find and join rides with available seats.
 */
import javax.swing.JOptionPane; 
import java.util.Arrays;  
   
    
public class RideShareBuddyMasonCommuter {
   /*
   This is the NumberOfRides method made by Emanuel Sosa
   This method will determine the number of rides that are available.
  */
    public static int NumberOfRides(){
       
      int numRides = 0;
   
      while(true){
      String inputRides = JOptionPane.showInputDialog("Please enter the number of rides that are active.(Minimum of one ride)");
      numRides = Integer.parseInt(inputRides);
      if(numRides >= 1){
         break;
      }
      if(numRides <= 0){
         JOptionPane.showMessageDialog(null, "You must enter at least one ride.");
      }
      }
      return numRides;
      }
  /*
   This is the DriverName method made by Husnain Azam
   This method will determine the name of the driver.
  */
    public static String DriverName(String drivename){
      String driverName = "";

      while(driverName.equals("")){
      driverName = JOptionPane.showInputDialog("Please enter the driver's name for this ride.");

      if(driverName == null){ // user clicked Cancel
         driverName = "";
      }

      if(driverName.equals("")){
         JOptionPane.showMessageDialog(null, "You must enter a driver name.");
      }
   }
   return driverName;
   }
   /*
   This is the route method made by Abdurrahman Sahgir
   This method will determine the route the driver takes.
  */
   public static String[] route(int numRides) {

   String[] routes = new String[numRides];
   
   for (int i = 0; i < numRides; i++) {
      
      routes[i] = JOptionPane.showInputDialog(null, "Enter route for ride " + (i + 1) + ": ");
      
   while (routes[i].equals("")) {
      JOptionPane.showMessageDialog(null, "Invalid route. Please try again.");
      routes[i] = JOptionPane.showInputDialog("Enter route: ");
      }
     }
     
     return routes;
     
     }
  /*
   This is the CO2Saved method made by Alamzeb Aurangzeb
   This method will determine the amount of CO2 Saved.
  */
   public static double CO2Saved(double numRides) {
      
      double distance2 = 0;
   
      for (int i = 0; i < numRides; i++) {
   
      String distance = JOptionPane.showInputDialog("Please enter the distance in miles for ride " + (i + 1) +".");
      
      double realDistance = Double.parseDouble(distance);
      
      distance2 = distance2 + realDistance;
   
      }
   
      distance2 = distance2 * 0.88;
   
      return distance2;
   }
   
   
     
    
    public static void main(String[] args) {
      
      int numberride = 0;
      String drivename = "";
      int total = NumberOfRides();
      drivename = DriverName(drivename);
      numberride = total;
      String[] routes = route(numberride);
      double CO = CO2Saved(numberride);
      
      System.out.println("Active Rides: " + numberride);
      System.out.println("Driver name: " + drivename);
      System.out.println("Route: " + Arrays.toString(routes));
      System.out.println("CO2 saved: " + CO);
      JOptionPane.showMessageDialog(null,String.format("Active Rides: %d\n" + "Driver's name: %s\n" + "Route: %s\n" + "CO2 Saved: %.1f \n", numberride, drivename, Arrays.toString(routes), CO));
   }
}
