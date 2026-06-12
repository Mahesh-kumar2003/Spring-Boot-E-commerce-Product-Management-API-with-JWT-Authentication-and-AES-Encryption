package com.example.ecommerce_project.service;

import com.example.ecommerce_project.daoservice.CategoryDaoService;
import com.example.ecommerce_project.exceptions.CustomException;
import com.example.ecommerce_project.exceptions.CustomSqlException;
import com.example.ecommerce_project.exceptions.UnExceptedException;
import com.example.ecommerce_project.model.CategoryRequest;
import com.example.ecommerce_project.model.ServiceResponse;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryDaoService categoryDaoService;

    public CategoryServiceImpl(CategoryDaoService categoryDaoService){
        this.categoryDaoService=categoryDaoService;
    }

    @Override
    public ServiceResponse CreateOrUpdate(CategoryRequest model, Locale locale){
        try{
            return categoryDaoService.CreateOrUpdate(model , locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse ViewCategories(CategoryRequest model, Locale locale){
        try{
            return categoryDaoService.ViewCategories(model , locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse DeleteCategory(CategoryRequest model, Locale locale){
        try{
            return categoryDaoService.DeleteCategory(model , locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse GetStats(Locale locale){
        try{
            return categoryDaoService.GetStats(locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }


}
