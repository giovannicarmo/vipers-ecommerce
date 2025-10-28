package com.vipers.ecommerce.presentation.mapper;

import com.vipers.ecommerce.application.dto.CustomerDto;
import com.vipers.ecommerce.domain.model.Customer;
import org.springframework.stereotype.Component;

/**
 * Mapper between Customer domain model and CustomerDto.
 */
@Component
public class CustomerDtoMapper {
    
    public CustomerDto toDto(Customer domain) {
        if (domain == null) {
            return null;
        }
        
        return new CustomerDto(
            domain.getId(),
            domain.getName(),
            domain.getEmail()
        );
    }
    
    public Customer toDomain(CustomerDto dto) {
        if (dto == null) {
            return null;
        }
        
        return Customer.createNew(dto.name(), dto.email());
    }
}
