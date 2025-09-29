package com.developer.shoppingKart.controller;

import com.developer.shoppingKart.dto.CategoryDTO;
import com.developer.shoppingKart.dto.MemberDto;
import com.developer.shoppingKart.dto.OrderDto;
import com.developer.shoppingKart.dto.ProductDto;
import com.developer.shoppingKart.service.CategoryService;
import com.developer.shoppingKart.service.MemberService;
import com.developer.shoppingKart.service.OrderService;
import com.developer.shoppingKart.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
public class Controller {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @PostMapping("/categories/add")
    public ResponseEntity<String> addCategory(@RequestBody CategoryDTO categoryDTO) {
        categoryService.addCategory(categoryDTO);
        return new ResponseEntity<>("Category added successfully", HttpStatus.CREATED);
    }

    @PostMapping("/member/add")
    public ResponseEntity<String> addMember(@RequestBody MemberDto memberDto) {
        memberService.addMember(memberDto);
        return new ResponseEntity<>("Member added successfully", HttpStatus.CREATED);
    }

    @PostMapping("/products/add")
    public ResponseEntity<String> addProduct(@RequestBody ProductDto productDto) {
        productService.addProduct(productDto);
        return new ResponseEntity<>("Product added successfully", HttpStatus.CREATED);
    }

    @PostMapping("/orders/place")
    public ResponseEntity<String> placeOrder(@RequestBody OrderDto orderDto) {
        orderService.placeOrder(orderDto);
        return new ResponseEntity<>("Order placed successfully", HttpStatus.CREATED);
    }

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryDTO>> getAllCategories() {
        List<CategoryDTO> categories = categoryService.getAllCategories();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/members")
    public ResponseEntity<List<MemberDto>> getAllMembers() {
        List<MemberDto> members = memberService.getAllMembers();
        return new ResponseEntity<>(members, HttpStatus.OK);
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        List<ProductDto> products = productService.getAllProducts();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}