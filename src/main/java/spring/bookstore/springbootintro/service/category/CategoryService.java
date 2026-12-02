package spring.bookstore.springbootintro.service.category;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import spring.bookstore.springbootintro.dto.request.CreateCategoryRequestDto;
import spring.bookstore.springbootintro.dto.response.BookDtoWithoutCategoryIds;
import spring.bookstore.springbootintro.dto.response.CategoryDto;

public interface CategoryService {
    Page<CategoryDto> findAll(Pageable pageable);

    CategoryDto getById(Long id);

    CategoryDto save(CreateCategoryRequestDto createCategoryRequestDto);

    CategoryDto updateById(Long id, CreateCategoryRequestDto createCategoryRequestDto);

    void deleteCategoryById(Long id);

    Page<BookDtoWithoutCategoryIds> getBooksByCategoryId(Long id, Pageable pageable);
}
