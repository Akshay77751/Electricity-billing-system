package electricity.billing.system;

import java.sql.*;

/**
 * Database connection.
 * Uses H2 embedded database (file based) - no MySQL / XAMPP install needed.
 * Data is stored in the folder "data" next to the project.
 * Tables are created automatically the first time the program runs.
 */
public class Conn {

    Connection c;
    Statement s;

    private static boolean ready = false;

    private static final String URL =
        "jdbc:h2:./data/ebs;NON_KEYWORDS=MONTH,DAYS,VALUE,YEAR;AUTO_SERVER=TRUE";

    Conn() {
        try {
            Class.forName("org.h2.Driver");
            c = DriverManager.getConnection(URL, "sa", "");
            s = c.createStatement();
            if (!ready) {
                createTables();
                ready = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createTables() throws SQLException {
        s.execute("create table if not exists login(meter_no varchar(30), username varchar(50), name varchar(100), password varchar(50), usertype varchar(20))");
        s.execute("create table if not exists customer(name varchar(100), meter_no varchar(30), address varchar(200), city varchar(50), state varchar(50), email varchar(100), phone varchar(20))");
        s.execute("create table if not exists meter_info(meter_no varchar(30), meter_location varchar(30), meter_type varchar(30), phase_code varchar(10), bill_type varchar(30), days varchar(10))");
        s.execute("create table if not exists tax(cost_per_unit varchar(10), meter_rent varchar(10), service_charge varchar(10), service_tax varchar(10), swacch_bharat_cess varchar(10), fixed_tax varchar(10))");
        s.execute("create table if not exists bill(meter_no varchar(30), month varchar(20), units varchar(10), totalbill varchar(20), status varchar(20))");

        // default tax row
        ResultSet rs = s.executeQuery("select count(*) from tax");
        rs.next();
        if (rs.getInt(1) == 0) {
            s.executeUpdate("insert into tax values('9','47','22','57','6','18')");
        }
        // default admin
        rs = s.executeQuery("select count(*) from login where usertype = 'Admin'");
        rs.next();
        if (rs.getInt(1) == 0) {
            s.executeUpdate("insert into login values('0000', 'admin', 'Administrator', 'admin123', 'Admin')");
        }
        // sample customer for demo
        rs = s.executeQuery("select count(*) from customer");
        rs.next();
        if (rs.getInt(1) == 0) {
            s.executeUpdate("insert into customer values('Rahul Sharma','1001','Lanka Road','Varanasi','Uttar Pradesh','rahul@gmail.com','9876543210')");
            s.executeUpdate("insert into login values('1001','rahul','Rahul Sharma','rahul123','Customer')");
            s.executeUpdate("insert into meter_info values('1001','Outside','Electric Meter','011','Postpaid','30')");
            s.executeUpdate("insert into bill values('1001','January','150','1966','Not Paid')");
        }
    }
}
