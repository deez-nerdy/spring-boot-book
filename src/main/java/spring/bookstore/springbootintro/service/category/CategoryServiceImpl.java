package spring.bookstore.springbootintro.service.category;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.bookstore.springbootintro.dto.request.CreateCategoryRequestDto;
import spring.bookstore.springbootintro.dto.response.BookDtoWithoutCategoryIds;
import spring.bookstore.springbootintro.dto.response.CategoryDto;
import spring.bookstore.springbootintro.exception.EntityNotFoundException;
import spring.bookstore.springbootintro.mapper.BookMapper;
import spring.bookstore.springbootintro.mapper.CategoryMapper;
import spring.bookstore.springbootintro.model.Category;
import spring.bookstore.springbootintro.repository.book.BookRepository;
import spring.bookstore.springbootintro.repository.category.CategoryRepository;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Transactional(readOnly = true)
    @Override
    public Page<CategoryDto> findAll(Pageable pageable) {
        return categoryRepository.findAll(pageable)
                .map(categoryMapper::toCategoryDto);
    }

    @Transactional(readOnly = true)
    @Override
    public CategoryDto getById(Long id) {
        return categoryMapper.toCategoryDto(
                categoryRepository.findById(id)
                .orElseThrow(
                        () -> new EntityNotFoundException("Cant find category with id: " + id)
                )
        );
    }

    @Transactional
    @Override
    public CategoryDto save(CreateCategoryRequestDto createCategoryRequestDto) {
        Category category = categoryRepository.save(
                categoryMapper.toModel(createCategoryRequestDto)
        );
        return categoryMapper.toCategoryDto(category);
    }

    @Transactional
    @Override
    public CategoryDto updateById(Long id, CreateCategoryRequestDto createCategoryRequestDto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(
                        () -> new EntityNotFoundException("Cant find category with id: " + id)
                );
        categoryMapper.updateCategoryFromCreateCategoryRequestDto(
                createCategoryRequestDto,
                category
        );
        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toCategoryDto(savedCategory);
    }

    @Transactional
    @Override
    public void deleteCategoryById(Long id) {
        categoryRepository.deleteById(id);
    }

    @Transactional
    @Override
    public Page<BookDtoWithoutCategoryIds> getBooksByCategoryId(Long id, Pageable pageable) {
        return bookRepository.findAllByCategories_Id(id, pageable)
                .map(bookMapper::toBookDtoWithoutCategoryIds);
    }
}
