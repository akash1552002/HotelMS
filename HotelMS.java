import java.util.*;
import java .sql.*;
public class HotelMS {
    private static final String url="jdbc:mysql://localhost:3306/hotel";
    private static final String user="root";
    private static final String password="root123";
//    String query="";
    public static void main(String[] args)  throws InterruptedException{

        try{
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Connected to database successfully");

        }
        catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }

        try{
            Connection con=DriverManager.getConnection(url,user,password);
            Statement stat=con.createStatement();
            while(true){
                System.out.println("Hotel Management System");
                Scanner sc=new Scanner(System.in);
                System.out.println("1. Reserve a room");
                System.out.println("2. Check out View Reservation");
                System.out.println("3. Set Room Number");
                System.out.println("4. Update Reservation");
                System.out.println("5. Delete rservation");
                System.out.println("0. Exit");
                System.out.println("Enter your choice");
                int choice=sc.nextInt();
                switch(choice){
                    case 1:
                        reserveRoom(con,sc,stat);
                        break;
                        case 2:
                            viewReservation(con,stat);
                            break;
                        case 3:
                            getRoonNumber(con,sc,stat);
                            break;
                        case 4:
                            updateReservation(con,sc,stat);
                            break;
                        case 5:
                            deleteReservation(con,sc,stat);
                            break;
                        case 0:
                            exit();
                            sc.close();
                            return;
                            
                    default:
                        System.out.println("Invalid choice");
                }
            }


        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
        catch (InterruptedException e){
            throw new RuntimeException();
        }

    }

    private static void exit()throws InterruptedException{
        System.out.print("Exiting Hotel Management System");
        int i=5;
        while(i!=0){
            System.out.print(".");
            Thread.sleep(450);
            i--;
        }
        System.out.println();
        System.out.println("Goodbye!");

    }

    private static void deleteReservation(Connection con, Scanner sc,Statement stat) {
        System.out.println("Reservation ID");
        int id=sc.nextInt();
        if(!reservationExits(con,id,stat)){
            System.out.println("Invalid ID");
            return;
        }
        String query="DELETE FROM reservation WHERE r_id="+id;
        try{
            int row=stat.executeUpdate(query);
            if(row>0){
                System.out.println("Reservation has been deleted successfully");

            }
            else{
                System.out.println("Reservation has NOT been deleted successfully");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    private static void updateReservation(Connection con, Scanner sc,Statement stat) {
        System.out.println("enter reservation Id");
        int reservationId=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter new guest Name: ");
        String guestName=sc.nextLine();
        System.out.println("Enter new Room Number: ");
        int roomNumber=sc.nextInt();
        System.out.println("Enter new Conatct number: ");
        String conatctNumber=sc.next();

        String query="update reservation set guest_name='"+guestName+"',room_number='"+roomNumber+"',contact_number='"+conatctNumber+"' where r_id='"+reservationId+"'";
        try{
            int row=stat.executeUpdate(query);
            if(row>0){
                System.out.println("Reservation updated successfully");
            }
            else {
                System.out.println("Reservation update failed");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    private static void getRoonNumber(Connection con, Scanner sc,Statement stat) {
        System.out.println("Enter Reservation Id");
        int reservationId=sc.nextInt();
        if(!reservationExits(con,reservationId,stat)){
            System.out.println("Reservation failed");
            return;
        }
        System.out.println("Enter Gust Name");
        String guestName=sc.next();
        String query = "SELECT room_number FROM reservation WHERE r_id='" + reservationId + "' AND guest_name='" + guestName + "'";
        try{
            ResultSet row=stat.executeQuery(query);
            if(row.next()){
                int roomNumber=row.getInt("room_number");
                System.out.println("Room Number for Reservation: "+reservationId+"and GuestName: "+ guestName+" is "+roomNumber);
            }
            else {
                System.out.println("Room Number not found");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    private static void viewReservation(Connection con,Statement stat) {
        String query="Select * from reservation";
        try{
            ResultSet rs=stat.executeQuery(query);
            System.out.println("Current Reservation ");
            while(rs.next()){
                System.out.println("****************");

                System.out.println("Reservation Id: "+rs.getInt(1));
                System.out.println("Guest Name: "+rs.getString(2));
                System.out.println("Room Number: "+rs.getInt(3));
                System.out.println("Conatct Number: "+rs.getString(4));
                System.out.println("Date: "+rs.getTime(5).toString());
                System.out.println("****************");

            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    private static void reserveRoom(Connection con, Scanner sc,Statement stat) {
        System.out.println("Enter guest Name: ");
        String guestName=sc.next();
        System.out.println("Enter Room Number: ");
        int roomNumber=sc.nextInt();
        System.out.println("Enter Contact Number: ");
        String contactNumber=sc.next();
        String query = "INSERT INTO reservation(guest_name, room_number, contact_number) " +
                "VALUES ('" + guestName + "', " + roomNumber + ", '" + contactNumber + "')";
        try{

            int row=stat.executeUpdate(query);
            if(row>0){
                System.out.println("Room Number "+roomNumber+" has been reserved successfully");

            }else {
                System.out.println("Room Number "+roomNumber+" has been not reserved successfully");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    private static boolean reservationExits(Connection con,int reservationId,Statement stat) {
        try{
            String query="Select r_id from reservation  where r_id='"+reservationId+"'";
            ResultSet rs=stat.executeQuery(query);
            return  rs.next();

        }catch(Exception e){
            System.out.println(e.getMessage());
            return false;
        }
    }
}