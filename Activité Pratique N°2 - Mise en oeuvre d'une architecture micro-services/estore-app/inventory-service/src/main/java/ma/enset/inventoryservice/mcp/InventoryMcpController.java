package ma.enset.inventoryservice.mcp;

import ma.enset.inventoryservice.entities.Product;
import ma.enset.inventoryservice.service.ProductServiceInterface;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InventoryMcpController {

    private ProductServiceInterface productServiceInterface;

    public InventoryMcpController(ProductServiceInterface productServiceInterface){
        this.productServiceInterface = productServiceInterface;
    }

    @McpTool(description = "List all the products")
    public List<Product> getProducts(){
        return productServiceInterface.getProducts();
    }

    @McpTool(description = "Get a product using its id")
    public Product getProduct(@McpToolParam(description = "This is the id of the product you want") Long id){
        return productServiceInterface.getProduct(id);
    }

    @McpTool(description = "Add a new product")
    public Product addProduct(@McpToolParam(description = "This is the name of the new product") String name,
                              @McpToolParam(description = "This is the price of the new product") Double price,
                              @McpToolParam(description = "This is the quantity of the new product") Integer quantity){
        Product product = new Product(null, name, price, quantity);
        return productServiceInterface.addProduct(product);
    }

    @McpTool(description = "Update the product using its id")
    public Product updateProduct(@McpToolParam(description = "This is the id of the product to update") Long id,
                                 @McpToolParam(description = "This is the new name to be assigned to the product",
                                 required = false) String name,
                                 @McpToolParam(description = "This is the new price to be assigned to the product",
                                 required = false) Double price,
                                 @McpToolParam(description = "This is the new quantity to be assigned to the product",
                                         required = false) Integer quantity){
        Product product = new Product(null, name,price, quantity);
        return productServiceInterface.updateProduct(id, product);
    }

    @McpTool(description = "Deletes the product associated with the id")
    public void deleteProduct(@McpToolParam(description = "This is the id of the product to delete") Long id){
        productServiceInterface.deleteProduct(id);
    }
}
