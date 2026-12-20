import java.io.*;

class vehicle {

public static String shopname = "Deen Shop";
public static int count = 0;

int vehicleid;
String vehiclename;

public vehicle(int id, String name) {
vehicleid = id;
vehiclename = name;
count++;
}

public static void displaycount() {
System.out.println(shopname);
System.out.println(count);
}
	
public void displaydetails() {
System.out.println(vehicleid);
System.out.println(vehiclename);
}
}

class vehiclemanagement {
public static void main(String[] args) {
vehicle s1 = new vehicle(001, "BMW");
vehicle s2 = new vehicle(002, "Duke-200");
vehicle s3 = new vehicle(003, "MT-15");

s1.displaydetails();
s2.displaydetails();
s3.displaydetails();

vehicle.displaycount();
}
}