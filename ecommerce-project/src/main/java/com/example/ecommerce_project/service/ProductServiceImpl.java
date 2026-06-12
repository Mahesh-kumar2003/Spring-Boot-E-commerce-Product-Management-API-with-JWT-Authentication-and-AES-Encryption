package com.example.ecommerce_project.service;

import com.example.ecommerce_project.daoservice.ProductDaoService;
import com.example.ecommerce_project.exceptions.CustomException;
import com.example.ecommerce_project.exceptions.CustomSqlException;
import com.example.ecommerce_project.exceptions.UnExceptedException;
import com.example.ecommerce_project.model.ProductRequest;
import com.example.ecommerce_project.model.ServiceResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Locale;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductDaoService productDaoService;

    public ProductServiceImpl(ProductDaoService productDaoService){
        this.productDaoService=productDaoService;
    }

    @Override
    public ServiceResponse CreateOrUpdate(ProductRequest model, Locale locale){
        try{
            return productDaoService.CreateOrUpdate(model , locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse ViewProducts(ProductRequest model, Locale locale){
        try{
            return productDaoService.ViewProducts(model,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse DeleteProduct(ProductRequest model, Locale locale){
        try{
            return productDaoService.DeleteProduct(model,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse ToggleAvailability(ProductRequest model, Locale locale){
        try{
            return productDaoService.ToggleAvailability(model,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse UploadImage(Integer id, MultipartFile image, Locale locale){
        try{
            return productDaoService.UploadImage(id,image,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse ViewImage(ProductRequest model, Locale locale){
        try{
            return productDaoService.ViewImage(model,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }

    @Override
    public ServiceResponse DeleteImage(ProductRequest model, Locale locale){
        try{
            return productDaoService.DeleteImage(model,locale);
        }catch(CustomException e){
            throw new CustomException(e.getMessage());
        }catch(CustomSqlException e){
            throw new CustomSqlException(e.getMessage());
        }catch(Exception e){
            throw new UnExceptedException(e.getMessage());
        }
    }


}
