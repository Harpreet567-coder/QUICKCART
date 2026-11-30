
package quickkart.service;
//h
// Import InventoryDAO to communicate with the database
import quickkart.dao.InventoryDAO;

// Import custom exception for inventory errors
import quickkart.exception.InventoryException;

// Import InventoryBin model class
import quickkart.model.InventoryBin;

// Import SQLException to handle database errors
import java.sql.SQLException;

// Import utility classes like List and ArrayList
import java.util.*;

// InventoryService implements the Searchable interface
// It provides searching functionality for InventoryBin objects
public class InventoryService implements Searchable<InventoryBin> {

    // Create an object of InventoryDAO to access database methods
    private InventoryDAO dao = new InventoryDAO();

    // Create a 2D array with 5 rows and 5 columns
    // It represents 5 aisles and 5 bin positions
    private final int[][] stockGrid = new int[5][5];

    // Constructor: initializes every position of the stock grid to 0
    public InventoryService() {
        for(int r = 0; r < 5; r++)
            for(int c = 0; c < 5; c++)
                stockGrid[r][c] = 0;
    }

    // Set the quantity of a particular aisle and bin
    // synchronized helps control access when multiple threads use this object
    public synchronized void setGridQuantity(
        int aisle, int bin, int quantity
    ) throws InventoryException {

        // Check that aisle and bin are between 1 and 5
        // Also check that quantity is not negative
        if(aisle < 1 || aisle > 5 || bin < 1 || bin > 5 || quantity < 0)
            throw new InventoryException(
                "Aisle/bin must be 1-5 and quantity cannot be negative."
            );

        // Store quantity in the 2D array
        // Subtract 1 because Java array indexing starts from 0
        stockGrid[aisle - 1][bin - 1] = quantity;
    }

    // Get the quantity stored at a particular aisle and bin
    public synchronized int getGridQuantity(
        int aisle, int bin
    ) throws InventoryException {

        // Validate aisle and bin numbers
        if(aisle < 1 || aisle > 5 || bin < 1 || bin > 5)
            throw new InventoryException(
                "Aisle/bin must be between 1 and 5."
            );

        // Return the quantity from the 2D array
        return stockGrid[aisle - 1][bin - 1];
    }

    // Get all inventory bins from the database
    // Calls findAll() method of InventoryDAO
    public List<InventoryBin> allBins() throws SQLException {
        return dao.findAll();
    }

    // Update the quantity of a particular bin in the database
    public void updateBin(
        int aisle, int bin, int quantity
    ) throws SQLException, InventoryException {

        // Do not allow negative stock quantity
        if(quantity < 0)
            throw new InventoryException("Quantity cannot be negative.");

        // Call DAO method to update quantity in the database
        dao.updateQuantity(aisle, bin, quantity);
    }

    // Implement searchById() from the Searchable interface
    // Search for a bin using its product ID
    @Override
    public InventoryBin searchById(int productId) {

        try {
            // Get all bins and check each bin one by one
            for(InventoryBin b : dao.findAll())

                // If product ID matches, return that bin
                if(b.getProductId() == productId)
                    return b;

        } catch(SQLException e) {

            // If a database error occurs, return null
            return null;
        }

        // Return null if no matching product is found
        return null;
    }
}
