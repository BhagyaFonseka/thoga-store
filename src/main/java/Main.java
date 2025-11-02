import db.DBConnection;
import model.Customer;
import model.Item;
import model.Order;

import java.sql.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Starter.main(args);
//        try {
//
//
//            PreparedStatement preparedStatement1 = connection.prepareStatement("SELECT * FROM item");
//            ResultSet resultSet1 = preparedStatement1.executeQuery();
//
//            ArrayList<Item> itemArrayList = new ArrayList<>();
//            while (resultSet1.next()){
//                itemArrayList.add(new Item(resultSet1.getString(1), resultSet1.getString(2), resultSet1.getDouble(3), resultSet1.getInt(4) ));
//            }
//            System.out.println(itemArrayList);
//
//            ArrayList<Order> orderArrayList = new ArrayList<>();
//            PreparedStatement preparedStatement2 = connection.prepareStatement("SELECT * FROM orders");
//            ResultSet resultSet2 = preparedStatement2.executeQuery();
//
//            while (resultSet2.next()){
//                orderArrayList.add(new Order(resultSet2.getString(1), resultSet2.getDate(2), resultSet2.getString(3)));
//            }
//            System.out.println(orderArrayList);
//
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }

    }
}