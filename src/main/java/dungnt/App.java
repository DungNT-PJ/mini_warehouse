package dungnt;

import dungnt.DAO.CategoryDAO;
import dungnt.DAO.ProductDAO;
import dungnt.config.DbConnectionProvider;
import dungnt.entity.Category;
import dungnt.entity.Product;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class App {
    public static void main(String[] args) {
        ProductDAO pDAO = new ProductDAO(new DbConnectionProvider());
        List<Product> pList = pDAO.findAll();
        for(Product p : pList){
            System.out.println(p.toString());
        }
    }



}
