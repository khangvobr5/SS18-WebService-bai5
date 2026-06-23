package com.example.hrm.baith5.service;

import com.example.hrm.baith5.entity.Order;
import com.example.hrm.baith5.entity.Review;
import com.example.hrm.baith5.entity.User;
import com.example.hrm.baith5.repository.OrderRepository;
import com.example.hrm.baith5.repository.ProductRepository;
import com.example.hrm.baith5.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public Review createReview(User user, Long productId, Integer rating, String comment) {
        List<Order> userOrders = orderRepository.findByUserId(user.getId());
        boolean hasPurchased = userOrders.stream()
                .filter(order -> "DELIVERED".equals(order.getStatus()))
                .flatMap(order -> order.getOrderItems().stream())
                .anyMatch(item -> item.getProduct().getId().equals(productId));

        if (!hasPurchased) {
            throw new RuntimeException("Bạn chỉ có thể đánh giá sản phẩm đã mua và hoàn thành đơn hàng");
        }

        Review review = Review.builder()
                .user(user)
                .product(productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại")))
                .rating(rating)
                .comment(comment)
                .createdDate(LocalDateTime.now())
                .build();

        return reviewRepository.save(review);
    }

    public List<Review> getReviewsByProduct(Long productId) {
        return reviewRepository.findByProductId(productId);
    }
}