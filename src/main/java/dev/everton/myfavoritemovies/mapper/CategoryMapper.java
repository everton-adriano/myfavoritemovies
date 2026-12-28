package dev.everton.myfavoritemovies.mapper;

import dev.everton.myfavoritemovies.controller.request.CategoryRequest;
import dev.everton.myfavoritemovies.controller.response.CategoryResponse;
import dev.everton.myfavoritemovies.entity.Category;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {
    public static Category toCategory(CategoryRequest categoryRequest){
       return Category
               .builder()
               .name(categoryRequest.name())
               .build();
    }
    
    public static CategoryResponse toCategoryresponse(Category category){
        return CategoryResponse
                .builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }
}
