package com.trustcart.config;

import com.trustcart.model.*;
import com.trustcart.repository.ProductRepository;
import com.trustcart.repository.SellerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(SellerRepository sellerRepository, ProductRepository productRepository) {
        return args -> {
            if (sellerRepository.count() > 0 || productRepository.count() > 0) {
                return;
            }

            Seller greenTech = sellerRepository.save(new Seller(
                    "GreenTech Manila", "greentech@trustcart.demo", "09170000001",
                    "Verified electronics reseller", "Plastic-Free Packaging", 95, SellerStatus.APPROVED));
            Seller localGoods = sellerRepository.save(new Seller(
                    "Local Goods PH", "localgoods@trustcart.demo", "09170000002",
                    "Local Filipino MSME", "Locally Sourced", 93, SellerStatus.APPROVED));
            Seller ecoHome = sellerRepository.save(new Seller(
                    "EcoHome Essentials", "ecohome@trustcart.demo", "09170000003",
                    "Sustainable home products", "Low-Waste Packaging", 91, SellerStatus.APPROVED));
            sellerRepository.save(new Seller(
                    "Pending Sample Seller", "pending@trustcart.demo", "09170000004",
                    "Applicant", "For Review", 0, SellerStatus.PENDING));

            add(productRepository, greenTech, "Wireless Earbuds", "Clear audio earbuds from an approved seller. Includes authenticity and warranty check.", ProductCategory.ELECTRONICS, 899, 100, true, "Plastic-Free Packaging", 94);
            add(productRepository, greenTech, "Power Bank 20000mAh", "High-capacity power bank with safety-tested battery cells.", ProductCategory.ELECTRONICS, 1299, 80, true, "Verified Tech Item", 92);
            add(productRepository, greenTech, "Bluetooth Speaker", "Portable speaker with clear bass and verified buyer feedback.", ProductCategory.ELECTRONICS, 749, 120, false, "Verified Seller", 90);

            add(productRepository, greenTech, "Fast Charger Type-C", "Fast charging adapter with Type-C compatibility.", ProductCategory.MOBILE_ACCESSORIES, 399, 150, true, "Minimal Packaging", 91);
            add(productRepository, greenTech, "Shockproof Phone Case", "Durable phone case with anti-scratch protection.", ProductCategory.MOBILE_ACCESSORIES, 199, 200, true, "Recyclable Packaging", 89);
            add(productRepository, greenTech, "Tempered Glass", "Clear tempered glass screen protector.", ProductCategory.MOBILE_ACCESSORIES, 149, 250, false, "Verified Accessory", 88);

            add(productRepository, localGoods, "Organic Cotton Shirt", "Soft cotton shirt from a local approved seller.", ProductCategory.FASHION, 349, 95, true, "Organic Cotton", 93);
            add(productRepository, localGoods, "Denim Pants", "Comfort fit denim pants with verified sizing guide.", ProductCategory.FASHION, 799, 60, false, "Trusted Local Seller", 89);
            add(productRepository, localGoods, "Eco Canvas Tote Bag", "Reusable tote bag for sustainable shopping.", ProductCategory.FASHION, 299, 130, true, "Reusable Product", 96);

            add(productRepository, localGoods, "Bamboo Toothbrush Set", "Eco-friendly toothbrush set for daily use.", ProductCategory.BEAUTY_PERSONAL_CARE, 129, 180, true, "Bamboo Material", 95);
            add(productRepository, localGoods, "Organic Facial Wash", "Gentle facial wash from verified local supplier.", ProductCategory.BEAUTY_PERSONAL_CARE, 249, 90, true, "Natural Ingredients", 90);
            add(productRepository, localGoods, "Sunscreen SPF50", "Daily sunscreen with SPF50 protection.", ProductCategory.BEAUTY_PERSONAL_CARE, 399, 85, false, "Verified Product", 88);

            add(productRepository, ecoHome, "Reusable Food Container", "Food container for reducing single-use plastic waste.", ProductCategory.HOME_LIVING, 299, 140, true, "Reusable Product", 96);
            add(productRepository, greenTech, "LED Desk Lamp", "Energy-saving LED desk lamp for study or work.", ProductCategory.HOME_LIVING, 599, 70, true, "Energy Efficient", 90);
            add(productRepository, ecoHome, "Bamboo Organizer", "Bamboo desk organizer for home and office.", ProductCategory.HOME_LIVING, 459, 75, true, "Bamboo Material", 94);

            add(productRepository, localGoods, "Brown Rice 5kg", "Locally sourced brown rice pack.", ProductCategory.GROCERIES, 420, 55, true, "Locally Sourced", 92);
            add(productRepository, localGoods, "Organic Coffee Beans", "Locally roasted organic coffee beans.", ProductCategory.GROCERIES, 350, 65, true, "Local Farmer Support", 95);
            add(productRepository, localGoods, "Muscovado Sugar 1kg", "Unrefined muscovado sugar from local suppliers.", ProductCategory.GROCERIES, 180, 100, true, "Locally Sourced", 91);

            add(productRepository, greenTech, "Digital Thermometer", "Basic digital thermometer for home use.", ProductCategory.HEALTH_WELLNESS, 299, 110, false, "Verified Seller", 89);
            add(productRepository, ecoHome, "Resistance Band Set", "Exercise resistance bands for home fitness.", ProductCategory.HEALTH_WELLNESS, 399, 90, true, "Minimal Packaging", 90);
            add(productRepository, ecoHome, "Reusable Water Bottle 1L", "BPA-free water bottle for daily hydration.", ProductCategory.HEALTH_WELLNESS, 249, 140, true, "Reusable Product", 96);

            add(productRepository, ecoHome, "Baby Wipes Eco Pack", "Baby wipes in eco-conscious packaging.", ProductCategory.BABY_KIDS, 189, 85, true, "Eco Pack", 90);
            add(productRepository, localGoods, "Educational Puzzle Toy", "Learning puzzle toy for kids.", ProductCategory.BABY_KIDS, 299, 60, false, "Verified Toy", 88);
            add(productRepository, localGoods, "Kids Cotton Shirt", "Comfortable cotton shirt for children.", ProductCategory.BABY_KIDS, 249, 70, true, "Cotton Fabric", 90);

            add(productRepository, ecoHome, "Yoga Mat", "Comfortable yoga mat for workout sessions.", ProductCategory.SPORTS_OUTDOORS, 499, 60, true, "Durable Product", 89);
            add(productRepository, ecoHome, "Jump Rope", "Basic jump rope for cardio training.", ProductCategory.SPORTS_OUTDOORS, 149, 150, false, "Verified Product", 87);
            add(productRepository, localGoods, "Sports Towel", "Quick-dry sports towel.", ProductCategory.SPORTS_OUTDOORS, 199, 100, true, "Reusable Product", 90);

            add(productRepository, localGoods, "Recycled Notebook", "Notebook made with recycled paper.", ProductCategory.SCHOOL_OFFICE, 89, 250, true, "Recycled Paper", 97);
            add(productRepository, localGoods, "Ballpen Set", "Affordable ballpen set for school and office.", ProductCategory.SCHOOL_OFFICE, 99, 300, false, "Verified Seller", 88);
            add(productRepository, greenTech, "Desk Calculator", "Basic calculator for school and office use.", ProductCategory.SCHOOL_OFFICE, 249, 100, false, "Verified Tech Item", 89);

            add(productRepository, greenTech, "Helmet Cleaner", "Cleaning spray for motorcycle helmets.", ProductCategory.AUTOMOTIVE_MOTORCYCLE, 199, 90, false, "Verified Product", 88);
            add(productRepository, greenTech, "Motorcycle Phone Holder", "Sturdy holder for motorcycle navigation.", ProductCategory.AUTOMOTIVE_MOTORCYCLE, 349, 70, false, "Verified Accessory", 89);
            add(productRepository, greenTech, "Tire Pressure Gauge", "Compact tire pressure gauge.", ProductCategory.AUTOMOTIVE_MOTORCYCLE, 299, 80, false, "Verified Tool", 90);

            add(productRepository, ecoHome, "Organic Pet Shampoo", "Gentle shampoo for pets.", ProductCategory.PET_SUPPLIES, 299, 75, true, "Natural Ingredients", 91);
            add(productRepository, localGoods, "Cat Litter 5L", "Absorbent cat litter pack.", ProductCategory.PET_SUPPLIES, 249, 90, false, "Verified Supplier", 88);
            add(productRepository, localGoods, "Dog Chew Toy", "Durable dog chew toy.", ProductCategory.PET_SUPPLIES, 199, 120, false, "Verified Product", 87);

            add(productRepository, ecoHome, "Metal Straw Set", "Reusable metal straw set with pouch.", ProductCategory.SUSTAINABLE_PRODUCTS, 99, 200, true, "Reusable Product", 98);
            add(productRepository, ecoHome, "Reusable Shopping Bag", "Foldable shopping bag for groceries.", ProductCategory.SUSTAINABLE_PRODUCTS, 149, 180, true, "Reusable Product", 97);
            add(productRepository, ecoHome, "Compostable Trash Bags", "Compostable trash bags for home use.", ProductCategory.SUSTAINABLE_PRODUCTS, 189, 130, true, "Compostable Material", 95);

            add(productRepository, localGoods, "Handwoven Pouch", "Locally handwoven pouch by Filipino makers.", ProductCategory.LOCAL_FILIPINO_PRODUCTS, 250, 80, true, "Locally Sourced", 96);
            add(productRepository, localGoods, "Local Tablea Chocolate", "Traditional Filipino tablea chocolate.", ProductCategory.LOCAL_FILIPINO_PRODUCTS, 180, 100, true, "Local Farmer Support", 94);
            add(productRepository, localGoods, "Abaca Storage Basket", "Abaca basket made by local artisans.", ProductCategory.LOCAL_FILIPINO_PRODUCTS, 499, 55, true, "Abaca Material", 97);
        };
    }

    private void add(ProductRepository productRepository, Seller seller, String name, String description,
                     ProductCategory category, int price, int stock, boolean ecoFriendly,
                     String sustainabilityTag, int trustScore) {
        Product product = new Product(
                name,
                description,
                category,
                BigDecimal.valueOf(price),
                stock,
                ecoFriendly,
                sustainabilityTag,
                trustScore,
                "Verified buyers report clear product quality, reliable seller response, and no major red flags.",
                "",
                ProductStatus.APPROVED,
                seller
        );
        productRepository.save(product);
    }
}
