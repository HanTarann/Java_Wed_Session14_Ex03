package ra.edu.session14_ex03.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.session14_ex03.service.FlashSaleService;

@RestController
@RequestMapping("/flash-sale")
public class FlashSaleController {
    @Autowired
    private FlashSaleService service;

    @GetMapping("/buy")
    public String buy(@RequestParam Long productId, @RequestParam int quantity) {
        return service.buyProduct(productId, quantity);
    }
}