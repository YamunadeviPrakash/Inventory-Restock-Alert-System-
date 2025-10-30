import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// ============================================
// Product Class - Represents individual inventory item
// ============================================
class Product {
    private String productID;
    private String productName;
    private int quantity;
    private int reorderLevel;

    // Constructor
    public Product(String productID, String productName, int quantity, int reorderLevel) {
        this.productID = productID;
        this.productName = productName;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
    }

    // Getters
    public String getProductID() {
        return productID;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    // Setters
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    // Check if product needs restocking
    public boolean needsRestock() {
        return quantity <= reorderLevel;
    }

    @Override
    public String toString() {
        return "Product{" +
                "ID='" + productID + '\'' +
                ", Name='" + productName + '\'' +
                ", Qty=" + quantity +
                ", Reorder=" + reorderLevel +
                '}';
    }
}

// ============================================
// InventoryManager Class - Manages all inventory operations
// ============================================
class InventoryManager {
    private ArrayList<Product> products;

    // Constructor
    public InventoryManager() {
        products = new ArrayList<>();
        loadSampleData();
    }

    // Load sample products at startup
    private void loadSampleData() {
        products.add(new Product("P001", "Laptop", 15, 10));
        products.add(new Product("P002", "Mouse", 5, 20));
        products.add(new Product("P003", "Keyboard", 8, 15));
        products.add(new Product("P004", "Monitor", 3, 5));
        products.add(new Product("P005", "USB Cable", 50, 30));
        products.add(new Product("P006", "Headphones", 2, 10));
    }

    // Add a new product
    public boolean addProduct(Product product) {
        // Check if product ID already exists
        for (Product p : products) {
            if (p.getProductID().equalsIgnoreCase(product.getProductID())) {
                return false; // Duplicate ID
            }
        }
        products.add(product);
        return true;
    }

    // Get all products
    public ArrayList<Product> getAllProducts() {
        return products;
    }

    // Find product by ID
    public Product findProductByID(String productID) {
        for (Product p : products) {
            if (p.getProductID().equalsIgnoreCase(productID)) {
                return p;
            }
        }
        return null;
    }

    // Update stock quantity for a product
    public boolean updateStock(String productID, int newQuantity) {
        Product product = findProductByID(productID);
        if (product != null) {
            product.setQuantity(newQuantity);
            return true;
        }
        return false;
    }

    // Get list of low stock products
    public ArrayList<Product> getLowStockProducts() {
        ArrayList<Product> lowStock = new ArrayList<>();
        for (Product p : products) {
            if (p.needsRestock()) {
                lowStock.add(p);
            }
        }
        return lowStock;
    }
}

// ============================================
// InventoryApp Class - Main GUI Application
// ============================================
public class InventoryApp extends JFrame {
    private InventoryManager inventoryManager;
    private JTable inventoryTable;
    private DefaultTableModel tableModel;
    
    // Input fields
    private JTextField txtProductID;
    private JTextField txtProductName;
    private JTextField txtQuantity;
    private JTextField txtReorderLevel;
    
    // Buttons
    private JButton btnAddProduct;
    private JButton btnUpdateStock;
    private JButton btnLowStockAlert;
    private JButton btnExit;

    // Constructor - Initialize the GUI
    public InventoryApp() {
        inventoryManager = new InventoryManager();
        initializeGUI();
        loadTableData();
    }

