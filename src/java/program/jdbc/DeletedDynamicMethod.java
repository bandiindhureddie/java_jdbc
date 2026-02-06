package java.program.jdbc;


	import java.sql.Statement;
	import java.util.Scanner;
	import java.sql.DriverManager;
	import java.sql.SQLException;
	import java.sql.Connection; 

	public class DeletedDynamicMethod {
		static final String url = "jdbc:mysql://localhost:3306/Root";
		static final String username = "root";
		static final String password = "Root";
		public static void main(String[] args) {
			try(Connection connection = DriverManager.getConnection(url,username,password);
					Statement st = connection.createStatement()){
				Scanner scanner = new Scanner(System.in);
				System.out.println("Enter number of records that should be deleted based on employee id: ");
				int rec = scanner.nextInt();
				for(int i = 0; i<rec ; i++) {
					System.out.println("Enter original employee id");
					int emp_id = scanner.nextInt();
					String sqlQuery = "DELETE FROM employee WHERE emp_id ="+emp_id+";";
					int rowsAffected = st.executeUpdate(sqlQuery);
					if(rowsAffected != 0 ) {
						System.out.println("Deletion of Query "+i+1+" succesful");
					}
					else {
						System.out.println("Deletion of Query "+i+1+" unsuccesful");
					}
				}
				scanner.close();
			}catch(SQLException sqle) {
				sqle.printStackTrace();
			}
		}
	
	}
		

	