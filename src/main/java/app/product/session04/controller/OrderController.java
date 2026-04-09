package app.product.session04.controller;


import app.product.session04.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai5/orders")
public class OrderController {

	private final OrderService orderService;

	@Autowired
	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	// 1. Xem đơn hàng
	@GetMapping("/{id}")
	@ResponseBody
	public String getOrder(@PathVariable String id) {
		try {
			Long orderId = Long.parseLong(id);
			return orderService.getOrderById(orderId);
		} catch (NumberFormatException e) {
			return "ID don hang phai la mot so!";
		}
	}

	// 2. Tạo đơn hàng
	@PostMapping
	@ResponseBody
	public String createOrder() {
		return orderService.createOrder();
	}

	// 3. Hủy đơn hàng
	@DeleteMapping("/{id}")
	@ResponseBody
	public String cancelOrder(@PathVariable Long id) {
		return orderService.cancelOrder(id);
	}
}