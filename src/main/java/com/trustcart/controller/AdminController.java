package com.trustcart.controller;

import com.trustcart.model.*;
import com.trustcart.repository.CustomerOrderRepository;
import com.trustcart.repository.ProductRepository;
import com.trustcart.repository.RefundRequestRepository;
import com.trustcart.repository.SellerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final SellerRepository sellerRepository;
    private final ProductRepository productRepository;
    private final CustomerOrderRepository orderRepository;
    private final RefundRequestRepository refundRepository;

    public AdminController(SellerRepository sellerRepository,
                           ProductRepository productRepository,
                           CustomerOrderRepository orderRepository,
                           RefundRequestRepository refundRepository) {
        this.sellerRepository = sellerRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.refundRepository = refundRepository;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("pendingSellers", sellerRepository.findByStatus(SellerStatus.PENDING));
        model.addAttribute("approvedSellers", sellerRepository.findByStatus(SellerStatus.APPROVED));
        model.addAttribute("pendingProducts", productRepository.findByStatus(ProductStatus.PENDING));
        model.addAttribute("orders", orderRepository.findTop20ByOrderByCreatedAtDesc());
        model.addAttribute("refunds", refundRepository.findTop20ByOrderByCreatedAtDesc());
        model.addAttribute("orderStatuses", OrderStatus.values());
        model.addAttribute("refundStatuses", RefundStatus.values());
        return "admin-dashboard";
    }

    @PostMapping("/sellers/{id}/approve")
    public String approveSeller(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Seller seller = sellerRepository.findById(id).orElseThrow();
        seller.setStatus(SellerStatus.APPROVED);
        seller.setReliabilityScore(90);
        sellerRepository.save(seller);
        redirectAttributes.addFlashAttribute("message", "Seller approved: " + seller.getStoreName());
        return "redirect:/admin";
    }

    @PostMapping("/sellers/{id}/reject")
    public String rejectSeller(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Seller seller = sellerRepository.findById(id).orElseThrow();
        seller.setStatus(SellerStatus.REJECTED);
        sellerRepository.save(seller);
        redirectAttributes.addFlashAttribute("message", "Seller rejected: " + seller.getStoreName());
        return "redirect:/admin";
    }

    @PostMapping("/products/{id}/approve")
    public String approveProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setStatus(ProductStatus.APPROVED);
        product.setTrustScore(Math.max(product.getTrustScore(), 88));
        productRepository.save(product);
        redirectAttributes.addFlashAttribute("message", "Product approved: " + product.getName());
        return "redirect:/admin";
    }

    @PostMapping("/products/{id}/reject")
    public String rejectProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setStatus(ProductStatus.REJECTED);
        productRepository.save(product);
        redirectAttributes.addFlashAttribute("message", "Product rejected: " + product.getName());
        return "redirect:/admin";
    }

    @PostMapping("/orders/{id}/status")
    public String updateOrderStatus(@PathVariable Long id,
                                    @RequestParam OrderStatus status,
                                    RedirectAttributes redirectAttributes) {
        CustomerOrder order = orderRepository.findById(id).orElseThrow();
        order.setOrderStatus(status);
        orderRepository.save(order);
        redirectAttributes.addFlashAttribute("message", "Order status updated: " + order.getOrderCode());
        return "redirect:/admin";
    }

    @PostMapping("/refunds/{id}/status")
    public String updateRefundStatus(@PathVariable Long id,
                                     @RequestParam RefundStatus status,
                                     RedirectAttributes redirectAttributes) {
        RefundRequest refund = refundRepository.findById(id).orElseThrow();
        refund.setStatus(status);
        refundRepository.save(refund);
        redirectAttributes.addFlashAttribute("message", "Refund status updated: " + refund.getOrderCode());
        return "redirect:/admin";
    }
}
