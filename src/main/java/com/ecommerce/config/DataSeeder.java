package com.ecommerce.config;

import com.ecommerce.entity.Category;
import com.ecommerce.entity.ERole;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.Role;
import com.ecommerce.entity.User;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.RoleRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Seed Roles
        if (roleRepository.count() == 0) {
            roleRepository.save(new Role(null, ERole.ROLE_USER));
            roleRepository.save(new Role(null, ERole.ROLE_ADMIN));
            System.out.println("Roles seeded.");
        }

        // Seed Admin User
        if (!userRepository.existsByEmail("admin@eshop.com")) {
            User admin = new User("System Admin", "admin@eshop.com", passwordEncoder.encode("admin123"));
            Set<Role> roles = new HashSet<>();
            Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN).orElseThrow();
            Role userRole = roleRepository.findByName(ERole.ROLE_USER).orElseThrow();
            roles.add(adminRole);
            roles.add(userRole);
            admin.setRoles(roles);
            userRepository.save(admin);
            System.out.println("Admin user seeded: admin@eshop.com / admin123");
        }

        // Seed Categories and Products
        if (categoryRepository.count() == 0 && productRepository.count() == 0) {
            Category electronics = new Category(null, "Tech & Gadgets", "Premium electronic devices and accessories.");
            Category apparel = new Category(null, "Fashion & Apparel", "Trendy clothing for everyday wear.");
            Category home = new Category(null, "Home & Living", "Elegant decor and essentials for your living space.");
            Category footwear = new Category(null, "Footwear", "Stylish and comfortable shoes for any occasion.");
            
            categoryRepository.save(electronics);
            categoryRepository.save(apparel);
            categoryRepository.save(home);
            categoryRepository.save(footwear);

            Category sports = new Category(null, "Sports & Outdoors", "Equipment and gear for your active lifestyle.");
            Category beauty = new Category(null, "Beauty & Personal Care", "Premium skincare and grooming essentials.");
            
            categoryRepository.save(sports);
            categoryRepository.save(beauty);

            // Define Size Lists
            List<String> noSizes = new ArrayList<>();
            List<String> clothingSizes = Arrays.asList("S", "M", "L", "XL", "XXL");
            List<String> shoeSizes = Arrays.asList("7", "8", "9", "10", "11", "12");
            List<String> homeSizes = Arrays.asList("Standard", "Large", "King");

            // --- ELECTRONICS (12) ---
            productRepository.save(new Product(null, "Pro Wireless Headphones", "Active noise cancellation with immersive sound.", new BigDecimal("299.99"), 45, "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "Smartphone X", "Next generation smartphone with edge-to-edge display.", new BigDecimal("999.00"), 120, "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "Smart Watch Series 5", "Advanced health tracking and cellular connectivity.", new BigDecimal("399.50"), 85, "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "Professional DSLR Camera", "Capture stunning 4k video and high-res photos.", new BigDecimal("1299.99"), 15, "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "Minimalist Laptop Stand", "Ergonomic aluminum stand for all laptops.", new BigDecimal("49.99"), 200, "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "4K Gaming Monitor", "27-inch 144Hz monitor for competitive gaming.", new BigDecimal("450.00"), 30, "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "Mechanical Keyboard", "RGB backlit keyboard with tactile switches.", new BigDecimal("129.99"), 60, "https://images.unsplash.com/photo-1595225476474-87563907a212?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "Wireless Mouse", "Ergonomic design with ultra-low latency.", new BigDecimal("79.99"), 100, "https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "Portable SSD 1TB", "High-speed external storage for creators.", new BigDecimal("159.00"), 50, "https://images.unsplash.com/photo-1597872200969-2b65d56bd16b?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "Bluetooth Speaker", "Waterproof speaker with 24-hour battery life.", new BigDecimal("89.50"), 110, "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "VR Headset", "Next-level virtual reality gaming headset.", new BigDecimal("399.00"), 40, "https://images.unsplash.com/photo-1622979135225-d2ba269cf1ac?w=800&q=80", electronics, noSizes));
            productRepository.save(new Product(null, "Tablet Pro", "11-inch tablet for drawing and productivity.", new BigDecimal("650.00"), 80, "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=800&q=80", electronics, noSizes));

            // --- FASHION & APPAREL (12) ---
            productRepository.save(new Product(null, "Essential Cotton T-Shirt", "Premium heavy-weight cotton for daily comfort.", new BigDecimal("24.99"), 150, "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=800&q=80", apparel, clothingSizes));
            productRepository.save(new Product(null, "Classic Denim Jacket", "Vintage wash denim jacket with a tailored fit.", new BigDecimal("89.90"), 40, "https://images.unsplash.com/photo-1516257984-b1b4d707412e?w=800&q=80", apparel, clothingSizes));
            productRepository.save(new Product(null, "Knitted Winter Beanie", "Warm and cozy beanie for cold weather.", new BigDecimal("18.50"), 80, "https://images.unsplash.com/photo-1576871337632-b9aef4c17ab9?w=800&q=80", apparel, noSizes));
            productRepository.save(new Product(null, "Leather Crossbody Bag", "Genuine leather with adjustable strap.", new BigDecimal("115.00"), 25, "https://images.unsplash.com/photo-1548036328-c9fa89d128fa?w=800&q=80", apparel, noSizes));
            productRepository.save(new Product(null, "Sunglasses", "UV400 protection with a sleek modern frame.", new BigDecimal("55.00"), 60, "https://images.unsplash.com/photo-1511499767150-a48a237f0083?w=800&q=80", apparel, noSizes));
            productRepository.save(new Product(null, "Chino Pants", "Stretch fabric chinos perfect for work or casual.", new BigDecimal("45.00"), 75, "https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?w=800&q=80", apparel, clothingSizes));
            productRepository.save(new Product(null, "Wool Blend Sweater", "Soft and warm sweater for layering.", new BigDecimal("65.00"), 50, "https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=800&q=80", apparel, clothingSizes));
            productRepository.save(new Product(null, "Graphic Print Hoodie", "Streetwear style hoodie with custom graphic.", new BigDecimal("55.00"), 90, "https://images.unsplash.com/photo-1509319117193-57bab727e09d?w=800&q=80", apparel, clothingSizes));
            productRepository.save(new Product(null, "Silk Tie", "100% pure silk tie for formal events.", new BigDecimal("35.00"), 60, "https://images.unsplash.com/photo-1507679799987-c73779587ccf?w=800&q=80", apparel, noSizes));
            productRepository.save(new Product(null, "Summer Dress", "Light floral dress perfect for sunny days.", new BigDecimal("48.00"), 40, "https://images.unsplash.com/photo-1572804013309-59a88b7e92f1?w=800&q=80", apparel, clothingSizes));
            productRepository.save(new Product(null, "Minimalist Watch", "Sleek analog watch with a leather band.", new BigDecimal("120.00"), 55, "https://images.unsplash.com/photo-1524592094714-0f0654e20314?w=800&q=80", apparel, noSizes));
            productRepository.save(new Product(null, "Puffer Jacket", "Insulated jacket for extreme cold.", new BigDecimal("140.00"), 30, "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=800&q=80", apparel, clothingSizes));

            // --- HOME & LIVING (10) ---
            productRepository.save(new Product(null, "Ceramic Coffee Mug", "Hand-crafted ceramic mug for your morning brew.", new BigDecimal("14.99"), 100, "https://images.unsplash.com/photo-1514228742587-6b1558fcca3d?w=800&q=80", home, noSizes));
            productRepository.save(new Product(null, "Aromatherapy Diffuser", "Ultrasonic essential oil diffuser with ambient light.", new BigDecimal("34.50"), 75, "https://images.unsplash.com/photo-1599839619722-39751411ea63?w=800&q=80", home, noSizes));
            productRepository.save(new Product(null, "Succulent Plant Set", "Set of 3 easy-to-care-for indoor succulents.", new BigDecimal("22.00"), 40, "https://images.unsplash.com/photo-1485955900006-10f4d324d411?w=800&q=80", home, noSizes));
            productRepository.save(new Product(null, "Plush Throw Blanket", "Ultra-soft microfiber blanket.", new BigDecimal("29.99"), 60, "https://images.unsplash.com/photo-1580301762395-21ce84d00bc6?w=800&q=80", home, homeSizes));
            productRepository.save(new Product(null, "Scented Soy Candle", "Hand-poured candle with a relaxing lavender scent.", new BigDecimal("18.00"), 85, "https://images.unsplash.com/photo-1602928321679-560bb453f190?w=800&q=80", home, noSizes));
            productRepository.save(new Product(null, "Linen Bed Sheets", "Breathable and soft 100% linen sheets.", new BigDecimal("120.00"), 40, "https://images.unsplash.com/photo-1522771739844-6a9f6d5f14af?w=800&q=80", home, homeSizes));
            productRepository.save(new Product(null, "Modern Desk Lamp", "Adjustable LED lamp with wireless charging base.", new BigDecimal("45.00"), 65, "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=800&q=80", home, noSizes));
            productRepository.save(new Product(null, "Abstract Wall Art", "Framed canvas art to brighten up any room.", new BigDecimal("85.00"), 20, "https://images.unsplash.com/photo-1513519245088-0e12902e5a38?w=800&q=80", home, homeSizes));
            productRepository.save(new Product(null, "Cast Iron Skillet", "Heavy-duty 12-inch cast iron pan for cooking.", new BigDecimal("35.00"), 50, "https://images.unsplash.com/photo-1585238342024-78d387f4a707?w=800&q=80", home, noSizes));
            productRepository.save(new Product(null, "Woven Storage Basket", "Eco-friendly storage solution for living rooms.", new BigDecimal("28.00"), 70, "https://images.unsplash.com/photo-1616486029423-aaa4789e8c9a?w=800&q=80", home, noSizes));

            // --- FOOTWEAR (8) ---
            productRepository.save(new Product(null, "Running Sneakers", "Lightweight, breathable mesh running shoes.", new BigDecimal("110.00"), 90, "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=800&q=80", footwear, shoeSizes));
            productRepository.save(new Product(null, "Leather Oxford Shoes", "Formal men's dress shoes in classic brown.", new BigDecimal("145.00"), 30, "https://images.unsplash.com/photo-1533867617858-e7b97e060509?w=800&q=80", footwear, shoeSizes));
            productRepository.save(new Product(null, "Canvas Slip-Ons", "Casual everyday slip-on shoes.", new BigDecimal("45.00"), 120, "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=800&q=80", footwear, shoeSizes));
            productRepository.save(new Product(null, "Hiking Boots", "Waterproof and durable boots for tough trails.", new BigDecimal("160.00"), 25, "https://images.unsplash.com/photo-1520639888713-7851133b1ed0?w=800&q=80", footwear, shoeSizes));
            productRepository.save(new Product(null, "High-Top Sneakers", "Retro style high-tops in white.", new BigDecimal("85.00"), 60, "https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=800&q=80", footwear, shoeSizes));
            productRepository.save(new Product(null, "Summer Sandals", "Comfortable cork bed sandals.", new BigDecimal("55.00"), 80, "https://images.unsplash.com/photo-1603487742131-4160ec999306?w=800&q=80", footwear, shoeSizes));
            productRepository.save(new Product(null, "Winter Snow Boots", "Fleece-lined boots for freezing temperatures.", new BigDecimal("130.00"), 40, "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?w=800&q=80", footwear, shoeSizes));
            productRepository.save(new Product(null, "Suede Loafers", "Elegant slip-on loafers in navy blue.", new BigDecimal("110.00"), 35, "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?w=800&q=80", footwear, shoeSizes));

            // --- SPORTS & OUTDOORS (6) ---
            productRepository.save(new Product(null, "Yoga Mat", "Non-slip, extra thick premium yoga mat.", new BigDecimal("25.00"), 150, "https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=800&q=80", sports, noSizes));
            productRepository.save(new Product(null, "Dumbbell Set", "Adjustable weight dumbbell set up to 50lbs.", new BigDecimal("199.00"), 20, "https://images.unsplash.com/photo-1584735935682-2f2b69dff9d2?w=800&q=80", sports, noSizes));
            productRepository.save(new Product(null, "Camping Tent", "4-person waterproof dome tent.", new BigDecimal("149.00"), 15, "https://images.unsplash.com/photo-1523987355523-c7b5b0dd90a7?w=800&q=80", sports, noSizes));
            productRepository.save(new Product(null, "Tennis Racket", "Professional grade lightweight graphite racket.", new BigDecimal("180.00"), 30, "https://images.unsplash.com/photo-1622279457486-62dcc4a431d6?w=800&q=80", sports, noSizes));
            productRepository.save(new Product(null, "Water Bottle", "Insulated stainless steel 32oz bottle.", new BigDecimal("22.00"), 200, "https://images.unsplash.com/photo-1602143407151-7111542de6e8?w=800&q=80", sports, noSizes));
            productRepository.save(new Product(null, "Cycling Helmet", "Aerodynamic helmet with breathable vents.", new BigDecimal("65.00"), 50, "https://images.unsplash.com/photo-1557804506-669a67965ba0?w=800&q=80", sports, clothingSizes));

            // --- BEAUTY & PERSONAL CARE (6) ---
            productRepository.save(new Product(null, "Hydrating Face Cream", "Daily moisturizer with hyaluronic acid.", new BigDecimal("28.00"), 120, "https://images.unsplash.com/photo-1620916566398-39f1143ab7be?w=800&q=80", beauty, noSizes));
            productRepository.save(new Product(null, "Vitamin C Serum", "Brightening serum for a glowing complexion.", new BigDecimal("35.00"), 90, "https://images.unsplash.com/photo-1608248543803-ba4f8c70ae0b?w=800&q=80", beauty, noSizes));
            productRepository.save(new Product(null, "Beard Grooming Kit", "Oil, balm, and wooden comb for beard care.", new BigDecimal("45.00"), 60, "https://images.unsplash.com/photo-1621607512214-68297480165e?w=800&q=80", beauty, noSizes));
            productRepository.save(new Product(null, "Luxury Perfume", "Floral and woody signature scent 50ml.", new BigDecimal("95.00"), 40, "https://images.unsplash.com/photo-1594035910387-fea47794261f?w=800&q=80", beauty, noSizes));
            productRepository.save(new Product(null, "Matte Lipstick Set", "Set of 3 long-lasting matte lipsticks.", new BigDecimal("32.00"), 85, "https://images.unsplash.com/photo-1586495777744-4413f21062fa?w=800&q=80", beauty, noSizes));
            productRepository.save(new Product(null, "Exfoliating Body Scrub", "Coffee and coconut oil scrub.", new BigDecimal("20.00"), 110, "https://images.unsplash.com/photo-1556228578-0d85b1a4d571?w=800&q=80", beauty, noSizes));

            System.out.println("Massive enterprise catalog with 50+ products seeded.");
        }
    }
}
