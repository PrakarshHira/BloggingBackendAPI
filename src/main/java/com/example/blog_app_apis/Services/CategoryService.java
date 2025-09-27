package com.example.blog_app_apis.Services;

import com.example.blog_app_apis.Entity.Category;
import com.example.blog_app_apis.Exceptions.ResourcenotfoundException;
import com.example.blog_app_apis.Payloads.CategoryDTO;
import com.example.blog_app_apis.Repository.CategoryRepo;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private CategoryRepo categoryRepo;
    // methods for category service
    // createCategory
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Category category = modelMapper.map(categoryDTO, Category.class);
        Category save = categoryRepo.save(category);
        return modelMapper.map(save, CategoryDTO.class);
    }
    // updateCategory
    public CategoryDTO updateCategory(CategoryDTO categoryDTO,Integer cid) throws ResourcenotfoundException {
        Category category = categoryRepo.findById(cid).orElseThrow(() -> new ResourcenotfoundException("Category", "id", cid));
        category.setCategoryTitle(categoryDTO.getCategoryTitle());
        category.setCategoryDescription(categoryDTO.getCategoryDescription());
        Category updatedCategory = categoryRepo.save(category);
        CategoryDTO category1 = modelMapper.map(updatedCategory, CategoryDTO.class);
        return category1;
    }
    public CategoryDTO getCategoryById(Integer cid) throws ResourcenotfoundException {
        Category category = categoryRepo.findById(cid).orElseThrow(() -> new ResourcenotfoundException("Category", "id", cid));
        return modelMapper.map(category, CategoryDTO.class);
    }
    public List<CategoryDTO> geAllCategories(){
        List<Category> all = categoryRepo.findAll();
        return all.stream().map(category -> modelMapper.map(category, CategoryDTO.class)).collect(Collectors.toList());
    }

    public void deleteCategory(Integer cid) {
        categoryRepo.deleteById(cid);
    }
}
