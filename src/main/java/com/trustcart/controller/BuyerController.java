package com.trustcart.controller;

import com.trustcart.model.*;
import com.trustcart.repository.CustomerOrderRepository;
import com.trustcart.repository.ProductRepository;
import com.trustcart.repository.RefundRequestRepository;
import com.trustcart.service.CartService;
import com.trustcart.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays;
import java.util.List;

@Controller
public class BuyerController {

    private final ProductRepository productRepository;
    private final CustomerOrderRepository orderRepository;
    private final RefundRequestRepository refundRepository;
    private final CartService cartService;
    private final OrderService orderService;

    public BuyerController(ProductRepository productRepository,
                           CustomerOrderRepository orderRepository,
                           RefundRequestRepository refundRepository,
                           CartService cartService,
                           OrderService orderService) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.refundRepository = refundRepository;
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @GetMapping("/")
    public String home(@RequestParam(required = false) ProductCategory category,
                       @RequestParam(required = false) String q,
                       Model model,
                       HttpSession session) {
        List<Product> products;
        if (q != null && !q.isBlank()) {
            products = productRepository.searchLiveProducts(ProductStatus.APPROVED, SellerStatus.APPROVED, q.trim());
        } else if (category != null) {
            products = productRepository.findLiveProductsByCategory(ProductStatus.APPROVED, SellerStatus.APPROVED, category);
        } else {
            products = productRepository.findLiveProducts(ProductStatus.APPROVED, SellerStatus.APPROVED);
        }
        model.addAttribute("products", products);
        model.addAttribute("categories", ProductCategory.values());
        model.addAttribute("selectedCategory", category);
        model.addAttribute("query", q);
        model.addAttribute("cartCount", cartService.countItems(session));
        return "home";
    }

    @GetMapping("/product/{id}")
    public String productDetails(@PathVariable Long id, Model model, HttpSession session) {
        Product product = productRepository.findById(id).orElseThrow();
        model.addAttribute("product", product);
        model.addAttribute("cartCount", cartService.countItems(session));
        return "product-detail";
    }

    @PostMapping("/cart/add/{id}")
    public String addToCart(@PathVariable Long id,
                            @RequestParam(defaultValue = "1") int quantity,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        cartService.add(session, id, quantity);
        redirectAttributes.addFlashAttribute("message", "Product added to cart.");
        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String cart(Model model, HttpSession session) {
        model.addAttribute("summary", cartService.summarize(session, false));
        model.addAttribute("cartCount", cartService.countItems(session));
        return "cart";
    }

    @PostMapping("/cart/update/{id}")
    public String updateCart(@PathVariable Long id, @RequestParam int quantity, HttpSession session) {
        cartService.update(session, id, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/cart/remove/{id}")
    public String removeCart(@PathVariable Long id, HttpSession session) {
        cartService.remove(session, id);
        return "redirect:/cart";
    }

    @GetMapping("/checkout")
    public String checkout(@RequestParam(defaultValue = "false") boolean ecoPackaging,
                           Model model,
                           HttpSession session) {
        CartSummary summary = cartService.summarize(session, ecoPackaging);
        if (summary.getLines().isEmpty()) {
            return "redirect:/cart";
        }
        model.addAttribute("summary", summary);
        model.addAttribute("ecoPackaging", ecoPackaging);
        model.addAttribute("paymentMethods", PaymentMethod.values());
        model.addAttribute("cartCount", cartService.countItems(session));
        return "checkout";
    }

    @PostMapping("/checkout")
    public String placeOrder(@RequestParam String fullName,
                             @RequestParam String email,
                             @RequestParam String phone,
                             @RequestParam String shippingAddress,
                             @RequestParam PaymentMethod paymentMethod,
                             @RequestParam(defaultValue = "false") boolean ecoPackaging,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        CustomerOrder order = orderService.createOrder(session, fullName, email, phone, shippingAddress, paymentMethod, ecoPackaging);
        redirectAttributes.addFlashAttribute("message", "Order placed successfully.");
        return "redirect:/orders/" + order.getOrderCode() + "/success";
    }

    @GetMapping("/orders/{orderCode}/success")
    public String orderSuccess(@PathVariable String orderCode, Model model, HttpSession session) {
        CustomerOrder order = orderRepository.findByOrderCodeIgnoreCase(orderCode).orElseThrow();
        model.addAttribute("order", order);
        model.addAttribute("cartCount", cartService.countItems(session));
        return "order-success";
    }

    @GetMapping("/track")
    public String track(@RequestParam(required = false) String orderCode,
                        @RequestParam(required = false) String email,
                        Model model,
                        HttpSession session) {
        if (orderCode != null && !orderCode.isBlank() && email != null && !email.isBlank()) {
            orderRepository.findByOrderCodeIgnoreCaseAndEmailIgnoreCase(orderCode.trim(), email.trim())
                    .ifPresentOrElse(
                            order -> model.addAttribute("order", order),
                            () -> model.addAttribute("error", "No matching order found. Check the order code and email.")
                    );
        }
        model.addAttribute("cartCount", cartService.countItems(session));
        return "track";
    }

    @GetMapping("/refund")
    public String refundForm(@RequestParam(required = false) String orderCode, Model model, HttpSession session) {
        model.addAttribute("orderCode", orderCode);
        model.addAttribute("cartCount", cartService.countItems(session));
        return "refund";
    }

    @PostMapping("/refund")
    public String submitRefund(@RequestParam String orderCode,
                               @RequestParam String email,
                               @RequestParam String reason,
                               @RequestParam(required = false) String evidenceUrl,
                               RedirectAttributes redirectAttributes) {
        RefundRequest refund = new RefundRequest();
        refund.setOrderCode(orderCode.trim());
        refund.setEmail(email.trim());
        refund.setReason(reason.trim());
        refund.setEvidenceUrl(evidenceUrl);
        refund.setStatus(RefundStatus.SUBMITTED);
        orderRepository.findByOrderCodeIgnoreCaseAndEmailIgnoreCase(orderCode.trim(), email.trim())
                .ifPresent(refund::setOrder);
        refundRepository.save(refund);
        redirectAttributes.addFlashAttribute("message", "Refund request submitted. Admin will review it.");
        return "redirect:/refund";
    }

    @ModelAttribute("allCategories")
    public List<ProductCategory> allCategories() {
        return Arrays.asList(ProductCategory.values());
    }
}
