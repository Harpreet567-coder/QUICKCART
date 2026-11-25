package quickkart.service;
import quickkart.dao.InventoryDAO;
import quickkart.exception.InventoryException;
import quickkart.model.InventoryBin;
import java.sql.SQLException;
import java.util.*;
public class InventoryService implements Searchable<InventoryBin> {
    private InventoryDAO dao=new InventoryDAO();
    private final int[][] stockGrid=new int[5][5];
    public InventoryService(){ for(int r=0;r<5;r++) for(int c=0;c<5;c++) stockGrid[r][c]=0; }
    public synchronized void setGridQuantity(int aisle,int bin,int quantity) throws InventoryException {
        if(aisle<1||aisle>5||bin<1||bin>5||quantity<0) throw new InventoryException("Aisle/bin must be 1-5 and quantity cannot be negative.");
        stockGrid[aisle-1][bin-1]=quantity;
    }
    public synchronized int getGridQuantity(int aisle,int bin) throws InventoryException {
        if(aisle<1||aisle>5||bin<1||bin>5) throw new InventoryException("Aisle/bin must be between 1 and 5.");
        return stockGrid[aisle-1][bin-1];
    }
    public List<InventoryBin> allBins() throws SQLException { return dao.findAll(); }
    public void updateBin(int aisle,int bin,int quantity) throws SQLException,InventoryException {
        if(quantity<0) throw new InventoryException("Quantity cannot be negative.");
        dao.updateQuantity(aisle,bin,quantity);
    }
    @Override public InventoryBin searchById(int productId) {
        try { for(InventoryBin b:dao.findAll()) if(b.getProductId()==productId) return b; }
        catch(SQLException e){ return null; }
        return null;
    }
}
