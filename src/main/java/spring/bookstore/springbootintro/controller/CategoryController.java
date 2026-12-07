package spring.bookstore.springbootintro.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import spring.bookstore.springbootintro.dto.request.CreateCategoryRequestDto;
import spring.bookstore.springbootintro.dto.response.BookDtoWithoutCategoryIds;
import spring.bookstore.springbootintro.dto.response.CategoryDto;
import spring.bookstore.springbootintro.service.category.CategoryService;

@Tag(
        name = "Category management",
        description = "Endpoints for managing categories"
)
@RequiredArgsConstructor
@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create a new category",
            description = "Create a new category"
    )
    public CategoryDto createCategory(
            @RequestBody @Valid CreateCategoryRequestDto createCategoryRequestDto
    ) {
        return categoryService.save(createCategoryRequestDto);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER')")
    @Operation(
            summary = "Get category by id",
            description = "Get category by id"
    )
    public CategoryDto getCategoryById(@PathVariable Long id) {
        return categoryService.getById(id);
    }
    
    @GetMapping
    @PreAuthorize("hasRole('USER')")
    @Operation(
            summary = "Get all categories",
            description = "Get list of all categories"
    )
    public Page<CategoryDto> getAll(Pageable pageable) {
        return categoryService.findAll(pageable);
    }

    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete category",
            description = "Delete category by id"
    )
    public void deleteCategoryById(@PathVariable Long id) {
        categoryService.deleteCategoryById(id);
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Update category",
            description = "Update category information by id"
    )
    public CategoryDto updateCategoryById(
            @PathVariable Long id,
            @RequestBody @Valid CreateCategoryRequestDto createCategoryRequestDto
    ) {
        return categoryService.updateById(id, createCategoryRequestDto);
    }

    @GetMapping("/{id}/books")
    @PreAuthorize("hasRole('USER')")
    @Operation(
            summary = "Get books by category id",
            description = "Return list of books with specific category"
    )
    public Page<BookDtoWithoutCategoryIds> getBooksByCategoryId(@PathVariable @Valid Long id,
                                                                Pageable pageable) {
        return categoryService.getBooksByCategoryId(id, pageable);
    }
}