    // Initialize GUI Components
    private void initializeGUI() {
        // Frame settings
        setTitle("Inventory Restock Alert System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Create main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ===== TOP PANEL - Title =====
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(51, 102, 153));
        JLabel titleLabel = new JLabel("📦 INVENTORY MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        mainPanel.add(titlePanel, BorderLayout.NORTH);

        // ===== CENTER PANEL - Inventory Table =====
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Current Inventory"));

        // Table setup
        String[] columns = {"Product ID", "Product Name", "Quantity", "Reorder Level", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        inventoryTable = new JTable(tableModel);
        inventoryTable.setRowHeight(25);
        inventoryTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        inventoryTable.setFont(new Font("Arial", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(inventoryTable);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ===== BOTTOM PANEL - Input Form and Buttons =====
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        // Input Form Panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add/Update Product"));

        // Labels and Text Fields
        inputPanel.add(new JLabel("Product ID:"));
        txtProductID = new JTextField();
        inputPanel.add(txtProductID);

        inputPanel.add(new JLabel("Product Name:"));
        txtProductName = new JTextField();
        inputPanel.add(txtProductName);

        inputPanel.add(new JLabel("Quantity:"));
        txtQuantity = new JTextField();
        inputPanel.add(txtQuantity);

        inputPanel.add(new JLabel("Reorder Level:"));
        txtReorderLevel = new JTextField();
        inputPanel.add(txtReorderLevel);

        bottomPanel.add(inputPanel, BorderLayout.NORTH);

        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        btnAddProduct = new JButton("➕ Add Product");
        btnAddProduct.setBackground(new Color(76, 175, 80));
        btnAddProduct.setForeground(Color.BLACK);
        btnAddProduct.setFocusPainted(false);
        btnAddProduct.setFont(new Font("Arial", Font.BOLD, 12));
        
        btnUpdateStock = new JButton("🔄 Update Stock");
        btnUpdateStock.setBackground(new Color(33, 150, 243));
        btnUpdateStock.setForeground(Color.BLACK);
        btnUpdateStock.setFocusPainted(false);
        btnUpdateStock.setFont(new Font("Arial", Font.BOLD, 12));
        
        btnLowStockAlert = new JButton("⚠️ Low Stock Alert");
        btnLowStockAlert.setBackground(new Color(255, 152, 0));
        btnLowStockAlert.setForeground(Color.BLACK);
        btnLowStockAlert.setFocusPainted(false);
        btnLowStockAlert.setFont(new Font("Arial", Font.BOLD, 12));
        
        btnExit = new JButton("❌ Exit");
        btnExit.setBackground(new Color(244, 67, 54));
        btnExit.setForeground(Color.BLACK);
        btnExit.setFocusPainted(false);
        btnExit.setFont(new Font("Arial", Font.BOLD, 12));

        buttonPanel.add(btnAddProduct);
        buttonPanel.add(btnUpdateStock);
        buttonPanel.add(btnLowStockAlert);
        buttonPanel.add(btnExit);

        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Add Action Listeners
        setupEventHandlers();
    }

    // Setup event handlers for all buttons
    private void setupEventHandlers() {
        // Add Product Button
        btnAddProduct.addActionListener(e -> addProduct());

        // Update Stock Button
        btnUpdateStock.addActionListener(e -> updateStock());

        // Low Stock Alert Button
        btnLowStockAlert.addActionListener(e -> showLowStockAlert());

        // Exit Button
        btnExit.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit Confirmation",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    // Load all products into table
    private void loadTableData() {
        tableModel.setRowCount(0); // Clear existing rows
        
        for (Product product : inventoryManager.getAllProducts()) {
            String status = product.needsRestock() ? "⚠️ LOW STOCK" : "✅ OK";
            Object[] row = {
                product.getProductID(),
                product.getProductName(),
                product.getQuantity(),
                product.getReorderLevel(),
                status
            };
            tableModel.addRow(row);
            
            // Highlight low stock rows
            if (product.needsRestock()) {
                int rowIndex = tableModel.getRowCount() - 1;
                // Note: Row highlighting in Swing requires custom renderer
                // For simplicity, we're using status text indicator
            }
        }
    }

    // Add new product
    private void addProduct() {
        try {
            // Validate inputs
            String productID = txtProductID.getText().trim();
            String productName = txtProductName.getText().trim();
            String quantityStr = txtQuantity.getText().trim();
            String reorderStr = txtReorderLevel.getText().trim();

            // Check for empty fields
            if (productID.isEmpty() || productName.isEmpty() || 
                quantityStr.isEmpty() || reorderStr.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "All fields are required!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Parse numeric values
            int quantity = Integer.parseInt(quantityStr);
            int reorderLevel = Integer.parseInt(reorderStr);

            // Validate positive values
            if (quantity < 0 || reorderLevel < 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Quantity and Reorder Level must be non-negative!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // Create and add product
            Product newProduct = new Product(productID, productName, quantity, reorderLevel);
            boolean success = inventoryManager.addProduct(newProduct);

            if (success) {
                loadTableData(); // Refresh table
                clearInputFields();
                JOptionPane.showMessageDialog(
                    this,
                    "Product added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Product ID already exists!",
                    "Duplicate Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Quantity and Reorder Level must be valid numbers!",
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Update stock for existing product
    private void updateStock() {
        String productID = JOptionPane.showInputDialog(
            this,
            "Enter Product ID to update:",
            "Update Stock",
            JOptionPane.QUESTION_MESSAGE
        );

        if (productID == null || productID.trim().isEmpty()) {
            return; // User cancelled
        }

        Product product = inventoryManager.findProductByID(productID.trim());
        
        if (product == null) {
            JOptionPane.showMessageDialog(
                this,
                "Product ID not found!",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String newQuantityStr = JOptionPane.showInputDialog(
            this,
            "Current Quantity: " + product.getQuantity() + "\nEnter new quantity:",
            "Update Stock",
            JOptionPane.QUESTION_MESSAGE
        );

        if (newQuantityStr == null || newQuantityStr.trim().isEmpty()) {
            return; // User cancelled
        }

        try {
            int newQuantity = Integer.parseInt(newQuantityStr.trim());
            
            if (newQuantity < 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Quantity cannot be negative!",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            inventoryManager.updateStock(productID.trim(), newQuantity);
            loadTableData(); // Refresh table
            
            JOptionPane.showMessageDialog(
                this,
                "Stock updated successfully!\nProduct: " + product.getProductName() +
                "\nNew Quantity: " + newQuantity,
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid number!",
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Show low stock alert
    private void showLowStockAlert() {
        ArrayList<Product> lowStockProducts = inventoryManager.getLowStockProducts();

        if (lowStockProducts.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "✅ All products are well-stocked!\nNo restocking needed.",
                "Stock Status",
                JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        // Build alert message
        StringBuilder message = new StringBuilder();
        message.append("⚠️ RESTOCK ALERT ⚠️\n\n");
        message.append("The following products need restocking:\n\n");

        for (Product p : lowStockProducts) {
            message.append(String.format(
                "• %s (%s)\n  Current: %d | Reorder: %d | Need: %d units\n\n",
                p.getProductName(),
                p.getProductID(),
                p.getQuantity(),
                p.getReorderLevel(),
                p.getReorderLevel() - p.getQuantity() + 10 // Suggest reorder amount
            ));
        }

        // Show alert in scrollable dialog
        JTextArea textArea = new JTextArea(message.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(450, 300));

        JOptionPane.showMessageDialog(
            this,
            scrollPane,
            "Low Stock Alert - " + lowStockProducts.size() + " Product(s)",
            JOptionPane.WARNING_MESSAGE
        );
    }

    // Clear all input fields
    private void clearInputFields() {
        txtProductID.setText("");
        txtProductName.setText("");
        txtQuantity.setText("");
        txtReorderLevel.setText("");
        txtProductID.requestFocus();
    }

    // Main method - Application entry point
    public static void main(String[] args) {
        // Use Swing's event dispatch thread for thread safety
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel for better appearance
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Create and display the application
            InventoryApp app = new InventoryApp();
            app.setVisible(true);
        });
    }
}