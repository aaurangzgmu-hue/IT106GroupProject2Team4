/*
   IT-106 Group Project #2 Team 45 Members Alamzeb Aurangzeb, Emanuel Sosa, Husnain Azam, Abdurrahman Sahgir, Daman Sandhu
   This is the RideShareBuddyMasonCommuter Program
   The goal of this program is to help students find and join rides with available seats.
 */
import javax.swing.JOptionPane; 
import java.util.Arrays;  
   
    
public class RideShareBuddyMasonCommuter {

   static double[] miles;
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
   public static String[] DriverName(int numRides){
 
      String[] driverName = new String[numRides];
      int i = 0;
      
      while(i < driverName.length){
      for(i = 0; i < numRides; i++){
  
         driverName[i] = JOptionPane.showInputDialog("Please enter the driver's name for ride " + (i + 1) + ": ");
      
         if(driverName[i].equals("")){
            JOptionPane.showMessageDialog(null, "You must enter a driver name.");
            driverName[i] = JOptionPane.showInputDialog("Enter Name: ");
         }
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
   This is the route method made by Daman Sandu
   This method will determine the capacity of the cars.
  */
   public static int[] CarCapacity(int numRides) {
   
      int[] cap = new int[numRides];
   
      for (int i = 0; i < numRides; i++) {
         int randomnumber = (int)(Math.random() * 4) + 1;
         cap[i] = randomnumber;
      }
      return cap;
     
   }

  /*
   This is the CO2Saved method made by Alamzeb Aurangzeb
   This method will determine the amount of CO2 Saved.
  */
   public static double[] CO2Saved(int numRides, double[] cap) {
   
      double[] distance2 = new double[(int)numRides];
      
      miles = new double[(int)numRides];
      
      int i = 0;
         
      while(i < distance2.length){ 
      for (i = 0; i < numRides; i++) {
      
         String distance = JOptionPane.showInputDialog("Please enter the distance in miles for ride " + (i + 1) +".");
      
         double realDistance = Double.parseDouble(distance);
         
         while(realDistance <= 0){
         if(realDistance <= 0){
         JOptionPane.showMessageDialog(null, "Invalid distance. Please try again.");
         distance = JOptionPane.showInputDialog("Enter distance: ");
         realDistance = Double.parseDouble(distance);
         }
         }
      
         distance2[i] = realDistance;
      
      }
      for(i = 0; i < distance2.length; i++){
      miles[i] = distance2[i];
      }
      for(i = 0; i < numRides; i++) {
         distance2[i] = distance2[i] * 0.40;
      }
      for(i = 0; i < numRides; i++) {
         distance2[i] = distance2[i] * cap[i] - distance2[i];
      }
      }
   
      return distance2;
   }
   /*
   This is the openRides method made by Alamzeb Aurangzeb
   This method will showcase the amount of rides that still have space.
  */

   public static void openRides(int[][] passenger){
      
      for (int i = 0; i < passenger.length; i++) {
         for (int j = 0; j < passenger[i].length; j++) {
            if (passenger[i][j] == 0) {
               JOptionPane.showMessageDialog(null,"Ride " + (i + 1) + " is available");
               break;
            }
         }
      }
      
   }
   /*
   This is the joinRide method made by Alamzeb Aurangzeb
   This method will allow passengers to join the ride.
  */

   public static void joinRide(int[][] passenger){
      
      String option = JOptionPane.showInputDialog("Choose the ride you want to join(1-" + passenger.length + "):");
      int ride = Integer.parseInt(option) - 1;
      
      if(ride < 0 || ride > passenger.length){
         JOptionPane.showMessageDialog(null, "Invalid ride.");
         return;
      }
      
      for(int i = 0; i < passenger[ride].length; i++){
         if(passenger[ride][i] == 0){
            passenger[ride][i] = 1;
            return;
         }
      }
      JOptionPane.showMessageDialog(null, "Ride is fully occupied.");
      
   }
   /*
   This is the currentPassengers method made by Alamzeb Aurangzeb
   This method will display the current passengers for a ride.
  */
   public static void currentPassengers(int[][] passenger){
      int count = 0;
      String option = JOptionPane.showInputDialog("Choose the ride you want to see the capacity(1-" + passenger.length + "):");
      int ride = Integer.parseInt(option) - 1;
      
      if(ride < 0 || ride > passenger.length){
         JOptionPane.showMessageDialog(null, "Invalid ride.");
      }
      
      for(int i = 0; i < passenger[ride].length; i++){
         if(passenger[ride][i] == 1){
            count++;
         }
      }
       
      JOptionPane.showMessageDialog(null, "There are currently " + count + " passengers.");
   }
   /*
   This is the ecoAlerts method made by Alamzeb Aurangzeb
   This method will display the ride that saves the most co2.
  */
   public static void ecoAlerts(double [] distance2){
      double mostCO2saved = 0;
      int maxind = 0;
      for(int i = 0; i < distance2.length; i++){
         if(distance2[i] > mostCO2saved){
            mostCO2saved = distance2[i];
            maxind = i;
         }
      }
      JOptionPane.showMessageDialog(null,String.format("Ride#%d" + " currently saves about %.2f" + " Kilograms of CO2 from being emitted.", (maxind + 1), mostCO2saved));
   }
   /*
   This is the getMiles method made by Alamzeb Aurangzeb.
   This returns the distance it takes to get to the destination.
  */
   public static double[] getMiles(){
   return miles;
   }

   
   
  /*
   This is the main method that will run the program.
  */
   
   public static void main(String[] args) {
      
      int numberride = 0;
      int count = 0;
      int total = NumberOfRides();
      numberride = total;
      int loadedride = numberride;
      String[] drivename = DriverName(numberride);
      int[] capacity = CarCapacity(numberride);
      double[] Duocap = new double[capacity.length];
      for(int i = 0; i < capacity.length; i++){
         Duocap[i] = capacity[i];
      }
      int[][] passenger = new int[capacity.length][];
      
      for(int i = 0; i < capacity.length; i++) {
         passenger[i] = new int[capacity[i]];
      }
      String[] routes = route(numberride);
      double[] CO = CO2Saved(numberride,Duocap);
      double[] mile = getMiles();
      
      System.out.println("Active Rides: " + numberride);
      System.out.println("Driver name: " + Arrays.toString(drivename));
      System.out.println("Route: " + Arrays.toString(routes));
      System.out.println("Distance: " + Arrays.toString(mile));
      System.out.println("Car Capacity: " + Arrays.toString(capacity));
      System.out.println("CO2 saved: " + Arrays.toString(CO));
   
      while(true){
      String message = "Active Rides: " + loadedride + "\n\n";
   
      for (int i = 0; i < routes.length; i++) {
         message += String.format(
            "Ride %d\n" +
            "Driver's name: %s\n" +
            "Route: %s\n" +
            "Distance: %.2f Miles\n" +
            "Car capacity: %d Passenger\n" +
            "CO2 Saved: %.2f Pounds\n\n",
            i + 1, drivename[i], routes[i], mile[i], capacity[i], CO[i]);
      }
         String[] options = {"Add New Ride","Add Passenger", "View Available Rides", "View Current passengers", "View Most Eco Friendly Ride", "Exit"};
      
         int choice = JOptionPane.showOptionDialog(
            null,
            message,
            "RideShareBuddyMasonCommuter",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]
            );
             for (int i = 0; i < passenger.length; i++) {
               for (int j = 0; j < passenger[i].length; j++) {
                  if (passenger[i][j] == 1) {
                  count++;
                  }
                  if(count == passenger[i].length){
                  loadedride--;
                  count = 0;
                  }
            }
         }
      
         /*
         Used this button to create a brand new ride and add it to the preexisting array.
         */
         if (choice == 0) {
            int[] Newcapacity = CarCapacity(numberride + 1);
            String[] Newdrivename = new String[numberride + 1];
            double[] NewDuocap = new double[Newcapacity.length];
            int[][] Newpassenger = new int[Newcapacity.length][];
            String[] Newroutes = new String[numberride + 1];
            double[] NewCO = new double[numberride + 1];
            double[] Newmile = new double[numberride + 1];
            
            for(int i = 0; i < numberride; i++){
               Newcapacity[i] = capacity[i];
               Newdrivename[i] = drivename[i];
               NewDuocap[i] = Duocap[i];
               Newpassenger[i] = passenger[i];
               Newroutes[i] = routes[i];
               NewCO[i] = CO[i];
               Newmile[i] = mile[i];
               }
               Newdrivename[numberride] = JOptionPane.showInputDialog("Please enter the driver's name for ride " + (numberride + 1) + ": ");
               if(Newdrivename[numberride].equals("")){
               JOptionPane.showMessageDialog(null, "You must enter a driver name.");
               Newdrivename[numberride] = JOptionPane.showInputDialog("Enter Name: ");
               }
               Newroutes[numberride] = JOptionPane.showInputDialog(null, "Enter route for ride " + (numberride + 1) + ": ");
               if(Newroutes[numberride].equals("")){  
               JOptionPane.showMessageDialog(null, "Invalid route. Please try again.");
               Newroutes[numberride] = JOptionPane.showInputDialog("Enter route: ");
               }
               Newcapacity[numberride] = (int)(Math.random() * 4) + 1;
               String Newdistance =  JOptionPane.showInputDialog("Please enter the distance in miles for ride " + (numberride + 1) +".");
               Newmile[numberride] = Double.parseDouble(Newdistance);
               if(Newmile[numberride] <= 0){
               JOptionPane.showMessageDialog(null, "Invalid distance. Please try again.");
               Newdistance = JOptionPane.showInputDialog("Enter distance: ");
               Newmile[numberride] = Double.parseDouble(Newdistance);
               }
               NewDuocap[numberride] = Newcapacity[numberride];
               Newpassenger[numberride] = new int[Newcapacity[numberride]];
               NewCO[numberride] = Newmile[numberride] * 0.40;
               NewCO[numberride] = Newmile[numberride] * NewDuocap[numberride] - Newmile[numberride];
               
               drivename = Newdrivename;
               capacity = Newcapacity;
               Duocap = NewDuocap;
               passenger = Newpassenger;
               routes = Newroutes;
               CO = NewCO;
               mile = Newmile;
               
               numberride++;
               loadedride++;   
         }
         else if (choice == 1) {
            joinRide(passenger);
         }
         else if (choice == 2) {
            openRides(passenger);
         }
         else if (choice == 3) {
            currentPassengers(passenger);
         }
         else if (choice == 4) {
            ecoAlerts(CO);
         }
         else if (choice == 5) {
            System.exit(0);
         }
      }
        
   }
}
