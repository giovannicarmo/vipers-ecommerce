package main.java.com.vipers.ecommerce.presentation.controller;

import com.vipers.ecommerce.application.dto.CustomerDto;
import com.vipers.ecommerce.application.usecase.customer.CreateCustomerUseCase;
import com.vipers.ecommerce.application.usecase.customer.GetAllCustomersUseCase;
import com.vipers.ecommerce.application.usecase.customer.GetCustomerUseCase;
import com.vipers.ecommerce.application.usecase.customer.LoginOrRegisterCustomerUseCase;
import com.vipers.ecommerce.presentation.mapper.CustomerDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Customer operations.
 */
@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
@Tag(name = "Customer", description = "Customer management endpoints")
public class CustomerController {

  private final CreateCustomerUseCase createCustomerUseCase;
  private final GetCustomerUseCase getCustomerUseCase;
  private final GetAllCustomersUseCase getAllCustomersUseCase;
  private final LoginOrRegisterCustomerUseCase loginOrRegisterUseCase;
  private final CustomerDtoMapper mapper;

  @PostMapping
  @Operation(summary = "Create a new customer")
  public ResponseEntity<CustomerDto> create(@RequestBody @Valid CustomerDto dto) {
    var customer = createCustomerUseCase.execute(dto.name(), dto.email());
    return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDto(customer));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get customer by ID")
  public ResponseEntity<CustomerDto> getById(@PathVariable Integer id) {
    var customer = getCustomerUseCase.execute(id);
    return ResponseEntity.ok(mapper.toDto(customer));
  }

  @GetMapping
  @Operation(summary = "Get all customers")
  public ResponseEntity<List<CustomerDto>> getAll() {
    var customers = getAllCustomersUseCase.execute();
    var dtos = customers.stream().map(customer -> mapper.toDto(customer)).toList();
    return ResponseEntity.ok(dtos);
  }

  @PostMapping("/login")
  @Operation(summary = "Login or register customer")
  public ResponseEntity<CustomerDto> loginOrRegister(@RequestBody @Valid CustomerDto dto) {
    var customer = loginOrRegisterUseCase.execute(dto.name(), dto.email());
    return ResponseEntity.ok(mapper.toDto(customer));
  }
}
