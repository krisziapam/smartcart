package com.trustcart.controller;

import com.trustcart.model.*;
import com.trustcart.repository.CustomerOrderRepository;
import com.trustcart.repository.ProductRepository;
import com.trustcart.repository.SellerRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/seller")
public class SellerController {

    private static final String SELLER_SESSION_KEY = "TRUSTCART_SELLER_ID";

    private final SellerRepository sellerRepository;
    private final ProductRepository productRepository;
    private final CustomerOrderRepository orderRepository;

    public SellerController(SellerRepository sellerRepository, ProductRepository productRepository, CustomerOrderRepository orderRepository) {
        this.sellerRepository = sellerRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public String sellerHome() {
        return "seller-home";
    }

    @GetMapping("/apply")
    public String applyForm(Model model) {
        model.addAttribute("seller", new Seller());
        return "seller-apply";
    }

    @PostMapping("/apply")
    public String apply(@RequestParam String storeName,
                        @RequestParam String email,
                        @RequestParam String phone,
                        @RequestParam String businessType,
                        @RequestParam String sustainabilityBadge,
                        RedirectAttributes redirectAttributes) {
        if (sellerRepository.findByEmailIgnoreCase(email).isPresent()) {
            redirectAttributes.addFlashAttribute("error", "Email already exists. Try logging in or use another email.");
            return "redirect:/seller/apply";
        }
        Seller seller = new Seller();
        seller.setStoreName(storeName);
        seller.setEmail(email);
        seller.setPhone(phone);
        seller.setBusinessType(businessType);
        seller.setSustainabilityBadge(sustainabilityBadge);
        seller.setReliabilityScore(0);
        seller.setStatus(SellerStatus.PENDING);
        sellerRepository.save(seller);
        redirectAttributes.addFlashAttribute("message", "Seller application submitted. Please wait for admin approval.");
        return "redirect:/seller/login";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "seller-login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, HttpSession session, RedirectAttributes redirectAttributes) {
        Seller seller = sellerRepository.findByEmailIgnoreCase(email.trim()).orElse(null);
        if (seller == null) {
            redirectAttributes.addFlashAttribute("error", "Seller account not found.");
            return "redirect:/seller/login";
        }
        if (seller.getStatus() != SellerStatus.APPROVED) {
            redirectAttributes.addFlashAttribute("error", "Seller account is not yet approved. Current status: " + seller.getStatus());
            return "redirect:/seller/login";
        }
        session.setAttribute(SELLER_SESSION_KEY, seller.getId());
        return "redirect:/seller/dashboard";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute(SELLER_SESSION_KEY);
        return "redirect:/seller";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Seller seller = currentSeller(session);
        model.addAttribute("seller", seller);
        model.addAttribute("products", productRepository.findBySellerIdOrderByCreatedAtDesc(seller.getId()));
        model.addAttribute("orders", orderRepository.findTop20ByOrderByCreatedAtDesc());
        return "seller-dashboard";
    }

    @GetMapping("/products/new")
    public String newProduct(HttpSession session, Model model) {
        currentSeller(session);
        model.addAttribute("categories", ProductCategory.values());
        return "seller-product-form";
    }

    @PostMapping("/products")
    public String createProduct(@RequestParam String name,
                                @RequestParam String description,
                                @RequestParam ProductCategory category,
                                @RequestParam BigDecimal price,
                                @RequestParam int stock,
                                @RequestParam(defaultValue = "false") boolean ecoFriendly,
                                @RequestParam String sustainabilityTag,
                                @RequestParam(required = false) String imageUrl,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Seller seller = currentSeller(session);
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setCategory(category);
        product.setPrice(price);
        product.setStock(stock);
        product.setEcoFriendly(ecoFriendly);
        product.setSustainabilityTag(sustainabilityTag);
        product.setTrustScore(88);
        product.setReviewSummary("New seller listing. Reviews will be summarized after verified buyer feedback.");
        product.setImageUrl(imageUrl == null || imageUrl.isBlank() ? "" : imageUrl);
        product.setStatus(ProductStatus.PENDING);
        product.setSeller(seller);
        productRepository.save(product);
        redirectAttributes.addFlashAttribute("message", "Product submitted for admin approval.");
        return "redirect:/seller/dashboard";
    }

    private Seller currentSeller(HttpSession session) {
        Object sellerId = session.getAttribute(SELLER_SESSION_KEY);
        if (sellerId == null) {
            throw new IllegalStateException("Seller login required.");
        }
        return sellerRepository.findById((Long) sellerId).orElseThrow();
    }

    @ExceptionHandler(IllegalStateException.class)
    public String handleNotLoggedIn(RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("error", "Please login as an approved seller first.");
        return "redirect:/seller/login";
    }
}
