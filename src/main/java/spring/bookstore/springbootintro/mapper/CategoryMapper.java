package spring.bookstore.springbootintro.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import spring.bookstore.springbootintro.dto.request.CreateCategoryRequestDto;
import spring.bookstore.springbootintro.dto.response.CategoryDto;
import spring.bookstore.springbootintro.model.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryDto toCategoryDto(Category category);

    Category toModel(CreateCategoryRequestDto requestCategoryDto);

    void updateCategoryFromCreateCategoryRequestDto(CreateCategoryRequestDto requestCategoryDto,
                                                    @MappingTarget Category category);
}
