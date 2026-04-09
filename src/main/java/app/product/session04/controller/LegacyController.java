package app.product.session04.controller;

import app.product.session04.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai2/menu")
public class LegacyController {

	private final OrderService orderService;

	@Autowired
	public LegacyController(OrderService orderService) {
		this.orderService = orderService;
	}

	@GetMapping
	@ResponseBody
	public String getAllOrders() {
		return orderService.getAllOrders();
	}

	@GetMapping("/{id}")
	@ResponseBody
	public String getOrderById(@PathVariable Long id) {
		return orderService.getOrderById(id);
	}

	@PostMapping
	@ResponseBody
	public String createOrder() {
		return "Tao don hang moi thanh cong!";
	}
	@GetMapping("/bai2/menu")
	@ResponseBody
	public String getMenu(
			@RequestParam(value = "category", required = false, defaultValue = "chay") String category) {

		return "Menu loai: " + category;
	}
}