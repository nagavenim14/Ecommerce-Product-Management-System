package Project;

import java.io.*;
import java.util.*;
import java.time.LocalDate;

// 1. BASE CLASS
class User {
    private String username;
    private String password;
    
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
    public String getUsername() {
    	return username;
    	}
    public String getPassword() {
    	return password; 
    	
    	}
}

// 2. PRODUCT CLASS
class Product {
    private int id;
    private String name;
    private double price;
    private int stock;
    
    public Product(int id, String name, double price, int stock) {
        this.id = id; 
        this.name = name; 
        this.price = price; 
        this.stock = stock;
    }
    public int getId() {
    	return id; 
    	}
    public String getName() {
    	return name; 
    	}
    public double getPrice() {
    	return price; 
    	}
    public int getStock() {
    	return stock; 
    	}
    public void setStock(int stock) {
    	this.stock = stock; 
    	}
    
    public String toString() {
        return id + " | " + name + " | Rs." + price + " | Stock: " + stock;
    }
}

// 3. CART CLASS
class Cart {
    private HashMap<Product, Integer> items = new HashMap<>(); // Product -> Quantity
    
    public void addProduct(Product p, int qty) {
        items.put(p, items.getOrDefault(p, 0) + qty);
    }
    public HashMap<Product, Integer> getItems() {
    	return items; 
    	}
    public void clearCart() {
    	items.clear(); 
    	}
    
    public double getTotal() {
        double total = 0;
        for(Map.Entry<Product, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }
}

// 4. ORDER CLASS
class Order {
    private int orderId;
    private String customerName;
    private HashMap<Product, Integer> products;
    private double totalAmount;
    private String date;
    
    public Order(int orderId, String customerName, HashMap<Product, Integer> products, double total) {
        this.orderId = orderId; 
        this.customerName = customerName; 
        this.products = products; 
        this.totalAmount = total;
        this.date = LocalDate.now().toString();
    }
    public String toString() {
        return "OrderID: " + orderId + " | Customer: " + customerName + " | Total: Rs." + totalAmount + " | Date: " + date;
    }
}

// 5. MAIN SYSTEM CLASS
public class EcommerceSystem {
    static ArrayList<Product> productList = new ArrayList<>();
    static ArrayList<User> customerList = new ArrayList<>();
    static ArrayList<Order> orderList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int orderCounter = 1001;
    
    public static void main(String[] args) {
        loadData(); // Load products from file
        productList.add(new Product(1, "Laptop", 55000, 10));
        productList.add(new Product(2, "Mobile", 25000, 20));
        productList.add(new Product(3, "Headphones", 2000, 50));
        
        while(true) {
            System.out.println("\n===== E-COMMERCE SYSTEM =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Register");
            System.out.println("3. Customer Login");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            
            switch(choice) {
                case 1: adminMenu(); 
                		break;
                case 2: registerCustomer(); 
                		break;
                case 3: customerLogin(); 
                		break;
                case 4: saveData(); 
                		System.exit(0);
                default: System.out.println("Invalid Choice");
            }
        }
    }
    
    // ADMIN FUNCTIONS
    static void adminMenu() {
        System.out.print("Enter Admin Username: admin ");
        System.out.print("Enter Password: admin ");
        while(true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Product 2. View Products 3. View Orders 4. Logout");
            int ch = sc.nextInt();
            if(ch == 1) {
            	addProduct();
            }
            else if(ch == 2) {
            	viewProducts();
            }
            else if(ch == 3) {
            	viewOrders();
            }
            else 
            	break;
        }
    }
    
    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Stock: ");
        int stock = sc.nextInt();
        productList.add(new Product(id, name, price, stock));
        System.out.println("Product Added!");
    }
    
    // CUSTOMER FUNCTIONS
    static void registerCustomer() {
        System.out.print("Enter Username: ");
        String u = sc.next();
        System.out.print("Enter Password: ");
        String p = sc.next();
        customerList.add(new User(u, p));
        System.out.println("Registration Successful!");
    }
    
    static void customerLogin() {
        System.out.print("Enter Username: ");
        String u = sc.next();
        System.out.print("Enter Password: ");
        String p = sc.next();
        
        for(User user : customerList) {
            if(user.getUsername().equals(u) && user.getPassword().equals(p)) {
                customerMenu(u);
                return;
            }
        }
        System.out.println("Invalid Login");
    }
    
    static void customerMenu(String username) {
        Cart cart = new Cart();
        while(true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. View Products 2. Add to Cart 3. View Cart 4. Place Order 5. View Orders 6. Logout");
            int ch = sc.nextInt();
            if(ch == 1) {
            	viewProducts();
            }
            else if(ch == 2) {
            	addToCart(cart);
            }
            else if(ch == 3) {
            	viewCart(cart);
            }
            else if(ch == 4) {
            	placeOrder(cart, username);
            }
            else if(ch == 5) {
            	viewCustomerOrders(username);
            }
            else
            	break;
        }
    }
    
    static void addToCart(Cart cart) {
        viewProducts();
        System.out.print("Enter Product ID to add: ");
        int id = sc.nextInt();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        for(Product p : productList) {
            if(p.getId() == id) {
                cart.addProduct(p, qty);
                System.out.println(p.getName() + " added to cart");
            }
        }
    }
    
    static void viewCart(Cart cart) {
        System.out.println("\n--- YOUR CART ---");
        for(Map.Entry<Product, Integer> entry : cart.getItems().entrySet()) {
            System.out.println(entry.getKey().getName() + " x " + entry.getValue());
        }
        System.out.println("Total: Rs." + cart.getTotal());
    }
    
    static void placeOrder(Cart cart, String username) {
        if(cart.getItems().isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }
        Order order = new Order(orderCounter++, username, cart.getItems(), cart.getTotal());
        orderList.add(order);
        cart.clearCart();
        System.out.println("Order Placed Successfully! Order ID: " + (orderCounter-1));
    }
    
    static void viewProducts() {
        System.out.println("\n--- PRODUCT LIST ---");
        for(Product p : productList) {
        	System.out.println(p);
        }
    }
    
    static void viewOrders() {
        System.out.println("\n--- ALL ORDERS ---");
        for(Order o : orderList) {
        	System.out.println(o);
        }
    }
    
    static void viewCustomerOrders(String username) {
        System.out.println("\n--- YOUR ORDERS ---");
        for(Order o : orderList) {
        	if(o.toString().contains(username)) {
        		System.out.println(o);
        	}
        }
    }
    
    // FILE I/O FOR DATA PERSISTENCE
    static void saveData() {
        try(FileWriter fw = new FileWriter("products.txt")) {
            for(Product p : productList) {
            	fw.write(p.getId()+","+p.getName()+","+p.getPrice()+","+p.getStock()+"\n");
            }
        } catch(Exception e) {
        	System.out.println(e); 
        	}
    }
    
    static void loadData() {
        try(BufferedReader br = new BufferedReader(new FileReader("products.txt"))) {
            String line;
            while((line = br.readLine())!= null) {
                String[] data = line.split(",");
                productList.add(new Product(Integer.parseInt(data[0]), data[1], Double.parseDouble(data[2]), Integer.parseInt(data[3])));
            }
        } catch(Exception e) { /* File not found first time */ }
    }
}
