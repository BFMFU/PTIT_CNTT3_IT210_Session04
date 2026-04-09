package app.product.session04.controller;

import app.product.session04.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai3/orders")
public class LegacyController {

	private final OrderService orderService;

	@Autowired
	public LegacyController(OrderService orderService) {
		this.orderService = orderService;
	}
	@GetMapping("/{id}")
	@ResponseBody
	public String getOrderById(@PathVariable Long id) {
		return "Chi tiet don hang so " + id;
	}
}