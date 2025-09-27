package com.example.blog_app_apis.Controllers;

import com.example.blog_app_apis.Exceptions.ResourcenotfoundException;
import com.example.blog_app_apis.Payloads.ApiResponse;
import com.example.blog_app_apis.Payloads.CategoryDTO;
import com.example.blog_app_apis.Services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("api/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping("/")
    public ResponseEntity<CategoryDTO> createCategory(@Valid  @RequestBody CategoryDTO categoryDTO){
        CategoryDTO category = categoryService.createCategory(categoryDTO);
        return ResponseEntity.ok(category);
    }
    @PutMapping("/{cid}")
    public ResponseEntity<CategoryDTO> updateCategory(@Valid @RequestBody CategoryDTO categoryDTO,@PathVariable Integer cid) throws ResourcenotfoundException {
        CategoryDTO categoryDTO1 = categoryService.updateCategory(categoryDTO, cid);
        return ResponseEntity.ok(categoryDTO1);
    }
    @GetMapping("/{cid}")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Integer cid) throws ResourcenotfoundException {
        CategoryDTO categoryById = categoryService.getCategoryById(cid);
        return new ResponseEntity<>(categoryById, HttpStatus.OK);
    }
    @GetMapping("/")
    public ResponseEntity<List<CategoryDTO>> getAllCategories(){
        List<CategoryDTO> categoryDTOS = categoryService.geAllCategories();
        return new ResponseEntity<>(categoryDTOS, HttpStatus.OK);
    }
    @DeleteMapping("/{cid}")
    public ResponseEntity<ApiResponse> deleteCategory(@PathVariable Integer cid) throws ResourcenotfoundException {
        categoryService.deleteCategory(cid);
        return new ResponseEntity<>(new ApiResponse("Category Deleted Successfully",true), HttpStatus.OK);
    }
}
