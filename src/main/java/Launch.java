import java.util.List;
import java.util.Scanner;

import com.tap.daoimpl.UserDAOImpl;
import com.tap.model.User;
public class Launch {
	public static void main(String[]args) {
		     Scanner sc=new Scanner(System.in);
		     System.out.print("enter the id");
		     int id=sc.nextInt();
		    
//		     System.out.println("enter the username");
//		     String name=sc.nextLine();
//		     System.out.println("enter the password");
//		     String password=sc.nextLine();
//		     System.out.println("enter the email");
//		     String email=sc.nextLine();
//		     System.out.println("enter the address");
//		     String address=sc.nextLine();
//		     System.out.println("enter the phonenumber");
//		     String phonenumber=sc.nextLine();
//		     System.out.println("enter the role");
//		     String role=sc.nextLine();
//		     User user=new User(name,password,email,address,phonenumber,role);
		     
		     UserDAOImpl userdaoimpl=new UserDAOImpl();
//		     int res=userdaoimpl.addUser(user);
//		     User user=userdaoimpl.getUser(id);
//		     System.out.println(user);
//		     user.setEmail("king@gmail.com");
//		     user.setPassword("5678");
//		     userdaoimpl.updateUser(user);
//		     User user1=userdaoimpl.getUser(id);
//		     System.out.println(user1);
//		     List<User> list=userdaoimpl.getAllUser();
//		     System.out.println(list);
		     userdaoimpl.deleteUser(id);
		     
		     
		     
		     
	}

}
