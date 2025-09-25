package com.example.demo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ItemController {
    @GetMapping("/")
    public String listItems(Model model) {
        List<Items> items = new ArrayList<>();
            items.add(new Items(1L, "Legion 5 Pro", "32 GB RAM 1024 GB SSD amd Ryzen 9", 1699.99));
            items.add(new Items(2L, "Asus TUF Gaming A16", "16 GB RAM 512 GB SSD amd Ryzen 5", 969.99));
            items.add(new Items(3L, "MSI Modern 15", "16 GB RAM 512 GB SSD intel core i3", 419.99));
            items.add(new Items(4L, "MacBook Air 15", "24 GB RAM 512 GB SSD Apple M4", 1399.99));
            items.add(new Items(5L, "Dell Inspiron 14 Plus", "32 GB RAM 2 TB SSD  Intel Core Ultra 7", 899.99));
            items.add(new Items(6L, "Acer Nitro V", "16 GB RAM 512 GB SSD  Intel Core i7", 799.99));
        model.addAttribute("items", items);
        return "index";
    }
}