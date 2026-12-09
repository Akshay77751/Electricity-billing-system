package net.proteanit.sql;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Vector;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

/** Replacement for rs2xml.jar - converts a ResultSet into a JTable model. */
public class DbUtils {
    public static TableModel resultSetToTableModel(ResultSet rs) {
        try {
            ResultSetMetaData md = rs.getMetaData();
            int cols = md.getColumnCount();
            Vector<String> names = new Vector<String>();
            for (int i = 1; i <= cols; i++) {
                names.add(md.getColumnLabel(i));
            }
            Vector<Vector<Object>> rows = new Vector<Vector<Object>>();
            while (rs.next()) {
                Vector<Object> row = new Vector<Object>();
                for (int i = 1; i <= cols; i++) {
                    row.add(rs.getObject(i));
                }
                rows.add(row);
            }
            return new DefaultTableModel(rows, names);
        } catch (Exception e) {
            e.printStackTrace();
            return new DefaultTableModel();
        }
    }
}
