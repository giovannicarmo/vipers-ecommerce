using AutoMapper;
using MediatR;
using VipersEcommerce.Application.Customers.DTOs;
using VipersEcommerce.Domain.Common;
using VipersEcommerce.Domain.Repositories;

namespace VipersEcommerce.Application.Customers.Queries.GetCustomerById;

public class GetCustomerByIdQueryHandler : IRequestHandler<GetCustomerByIdQuery, Result<CustomerDto>>
{
    private readonly ICustomerRepository _customerRepository;
    private readonly IMapper _mapper;

    public GetCustomerByIdQueryHandler(ICustomerRepository customerRepository, IMapper mapper)
    {
        _customerRepository = customerRepository;
        _mapper = mapper;
    }

    public async Task<Result<CustomerDto>> Handle(GetCustomerByIdQuery request, CancellationToken cancellationToken)
    {
        var customer = await _customerRepository.GetByIdAsync(request.Id);

        if (customer == null)
        {
            return Result<CustomerDto>.Failure($"Customer with ID {request.Id} not found", ResultErrorType.NotFound);
        }

        return Result<CustomerDto>.Success(_mapper.Map<CustomerDto>(customer));
    }
}
