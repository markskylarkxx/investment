package customers;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * rpc DeleteAccount(DeleteAccountRequest) returns (Empty) {}
 * rpc EditAccount(EditAccountRequest) returns (Empty) {}
 * rpc GetAccount(GetAccountRequest) returns (GetAccountResponse) {}
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: customers.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class CustomerServiceGrpc {

  private CustomerServiceGrpc() {}

  public static final String SERVICE_NAME = "customers.CustomerService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<customers.Customers.CreateCustomerRequest,
      customers.Customers.CreateCustomerResponse> getCreateCustomerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCustomer",
      requestType = customers.Customers.CreateCustomerRequest.class,
      responseType = customers.Customers.CreateCustomerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.CreateCustomerRequest,
      customers.Customers.CreateCustomerResponse> getCreateCustomerMethod() {
    io.grpc.MethodDescriptor<customers.Customers.CreateCustomerRequest, customers.Customers.CreateCustomerResponse> getCreateCustomerMethod;
    if ((getCreateCustomerMethod = CustomerServiceGrpc.getCreateCustomerMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getCreateCustomerMethod = CustomerServiceGrpc.getCreateCustomerMethod) == null) {
          CustomerServiceGrpc.getCreateCustomerMethod = getCreateCustomerMethod =
              io.grpc.MethodDescriptor.<customers.Customers.CreateCustomerRequest, customers.Customers.CreateCustomerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCustomer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.CreateCustomerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.CreateCustomerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("CreateCustomer"))
              .build();
        }
      }
    }
    return getCreateCustomerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.UpdateCustomerRequest,
      customers.Customers.Empty> getUpdateCustomerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateCustomer",
      requestType = customers.Customers.UpdateCustomerRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.UpdateCustomerRequest,
      customers.Customers.Empty> getUpdateCustomerMethod() {
    io.grpc.MethodDescriptor<customers.Customers.UpdateCustomerRequest, customers.Customers.Empty> getUpdateCustomerMethod;
    if ((getUpdateCustomerMethod = CustomerServiceGrpc.getUpdateCustomerMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getUpdateCustomerMethod = CustomerServiceGrpc.getUpdateCustomerMethod) == null) {
          CustomerServiceGrpc.getUpdateCustomerMethod = getUpdateCustomerMethod =
              io.grpc.MethodDescriptor.<customers.Customers.UpdateCustomerRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateCustomer"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.UpdateCustomerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("UpdateCustomer"))
              .build();
        }
      }
    }
    return getUpdateCustomerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.GetCustomerByPhoneRequest,
      customers.Customers.GetCustomerResponse> getGetCustomerByPhoneMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCustomerByPhone",
      requestType = customers.Customers.GetCustomerByPhoneRequest.class,
      responseType = customers.Customers.GetCustomerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.GetCustomerByPhoneRequest,
      customers.Customers.GetCustomerResponse> getGetCustomerByPhoneMethod() {
    io.grpc.MethodDescriptor<customers.Customers.GetCustomerByPhoneRequest, customers.Customers.GetCustomerResponse> getGetCustomerByPhoneMethod;
    if ((getGetCustomerByPhoneMethod = CustomerServiceGrpc.getGetCustomerByPhoneMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getGetCustomerByPhoneMethod = CustomerServiceGrpc.getGetCustomerByPhoneMethod) == null) {
          CustomerServiceGrpc.getGetCustomerByPhoneMethod = getGetCustomerByPhoneMethod =
              io.grpc.MethodDescriptor.<customers.Customers.GetCustomerByPhoneRequest, customers.Customers.GetCustomerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCustomerByPhone"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCustomerByPhoneRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCustomerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("GetCustomerByPhone"))
              .build();
        }
      }
    }
    return getGetCustomerByPhoneMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.GetCustomerByAccountRequest,
      customers.Customers.GetCustomerByAccountResponse> getGetCustomerByAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCustomerByAccount",
      requestType = customers.Customers.GetCustomerByAccountRequest.class,
      responseType = customers.Customers.GetCustomerByAccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.GetCustomerByAccountRequest,
      customers.Customers.GetCustomerByAccountResponse> getGetCustomerByAccountMethod() {
    io.grpc.MethodDescriptor<customers.Customers.GetCustomerByAccountRequest, customers.Customers.GetCustomerByAccountResponse> getGetCustomerByAccountMethod;
    if ((getGetCustomerByAccountMethod = CustomerServiceGrpc.getGetCustomerByAccountMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getGetCustomerByAccountMethod = CustomerServiceGrpc.getGetCustomerByAccountMethod) == null) {
          CustomerServiceGrpc.getGetCustomerByAccountMethod = getGetCustomerByAccountMethod =
              io.grpc.MethodDescriptor.<customers.Customers.GetCustomerByAccountRequest, customers.Customers.GetCustomerByAccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCustomerByAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCustomerByAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCustomerByAccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("GetCustomerByAccount"))
              .build();
        }
      }
    }
    return getGetCustomerByAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.GetCustomerByIdRequest,
      customers.Customers.GetCustomerResponse> getGetCustomerByIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCustomerById",
      requestType = customers.Customers.GetCustomerByIdRequest.class,
      responseType = customers.Customers.GetCustomerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.GetCustomerByIdRequest,
      customers.Customers.GetCustomerResponse> getGetCustomerByIdMethod() {
    io.grpc.MethodDescriptor<customers.Customers.GetCustomerByIdRequest, customers.Customers.GetCustomerResponse> getGetCustomerByIdMethod;
    if ((getGetCustomerByIdMethod = CustomerServiceGrpc.getGetCustomerByIdMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getGetCustomerByIdMethod = CustomerServiceGrpc.getGetCustomerByIdMethod) == null) {
          CustomerServiceGrpc.getGetCustomerByIdMethod = getGetCustomerByIdMethod =
              io.grpc.MethodDescriptor.<customers.Customers.GetCustomerByIdRequest, customers.Customers.GetCustomerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCustomerById"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCustomerByIdRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCustomerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("GetCustomerById"))
              .build();
        }
      }
    }
    return getGetCustomerByIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.GetCustomersRequest,
      customers.Customers.GetCustomersResponse> getGetCustomersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCustomers",
      requestType = customers.Customers.GetCustomersRequest.class,
      responseType = customers.Customers.GetCustomersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.GetCustomersRequest,
      customers.Customers.GetCustomersResponse> getGetCustomersMethod() {
    io.grpc.MethodDescriptor<customers.Customers.GetCustomersRequest, customers.Customers.GetCustomersResponse> getGetCustomersMethod;
    if ((getGetCustomersMethod = CustomerServiceGrpc.getGetCustomersMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getGetCustomersMethod = CustomerServiceGrpc.getGetCustomersMethod) == null) {
          CustomerServiceGrpc.getGetCustomersMethod = getGetCustomersMethod =
              io.grpc.MethodDescriptor.<customers.Customers.GetCustomersRequest, customers.Customers.GetCustomersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCustomers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCustomersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCustomersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("GetCustomers"))
              .build();
        }
      }
    }
    return getGetCustomersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.revokeCustomerAccessRequest,
      customers.Customers.Empty> getRevokeCustomerAccessMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RevokeCustomerAccess",
      requestType = customers.Customers.revokeCustomerAccessRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.revokeCustomerAccessRequest,
      customers.Customers.Empty> getRevokeCustomerAccessMethod() {
    io.grpc.MethodDescriptor<customers.Customers.revokeCustomerAccessRequest, customers.Customers.Empty> getRevokeCustomerAccessMethod;
    if ((getRevokeCustomerAccessMethod = CustomerServiceGrpc.getRevokeCustomerAccessMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getRevokeCustomerAccessMethod = CustomerServiceGrpc.getRevokeCustomerAccessMethod) == null) {
          CustomerServiceGrpc.getRevokeCustomerAccessMethod = getRevokeCustomerAccessMethod =
              io.grpc.MethodDescriptor.<customers.Customers.revokeCustomerAccessRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RevokeCustomerAccess"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.revokeCustomerAccessRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("RevokeCustomerAccess"))
              .build();
        }
      }
    }
    return getRevokeCustomerAccessMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.NameEnquiryRequest,
      customers.Customers.NameEnquiryResponse> getNameEnquiryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "NameEnquiry",
      requestType = customers.Customers.NameEnquiryRequest.class,
      responseType = customers.Customers.NameEnquiryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.NameEnquiryRequest,
      customers.Customers.NameEnquiryResponse> getNameEnquiryMethod() {
    io.grpc.MethodDescriptor<customers.Customers.NameEnquiryRequest, customers.Customers.NameEnquiryResponse> getNameEnquiryMethod;
    if ((getNameEnquiryMethod = CustomerServiceGrpc.getNameEnquiryMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getNameEnquiryMethod = CustomerServiceGrpc.getNameEnquiryMethod) == null) {
          CustomerServiceGrpc.getNameEnquiryMethod = getNameEnquiryMethod =
              io.grpc.MethodDescriptor.<customers.Customers.NameEnquiryRequest, customers.Customers.NameEnquiryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "NameEnquiry"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.NameEnquiryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.NameEnquiryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("NameEnquiry"))
              .build();
        }
      }
    }
    return getNameEnquiryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.KycAddressApprovalRequest,
      customers.Customers.Empty> getKycAddressApprovalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "KycAddressApproval",
      requestType = customers.Customers.KycAddressApprovalRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.KycAddressApprovalRequest,
      customers.Customers.Empty> getKycAddressApprovalMethod() {
    io.grpc.MethodDescriptor<customers.Customers.KycAddressApprovalRequest, customers.Customers.Empty> getKycAddressApprovalMethod;
    if ((getKycAddressApprovalMethod = CustomerServiceGrpc.getKycAddressApprovalMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getKycAddressApprovalMethod = CustomerServiceGrpc.getKycAddressApprovalMethod) == null) {
          CustomerServiceGrpc.getKycAddressApprovalMethod = getKycAddressApprovalMethod =
              io.grpc.MethodDescriptor.<customers.Customers.KycAddressApprovalRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "KycAddressApproval"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.KycAddressApprovalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("KycAddressApproval"))
              .build();
        }
      }
    }
    return getKycAddressApprovalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.RejectKycAddressRequest,
      customers.Customers.Empty> getRejectKycAddressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RejectKycAddress",
      requestType = customers.Customers.RejectKycAddressRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.RejectKycAddressRequest,
      customers.Customers.Empty> getRejectKycAddressMethod() {
    io.grpc.MethodDescriptor<customers.Customers.RejectKycAddressRequest, customers.Customers.Empty> getRejectKycAddressMethod;
    if ((getRejectKycAddressMethod = CustomerServiceGrpc.getRejectKycAddressMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getRejectKycAddressMethod = CustomerServiceGrpc.getRejectKycAddressMethod) == null) {
          CustomerServiceGrpc.getRejectKycAddressMethod = getRejectKycAddressMethod =
              io.grpc.MethodDescriptor.<customers.Customers.RejectKycAddressRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RejectKycAddress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.RejectKycAddressRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("RejectKycAddress"))
              .build();
        }
      }
    }
    return getRejectKycAddressMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.RejectKycDocRequest,
      customers.Customers.Empty> getRejectKycDocumentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RejectKycDocument",
      requestType = customers.Customers.RejectKycDocRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.RejectKycDocRequest,
      customers.Customers.Empty> getRejectKycDocumentMethod() {
    io.grpc.MethodDescriptor<customers.Customers.RejectKycDocRequest, customers.Customers.Empty> getRejectKycDocumentMethod;
    if ((getRejectKycDocumentMethod = CustomerServiceGrpc.getRejectKycDocumentMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getRejectKycDocumentMethod = CustomerServiceGrpc.getRejectKycDocumentMethod) == null) {
          CustomerServiceGrpc.getRejectKycDocumentMethod = getRejectKycDocumentMethod =
              io.grpc.MethodDescriptor.<customers.Customers.RejectKycDocRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RejectKycDocument"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.RejectKycDocRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("RejectKycDocument"))
              .build();
        }
      }
    }
    return getRejectKycDocumentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.GetAddressRequest,
      customers.Customers.GetAddressResponse> getGetAddressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAddress",
      requestType = customers.Customers.GetAddressRequest.class,
      responseType = customers.Customers.GetAddressResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.GetAddressRequest,
      customers.Customers.GetAddressResponse> getGetAddressMethod() {
    io.grpc.MethodDescriptor<customers.Customers.GetAddressRequest, customers.Customers.GetAddressResponse> getGetAddressMethod;
    if ((getGetAddressMethod = CustomerServiceGrpc.getGetAddressMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getGetAddressMethod = CustomerServiceGrpc.getGetAddressMethod) == null) {
          CustomerServiceGrpc.getGetAddressMethod = getGetAddressMethod =
              io.grpc.MethodDescriptor.<customers.Customers.GetAddressRequest, customers.Customers.GetAddressResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAddress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetAddressRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetAddressResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("GetAddress"))
              .build();
        }
      }
    }
    return getGetAddressMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.UpdateAddressRequest,
      customers.Customers.Empty> getUpdateAddressMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateAddress",
      requestType = customers.Customers.UpdateAddressRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.UpdateAddressRequest,
      customers.Customers.Empty> getUpdateAddressMethod() {
    io.grpc.MethodDescriptor<customers.Customers.UpdateAddressRequest, customers.Customers.Empty> getUpdateAddressMethod;
    if ((getUpdateAddressMethod = CustomerServiceGrpc.getUpdateAddressMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getUpdateAddressMethod = CustomerServiceGrpc.getUpdateAddressMethod) == null) {
          CustomerServiceGrpc.getUpdateAddressMethod = getUpdateAddressMethod =
              io.grpc.MethodDescriptor.<customers.Customers.UpdateAddressRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateAddress"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.UpdateAddressRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("UpdateAddress"))
              .build();
        }
      }
    }
    return getUpdateAddressMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.kycUpdateRequest,
      customers.Customers.Empty> getKycUpdateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "kycUpdate",
      requestType = customers.Customers.kycUpdateRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.kycUpdateRequest,
      customers.Customers.Empty> getKycUpdateMethod() {
    io.grpc.MethodDescriptor<customers.Customers.kycUpdateRequest, customers.Customers.Empty> getKycUpdateMethod;
    if ((getKycUpdateMethod = CustomerServiceGrpc.getKycUpdateMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getKycUpdateMethod = CustomerServiceGrpc.getKycUpdateMethod) == null) {
          CustomerServiceGrpc.getKycUpdateMethod = getKycUpdateMethod =
              io.grpc.MethodDescriptor.<customers.Customers.kycUpdateRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "kycUpdate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.kycUpdateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("kycUpdate"))
              .build();
        }
      }
    }
    return getKycUpdateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.Empty,
      customers.Customers.GetAccountNumbersResponse> getGetAccountNumbersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAccountNumbers",
      requestType = customers.Customers.Empty.class,
      responseType = customers.Customers.GetAccountNumbersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.Empty,
      customers.Customers.GetAccountNumbersResponse> getGetAccountNumbersMethod() {
    io.grpc.MethodDescriptor<customers.Customers.Empty, customers.Customers.GetAccountNumbersResponse> getGetAccountNumbersMethod;
    if ((getGetAccountNumbersMethod = CustomerServiceGrpc.getGetAccountNumbersMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getGetAccountNumbersMethod = CustomerServiceGrpc.getGetAccountNumbersMethod) == null) {
          CustomerServiceGrpc.getGetAccountNumbersMethod = getGetAccountNumbersMethod =
              io.grpc.MethodDescriptor.<customers.Customers.Empty, customers.Customers.GetAccountNumbersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAccountNumbers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetAccountNumbersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("GetAccountNumbers"))
              .build();
        }
      }
    }
    return getGetAccountNumbersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.GetKycDataRequest,
      customers.Customers.GetKycDataResponse> getGetKycDataMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetKycData",
      requestType = customers.Customers.GetKycDataRequest.class,
      responseType = customers.Customers.GetKycDataResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.GetKycDataRequest,
      customers.Customers.GetKycDataResponse> getGetKycDataMethod() {
    io.grpc.MethodDescriptor<customers.Customers.GetKycDataRequest, customers.Customers.GetKycDataResponse> getGetKycDataMethod;
    if ((getGetKycDataMethod = CustomerServiceGrpc.getGetKycDataMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getGetKycDataMethod = CustomerServiceGrpc.getGetKycDataMethod) == null) {
          CustomerServiceGrpc.getGetKycDataMethod = getGetKycDataMethod =
              io.grpc.MethodDescriptor.<customers.Customers.GetKycDataRequest, customers.Customers.GetKycDataResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetKycData"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetKycDataRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetKycDataResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("GetKycData"))
              .build();
        }
      }
    }
    return getGetKycDataMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.CreateCustomerProductRequest,
      customers.Customers.CreateCustomerProductResponse> getCreateCustomerProductMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCustomerProduct",
      requestType = customers.Customers.CreateCustomerProductRequest.class,
      responseType = customers.Customers.CreateCustomerProductResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.CreateCustomerProductRequest,
      customers.Customers.CreateCustomerProductResponse> getCreateCustomerProductMethod() {
    io.grpc.MethodDescriptor<customers.Customers.CreateCustomerProductRequest, customers.Customers.CreateCustomerProductResponse> getCreateCustomerProductMethod;
    if ((getCreateCustomerProductMethod = CustomerServiceGrpc.getCreateCustomerProductMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getCreateCustomerProductMethod = CustomerServiceGrpc.getCreateCustomerProductMethod) == null) {
          CustomerServiceGrpc.getCreateCustomerProductMethod = getCreateCustomerProductMethod =
              io.grpc.MethodDescriptor.<customers.Customers.CreateCustomerProductRequest, customers.Customers.CreateCustomerProductResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCustomerProduct"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.CreateCustomerProductRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.CreateCustomerProductResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("CreateCustomerProduct"))
              .build();
        }
      }
    }
    return getCreateCustomerProductMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.DeleteCustomerProductRequest,
      customers.Customers.Empty> getDeleteCustomerProductMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteCustomerProduct",
      requestType = customers.Customers.DeleteCustomerProductRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.DeleteCustomerProductRequest,
      customers.Customers.Empty> getDeleteCustomerProductMethod() {
    io.grpc.MethodDescriptor<customers.Customers.DeleteCustomerProductRequest, customers.Customers.Empty> getDeleteCustomerProductMethod;
    if ((getDeleteCustomerProductMethod = CustomerServiceGrpc.getDeleteCustomerProductMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getDeleteCustomerProductMethod = CustomerServiceGrpc.getDeleteCustomerProductMethod) == null) {
          CustomerServiceGrpc.getDeleteCustomerProductMethod = getDeleteCustomerProductMethod =
              io.grpc.MethodDescriptor.<customers.Customers.DeleteCustomerProductRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteCustomerProduct"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.DeleteCustomerProductRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("DeleteCustomerProduct"))
              .build();
        }
      }
    }
    return getDeleteCustomerProductMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.CreateCustomerProductRequest,
      customers.Customers.CreateCustomerProductResponse> getCreateCorporateCustomerProductMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCorporateCustomerProduct",
      requestType = customers.Customers.CreateCustomerProductRequest.class,
      responseType = customers.Customers.CreateCustomerProductResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.CreateCustomerProductRequest,
      customers.Customers.CreateCustomerProductResponse> getCreateCorporateCustomerProductMethod() {
    io.grpc.MethodDescriptor<customers.Customers.CreateCustomerProductRequest, customers.Customers.CreateCustomerProductResponse> getCreateCorporateCustomerProductMethod;
    if ((getCreateCorporateCustomerProductMethod = CustomerServiceGrpc.getCreateCorporateCustomerProductMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getCreateCorporateCustomerProductMethod = CustomerServiceGrpc.getCreateCorporateCustomerProductMethod) == null) {
          CustomerServiceGrpc.getCreateCorporateCustomerProductMethod = getCreateCorporateCustomerProductMethod =
              io.grpc.MethodDescriptor.<customers.Customers.CreateCustomerProductRequest, customers.Customers.CreateCustomerProductResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCorporateCustomerProduct"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.CreateCustomerProductRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.CreateCustomerProductResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("CreateCorporateCustomerProduct"))
              .build();
        }
      }
    }
    return getCreateCorporateCustomerProductMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.CreateCorporateAccountRequest,
      customers.Customers.CreateCustomerResponse> getCreateCorporateAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCorporateAccount",
      requestType = customers.Customers.CreateCorporateAccountRequest.class,
      responseType = customers.Customers.CreateCustomerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.CreateCorporateAccountRequest,
      customers.Customers.CreateCustomerResponse> getCreateCorporateAccountMethod() {
    io.grpc.MethodDescriptor<customers.Customers.CreateCorporateAccountRequest, customers.Customers.CreateCustomerResponse> getCreateCorporateAccountMethod;
    if ((getCreateCorporateAccountMethod = CustomerServiceGrpc.getCreateCorporateAccountMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getCreateCorporateAccountMethod = CustomerServiceGrpc.getCreateCorporateAccountMethod) == null) {
          CustomerServiceGrpc.getCreateCorporateAccountMethod = getCreateCorporateAccountMethod =
              io.grpc.MethodDescriptor.<customers.Customers.CreateCorporateAccountRequest, customers.Customers.CreateCustomerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCorporateAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.CreateCorporateAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.CreateCustomerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("CreateCorporateAccount"))
              .build();
        }
      }
    }
    return getCreateCorporateAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.ToggleProductStatusRequest,
      customers.Customers.Empty> getToggleProductStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ToggleProductStatus",
      requestType = customers.Customers.ToggleProductStatusRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.ToggleProductStatusRequest,
      customers.Customers.Empty> getToggleProductStatusMethod() {
    io.grpc.MethodDescriptor<customers.Customers.ToggleProductStatusRequest, customers.Customers.Empty> getToggleProductStatusMethod;
    if ((getToggleProductStatusMethod = CustomerServiceGrpc.getToggleProductStatusMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getToggleProductStatusMethod = CustomerServiceGrpc.getToggleProductStatusMethod) == null) {
          CustomerServiceGrpc.getToggleProductStatusMethod = getToggleProductStatusMethod =
              io.grpc.MethodDescriptor.<customers.Customers.ToggleProductStatusRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ToggleProductStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.ToggleProductStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("ToggleProductStatus"))
              .build();
        }
      }
    }
    return getToggleProductStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.GetCustomerByAccountRequest,
      customers.Customers.GetCorporateByAccountResponse> getGetCorporateCustomerByAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetCorporateCustomerByAccount",
      requestType = customers.Customers.GetCustomerByAccountRequest.class,
      responseType = customers.Customers.GetCorporateByAccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.GetCustomerByAccountRequest,
      customers.Customers.GetCorporateByAccountResponse> getGetCorporateCustomerByAccountMethod() {
    io.grpc.MethodDescriptor<customers.Customers.GetCustomerByAccountRequest, customers.Customers.GetCorporateByAccountResponse> getGetCorporateCustomerByAccountMethod;
    if ((getGetCorporateCustomerByAccountMethod = CustomerServiceGrpc.getGetCorporateCustomerByAccountMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getGetCorporateCustomerByAccountMethod = CustomerServiceGrpc.getGetCorporateCustomerByAccountMethod) == null) {
          CustomerServiceGrpc.getGetCorporateCustomerByAccountMethod = getGetCorporateCustomerByAccountMethod =
              io.grpc.MethodDescriptor.<customers.Customers.GetCustomerByAccountRequest, customers.Customers.GetCorporateByAccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCorporateCustomerByAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCustomerByAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.GetCorporateByAccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("GetCorporateCustomerByAccount"))
              .build();
        }
      }
    }
    return getGetCorporateCustomerByAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<customers.Customers.BaseUrlRequest,
      customers.Customers.Empty> getBaseUrlMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "BaseUrl",
      requestType = customers.Customers.BaseUrlRequest.class,
      responseType = customers.Customers.Empty.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<customers.Customers.BaseUrlRequest,
      customers.Customers.Empty> getBaseUrlMethod() {
    io.grpc.MethodDescriptor<customers.Customers.BaseUrlRequest, customers.Customers.Empty> getBaseUrlMethod;
    if ((getBaseUrlMethod = CustomerServiceGrpc.getBaseUrlMethod) == null) {
      synchronized (CustomerServiceGrpc.class) {
        if ((getBaseUrlMethod = CustomerServiceGrpc.getBaseUrlMethod) == null) {
          CustomerServiceGrpc.getBaseUrlMethod = getBaseUrlMethod =
              io.grpc.MethodDescriptor.<customers.Customers.BaseUrlRequest, customers.Customers.Empty>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "BaseUrl"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.BaseUrlRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  customers.Customers.Empty.getDefaultInstance()))
              .setSchemaDescriptor(new CustomerServiceMethodDescriptorSupplier("BaseUrl"))
              .build();
        }
      }
    }
    return getBaseUrlMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static CustomerServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CustomerServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CustomerServiceStub>() {
        @java.lang.Override
        public CustomerServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CustomerServiceStub(channel, callOptions);
        }
      };
    return CustomerServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static CustomerServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CustomerServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CustomerServiceBlockingStub>() {
        @java.lang.Override
        public CustomerServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CustomerServiceBlockingStub(channel, callOptions);
        }
      };
    return CustomerServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static CustomerServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<CustomerServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<CustomerServiceFutureStub>() {
        @java.lang.Override
        public CustomerServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new CustomerServiceFutureStub(channel, callOptions);
        }
      };
    return CustomerServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * rpc DeleteAccount(DeleteAccountRequest) returns (Empty) {}
   * rpc EditAccount(EditAccountRequest) returns (Empty) {}
   * rpc GetAccount(GetAccountRequest) returns (GetAccountResponse) {}
   * </pre>
   */
  public static abstract class CustomerServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void createCustomer(customers.Customers.CreateCustomerRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCustomerMethod(), responseObserver);
    }

    /**
     */
    public void updateCustomer(customers.Customers.UpdateCustomerRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateCustomerMethod(), responseObserver);
    }

    /**
     * <pre>
     * rpc GetCustomerById(GetCustomerByIdRequest) returns (GetCustomerResponse) {}
     * </pre>
     */
    public void getCustomerByPhone(customers.Customers.GetCustomerByPhoneRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCustomerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCustomerByPhoneMethod(), responseObserver);
    }

    /**
     */
    public void getCustomerByAccount(customers.Customers.GetCustomerByAccountRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCustomerByAccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCustomerByAccountMethod(), responseObserver);
    }

    /**
     */
    public void getCustomerById(customers.Customers.GetCustomerByIdRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCustomerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCustomerByIdMethod(), responseObserver);
    }

    /**
     */
    public void getCustomers(customers.Customers.GetCustomersRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCustomersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCustomersMethod(), responseObserver);
    }

    /**
     */
    public void revokeCustomerAccess(customers.Customers.revokeCustomerAccessRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRevokeCustomerAccessMethod(), responseObserver);
    }

    /**
     */
    public void nameEnquiry(customers.Customers.NameEnquiryRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.NameEnquiryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNameEnquiryMethod(), responseObserver);
    }

    /**
     */
    public void kycAddressApproval(customers.Customers.KycAddressApprovalRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getKycAddressApprovalMethod(), responseObserver);
    }

    /**
     * <pre>
     *  rpc KycDocApprovalRequest(KycDocApprovalRequest) returns (Empty) {}
     * </pre>
     */
    public void rejectKycAddress(customers.Customers.RejectKycAddressRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRejectKycAddressMethod(), responseObserver);
    }

    /**
     */
    public void rejectKycDocument(customers.Customers.RejectKycDocRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRejectKycDocumentMethod(), responseObserver);
    }

    /**
     */
    public void getAddress(customers.Customers.GetAddressRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetAddressResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAddressMethod(), responseObserver);
    }

    /**
     */
    public void updateAddress(customers.Customers.UpdateAddressRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateAddressMethod(), responseObserver);
    }

    /**
     */
    public void kycUpdate(customers.Customers.kycUpdateRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getKycUpdateMethod(), responseObserver);
    }

    /**
     */
    public void getAccountNumbers(customers.Customers.Empty request,
        io.grpc.stub.StreamObserver<customers.Customers.GetAccountNumbersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAccountNumbersMethod(), responseObserver);
    }

    /**
     */
    public void getKycData(customers.Customers.GetKycDataRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetKycDataResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetKycDataMethod(), responseObserver);
    }

    /**
     */
    public void createCustomerProduct(customers.Customers.CreateCustomerProductRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerProductResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCustomerProductMethod(), responseObserver);
    }

    /**
     */
    public void deleteCustomerProduct(customers.Customers.DeleteCustomerProductRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteCustomerProductMethod(), responseObserver);
    }

    /**
     */
    public void createCorporateCustomerProduct(customers.Customers.CreateCustomerProductRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerProductResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCorporateCustomerProductMethod(), responseObserver);
    }

    /**
     */
    public void createCorporateAccount(customers.Customers.CreateCorporateAccountRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCorporateAccountMethod(), responseObserver);
    }

    /**
     */
    public void toggleProductStatus(customers.Customers.ToggleProductStatusRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getToggleProductStatusMethod(), responseObserver);
    }

    /**
     */
    public void getCorporateCustomerByAccount(customers.Customers.GetCustomerByAccountRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCorporateByAccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCorporateCustomerByAccountMethod(), responseObserver);
    }

    /**
     */
    public void baseUrl(customers.Customers.BaseUrlRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBaseUrlMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getCreateCustomerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.CreateCustomerRequest,
                customers.Customers.CreateCustomerResponse>(
                  this, METHODID_CREATE_CUSTOMER)))
          .addMethod(
            getUpdateCustomerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.UpdateCustomerRequest,
                customers.Customers.Empty>(
                  this, METHODID_UPDATE_CUSTOMER)))
          .addMethod(
            getGetCustomerByPhoneMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.GetCustomerByPhoneRequest,
                customers.Customers.GetCustomerResponse>(
                  this, METHODID_GET_CUSTOMER_BY_PHONE)))
          .addMethod(
            getGetCustomerByAccountMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.GetCustomerByAccountRequest,
                customers.Customers.GetCustomerByAccountResponse>(
                  this, METHODID_GET_CUSTOMER_BY_ACCOUNT)))
          .addMethod(
            getGetCustomerByIdMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.GetCustomerByIdRequest,
                customers.Customers.GetCustomerResponse>(
                  this, METHODID_GET_CUSTOMER_BY_ID)))
          .addMethod(
            getGetCustomersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.GetCustomersRequest,
                customers.Customers.GetCustomersResponse>(
                  this, METHODID_GET_CUSTOMERS)))
          .addMethod(
            getRevokeCustomerAccessMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.revokeCustomerAccessRequest,
                customers.Customers.Empty>(
                  this, METHODID_REVOKE_CUSTOMER_ACCESS)))
          .addMethod(
            getNameEnquiryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.NameEnquiryRequest,
                customers.Customers.NameEnquiryResponse>(
                  this, METHODID_NAME_ENQUIRY)))
          .addMethod(
            getKycAddressApprovalMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.KycAddressApprovalRequest,
                customers.Customers.Empty>(
                  this, METHODID_KYC_ADDRESS_APPROVAL)))
          .addMethod(
            getRejectKycAddressMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.RejectKycAddressRequest,
                customers.Customers.Empty>(
                  this, METHODID_REJECT_KYC_ADDRESS)))
          .addMethod(
            getRejectKycDocumentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.RejectKycDocRequest,
                customers.Customers.Empty>(
                  this, METHODID_REJECT_KYC_DOCUMENT)))
          .addMethod(
            getGetAddressMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.GetAddressRequest,
                customers.Customers.GetAddressResponse>(
                  this, METHODID_GET_ADDRESS)))
          .addMethod(
            getUpdateAddressMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.UpdateAddressRequest,
                customers.Customers.Empty>(
                  this, METHODID_UPDATE_ADDRESS)))
          .addMethod(
            getKycUpdateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.kycUpdateRequest,
                customers.Customers.Empty>(
                  this, METHODID_KYC_UPDATE)))
          .addMethod(
            getGetAccountNumbersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.Empty,
                customers.Customers.GetAccountNumbersResponse>(
                  this, METHODID_GET_ACCOUNT_NUMBERS)))
          .addMethod(
            getGetKycDataMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.GetKycDataRequest,
                customers.Customers.GetKycDataResponse>(
                  this, METHODID_GET_KYC_DATA)))
          .addMethod(
            getCreateCustomerProductMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.CreateCustomerProductRequest,
                customers.Customers.CreateCustomerProductResponse>(
                  this, METHODID_CREATE_CUSTOMER_PRODUCT)))
          .addMethod(
            getDeleteCustomerProductMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.DeleteCustomerProductRequest,
                customers.Customers.Empty>(
                  this, METHODID_DELETE_CUSTOMER_PRODUCT)))
          .addMethod(
            getCreateCorporateCustomerProductMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.CreateCustomerProductRequest,
                customers.Customers.CreateCustomerProductResponse>(
                  this, METHODID_CREATE_CORPORATE_CUSTOMER_PRODUCT)))
          .addMethod(
            getCreateCorporateAccountMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.CreateCorporateAccountRequest,
                customers.Customers.CreateCustomerResponse>(
                  this, METHODID_CREATE_CORPORATE_ACCOUNT)))
          .addMethod(
            getToggleProductStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.ToggleProductStatusRequest,
                customers.Customers.Empty>(
                  this, METHODID_TOGGLE_PRODUCT_STATUS)))
          .addMethod(
            getGetCorporateCustomerByAccountMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.GetCustomerByAccountRequest,
                customers.Customers.GetCorporateByAccountResponse>(
                  this, METHODID_GET_CORPORATE_CUSTOMER_BY_ACCOUNT)))
          .addMethod(
            getBaseUrlMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                customers.Customers.BaseUrlRequest,
                customers.Customers.Empty>(
                  this, METHODID_BASE_URL)))
          .build();
    }
  }

  /**
   * <pre>
   * rpc DeleteAccount(DeleteAccountRequest) returns (Empty) {}
   * rpc EditAccount(EditAccountRequest) returns (Empty) {}
   * rpc GetAccount(GetAccountRequest) returns (GetAccountResponse) {}
   * </pre>
   */
  public static final class CustomerServiceStub extends io.grpc.stub.AbstractAsyncStub<CustomerServiceStub> {
    private CustomerServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CustomerServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CustomerServiceStub(channel, callOptions);
    }

    /**
     */
    public void createCustomer(customers.Customers.CreateCustomerRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCustomerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateCustomer(customers.Customers.UpdateCustomerRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateCustomerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * rpc GetCustomerById(GetCustomerByIdRequest) returns (GetCustomerResponse) {}
     * </pre>
     */
    public void getCustomerByPhone(customers.Customers.GetCustomerByPhoneRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCustomerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCustomerByPhoneMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCustomerByAccount(customers.Customers.GetCustomerByAccountRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCustomerByAccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCustomerByAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCustomerById(customers.Customers.GetCustomerByIdRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCustomerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCustomerByIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCustomers(customers.Customers.GetCustomersRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCustomersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCustomersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void revokeCustomerAccess(customers.Customers.revokeCustomerAccessRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRevokeCustomerAccessMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void nameEnquiry(customers.Customers.NameEnquiryRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.NameEnquiryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNameEnquiryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void kycAddressApproval(customers.Customers.KycAddressApprovalRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getKycAddressApprovalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *  rpc KycDocApprovalRequest(KycDocApprovalRequest) returns (Empty) {}
     * </pre>
     */
    public void rejectKycAddress(customers.Customers.RejectKycAddressRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRejectKycAddressMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void rejectKycDocument(customers.Customers.RejectKycDocRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRejectKycDocumentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAddress(customers.Customers.GetAddressRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetAddressResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAddressMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateAddress(customers.Customers.UpdateAddressRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateAddressMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void kycUpdate(customers.Customers.kycUpdateRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getKycUpdateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAccountNumbers(customers.Customers.Empty request,
        io.grpc.stub.StreamObserver<customers.Customers.GetAccountNumbersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAccountNumbersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getKycData(customers.Customers.GetKycDataRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetKycDataResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetKycDataMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createCustomerProduct(customers.Customers.CreateCustomerProductRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerProductResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCustomerProductMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteCustomerProduct(customers.Customers.DeleteCustomerProductRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteCustomerProductMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createCorporateCustomerProduct(customers.Customers.CreateCustomerProductRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerProductResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCorporateCustomerProductMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createCorporateAccount(customers.Customers.CreateCorporateAccountRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCorporateAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void toggleProductStatus(customers.Customers.ToggleProductStatusRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getToggleProductStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getCorporateCustomerByAccount(customers.Customers.GetCustomerByAccountRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.GetCorporateByAccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetCorporateCustomerByAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void baseUrl(customers.Customers.BaseUrlRequest request,
        io.grpc.stub.StreamObserver<customers.Customers.Empty> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBaseUrlMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   * rpc DeleteAccount(DeleteAccountRequest) returns (Empty) {}
   * rpc EditAccount(EditAccountRequest) returns (Empty) {}
   * rpc GetAccount(GetAccountRequest) returns (GetAccountResponse) {}
   * </pre>
   */
  public static final class CustomerServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<CustomerServiceBlockingStub> {
    private CustomerServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CustomerServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CustomerServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public customers.Customers.CreateCustomerResponse createCustomer(customers.Customers.CreateCustomerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCustomerMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.Empty updateCustomer(customers.Customers.UpdateCustomerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateCustomerMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * rpc GetCustomerById(GetCustomerByIdRequest) returns (GetCustomerResponse) {}
     * </pre>
     */
    public customers.Customers.GetCustomerResponse getCustomerByPhone(customers.Customers.GetCustomerByPhoneRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCustomerByPhoneMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.GetCustomerByAccountResponse getCustomerByAccount(customers.Customers.GetCustomerByAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCustomerByAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.GetCustomerResponse getCustomerById(customers.Customers.GetCustomerByIdRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCustomerByIdMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.GetCustomersResponse getCustomers(customers.Customers.GetCustomersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCustomersMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.Empty revokeCustomerAccess(customers.Customers.revokeCustomerAccessRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRevokeCustomerAccessMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.NameEnquiryResponse nameEnquiry(customers.Customers.NameEnquiryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNameEnquiryMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.Empty kycAddressApproval(customers.Customers.KycAddressApprovalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getKycAddressApprovalMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *  rpc KycDocApprovalRequest(KycDocApprovalRequest) returns (Empty) {}
     * </pre>
     */
    public customers.Customers.Empty rejectKycAddress(customers.Customers.RejectKycAddressRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRejectKycAddressMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.Empty rejectKycDocument(customers.Customers.RejectKycDocRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRejectKycDocumentMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.GetAddressResponse getAddress(customers.Customers.GetAddressRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAddressMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.Empty updateAddress(customers.Customers.UpdateAddressRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateAddressMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.Empty kycUpdate(customers.Customers.kycUpdateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getKycUpdateMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.GetAccountNumbersResponse getAccountNumbers(customers.Customers.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAccountNumbersMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.GetKycDataResponse getKycData(customers.Customers.GetKycDataRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetKycDataMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.CreateCustomerProductResponse createCustomerProduct(customers.Customers.CreateCustomerProductRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCustomerProductMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.Empty deleteCustomerProduct(customers.Customers.DeleteCustomerProductRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteCustomerProductMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.CreateCustomerProductResponse createCorporateCustomerProduct(customers.Customers.CreateCustomerProductRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCorporateCustomerProductMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.CreateCustomerResponse createCorporateAccount(customers.Customers.CreateCorporateAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCorporateAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.Empty toggleProductStatus(customers.Customers.ToggleProductStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getToggleProductStatusMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.GetCorporateByAccountResponse getCorporateCustomerByAccount(customers.Customers.GetCustomerByAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetCorporateCustomerByAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public customers.Customers.Empty baseUrl(customers.Customers.BaseUrlRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBaseUrlMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   * rpc DeleteAccount(DeleteAccountRequest) returns (Empty) {}
   * rpc EditAccount(EditAccountRequest) returns (Empty) {}
   * rpc GetAccount(GetAccountRequest) returns (GetAccountResponse) {}
   * </pre>
   */
  public static final class CustomerServiceFutureStub extends io.grpc.stub.AbstractFutureStub<CustomerServiceFutureStub> {
    private CustomerServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected CustomerServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new CustomerServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.CreateCustomerResponse> createCustomer(
        customers.Customers.CreateCustomerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCustomerMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> updateCustomer(
        customers.Customers.UpdateCustomerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateCustomerMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * rpc GetCustomerById(GetCustomerByIdRequest) returns (GetCustomerResponse) {}
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.GetCustomerResponse> getCustomerByPhone(
        customers.Customers.GetCustomerByPhoneRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCustomerByPhoneMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.GetCustomerByAccountResponse> getCustomerByAccount(
        customers.Customers.GetCustomerByAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCustomerByAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.GetCustomerResponse> getCustomerById(
        customers.Customers.GetCustomerByIdRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCustomerByIdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.GetCustomersResponse> getCustomers(
        customers.Customers.GetCustomersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCustomersMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> revokeCustomerAccess(
        customers.Customers.revokeCustomerAccessRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRevokeCustomerAccessMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.NameEnquiryResponse> nameEnquiry(
        customers.Customers.NameEnquiryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNameEnquiryMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> kycAddressApproval(
        customers.Customers.KycAddressApprovalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getKycAddressApprovalMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *  rpc KycDocApprovalRequest(KycDocApprovalRequest) returns (Empty) {}
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> rejectKycAddress(
        customers.Customers.RejectKycAddressRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRejectKycAddressMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> rejectKycDocument(
        customers.Customers.RejectKycDocRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRejectKycDocumentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.GetAddressResponse> getAddress(
        customers.Customers.GetAddressRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAddressMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> updateAddress(
        customers.Customers.UpdateAddressRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateAddressMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> kycUpdate(
        customers.Customers.kycUpdateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getKycUpdateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.GetAccountNumbersResponse> getAccountNumbers(
        customers.Customers.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAccountNumbersMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.GetKycDataResponse> getKycData(
        customers.Customers.GetKycDataRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetKycDataMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.CreateCustomerProductResponse> createCustomerProduct(
        customers.Customers.CreateCustomerProductRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCustomerProductMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> deleteCustomerProduct(
        customers.Customers.DeleteCustomerProductRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteCustomerProductMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.CreateCustomerProductResponse> createCorporateCustomerProduct(
        customers.Customers.CreateCustomerProductRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCorporateCustomerProductMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.CreateCustomerResponse> createCorporateAccount(
        customers.Customers.CreateCorporateAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCorporateAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> toggleProductStatus(
        customers.Customers.ToggleProductStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getToggleProductStatusMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.GetCorporateByAccountResponse> getCorporateCustomerByAccount(
        customers.Customers.GetCustomerByAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetCorporateCustomerByAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<customers.Customers.Empty> baseUrl(
        customers.Customers.BaseUrlRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBaseUrlMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_CUSTOMER = 0;
  private static final int METHODID_UPDATE_CUSTOMER = 1;
  private static final int METHODID_GET_CUSTOMER_BY_PHONE = 2;
  private static final int METHODID_GET_CUSTOMER_BY_ACCOUNT = 3;
  private static final int METHODID_GET_CUSTOMER_BY_ID = 4;
  private static final int METHODID_GET_CUSTOMERS = 5;
  private static final int METHODID_REVOKE_CUSTOMER_ACCESS = 6;
  private static final int METHODID_NAME_ENQUIRY = 7;
  private static final int METHODID_KYC_ADDRESS_APPROVAL = 8;
  private static final int METHODID_REJECT_KYC_ADDRESS = 9;
  private static final int METHODID_REJECT_KYC_DOCUMENT = 10;
  private static final int METHODID_GET_ADDRESS = 11;
  private static final int METHODID_UPDATE_ADDRESS = 12;
  private static final int METHODID_KYC_UPDATE = 13;
  private static final int METHODID_GET_ACCOUNT_NUMBERS = 14;
  private static final int METHODID_GET_KYC_DATA = 15;
  private static final int METHODID_CREATE_CUSTOMER_PRODUCT = 16;
  private static final int METHODID_DELETE_CUSTOMER_PRODUCT = 17;
  private static final int METHODID_CREATE_CORPORATE_CUSTOMER_PRODUCT = 18;
  private static final int METHODID_CREATE_CORPORATE_ACCOUNT = 19;
  private static final int METHODID_TOGGLE_PRODUCT_STATUS = 20;
  private static final int METHODID_GET_CORPORATE_CUSTOMER_BY_ACCOUNT = 21;
  private static final int METHODID_BASE_URL = 22;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final CustomerServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(CustomerServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_CREATE_CUSTOMER:
          serviceImpl.createCustomer((customers.Customers.CreateCustomerRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerResponse>) responseObserver);
          break;
        case METHODID_UPDATE_CUSTOMER:
          serviceImpl.updateCustomer((customers.Customers.UpdateCustomerRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        case METHODID_GET_CUSTOMER_BY_PHONE:
          serviceImpl.getCustomerByPhone((customers.Customers.GetCustomerByPhoneRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.GetCustomerResponse>) responseObserver);
          break;
        case METHODID_GET_CUSTOMER_BY_ACCOUNT:
          serviceImpl.getCustomerByAccount((customers.Customers.GetCustomerByAccountRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.GetCustomerByAccountResponse>) responseObserver);
          break;
        case METHODID_GET_CUSTOMER_BY_ID:
          serviceImpl.getCustomerById((customers.Customers.GetCustomerByIdRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.GetCustomerResponse>) responseObserver);
          break;
        case METHODID_GET_CUSTOMERS:
          serviceImpl.getCustomers((customers.Customers.GetCustomersRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.GetCustomersResponse>) responseObserver);
          break;
        case METHODID_REVOKE_CUSTOMER_ACCESS:
          serviceImpl.revokeCustomerAccess((customers.Customers.revokeCustomerAccessRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        case METHODID_NAME_ENQUIRY:
          serviceImpl.nameEnquiry((customers.Customers.NameEnquiryRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.NameEnquiryResponse>) responseObserver);
          break;
        case METHODID_KYC_ADDRESS_APPROVAL:
          serviceImpl.kycAddressApproval((customers.Customers.KycAddressApprovalRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        case METHODID_REJECT_KYC_ADDRESS:
          serviceImpl.rejectKycAddress((customers.Customers.RejectKycAddressRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        case METHODID_REJECT_KYC_DOCUMENT:
          serviceImpl.rejectKycDocument((customers.Customers.RejectKycDocRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        case METHODID_GET_ADDRESS:
          serviceImpl.getAddress((customers.Customers.GetAddressRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.GetAddressResponse>) responseObserver);
          break;
        case METHODID_UPDATE_ADDRESS:
          serviceImpl.updateAddress((customers.Customers.UpdateAddressRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        case METHODID_KYC_UPDATE:
          serviceImpl.kycUpdate((customers.Customers.kycUpdateRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        case METHODID_GET_ACCOUNT_NUMBERS:
          serviceImpl.getAccountNumbers((customers.Customers.Empty) request,
              (io.grpc.stub.StreamObserver<customers.Customers.GetAccountNumbersResponse>) responseObserver);
          break;
        case METHODID_GET_KYC_DATA:
          serviceImpl.getKycData((customers.Customers.GetKycDataRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.GetKycDataResponse>) responseObserver);
          break;
        case METHODID_CREATE_CUSTOMER_PRODUCT:
          serviceImpl.createCustomerProduct((customers.Customers.CreateCustomerProductRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerProductResponse>) responseObserver);
          break;
        case METHODID_DELETE_CUSTOMER_PRODUCT:
          serviceImpl.deleteCustomerProduct((customers.Customers.DeleteCustomerProductRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        case METHODID_CREATE_CORPORATE_CUSTOMER_PRODUCT:
          serviceImpl.createCorporateCustomerProduct((customers.Customers.CreateCustomerProductRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerProductResponse>) responseObserver);
          break;
        case METHODID_CREATE_CORPORATE_ACCOUNT:
          serviceImpl.createCorporateAccount((customers.Customers.CreateCorporateAccountRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.CreateCustomerResponse>) responseObserver);
          break;
        case METHODID_TOGGLE_PRODUCT_STATUS:
          serviceImpl.toggleProductStatus((customers.Customers.ToggleProductStatusRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        case METHODID_GET_CORPORATE_CUSTOMER_BY_ACCOUNT:
          serviceImpl.getCorporateCustomerByAccount((customers.Customers.GetCustomerByAccountRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.GetCorporateByAccountResponse>) responseObserver);
          break;
        case METHODID_BASE_URL:
          serviceImpl.baseUrl((customers.Customers.BaseUrlRequest) request,
              (io.grpc.stub.StreamObserver<customers.Customers.Empty>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  private static abstract class CustomerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    CustomerServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return customers.Customers.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("CustomerService");
    }
  }

  private static final class CustomerServiceFileDescriptorSupplier
      extends CustomerServiceBaseDescriptorSupplier {
    CustomerServiceFileDescriptorSupplier() {}
  }

  private static final class CustomerServiceMethodDescriptorSupplier
      extends CustomerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    CustomerServiceMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (CustomerServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new CustomerServiceFileDescriptorSupplier())
              .addMethod(getCreateCustomerMethod())
              .addMethod(getUpdateCustomerMethod())
              .addMethod(getGetCustomerByPhoneMethod())
              .addMethod(getGetCustomerByAccountMethod())
              .addMethod(getGetCustomerByIdMethod())
              .addMethod(getGetCustomersMethod())
              .addMethod(getRevokeCustomerAccessMethod())
              .addMethod(getNameEnquiryMethod())
              .addMethod(getKycAddressApprovalMethod())
              .addMethod(getRejectKycAddressMethod())
              .addMethod(getRejectKycDocumentMethod())
              .addMethod(getGetAddressMethod())
              .addMethod(getUpdateAddressMethod())
              .addMethod(getKycUpdateMethod())
              .addMethod(getGetAccountNumbersMethod())
              .addMethod(getGetKycDataMethod())
              .addMethod(getCreateCustomerProductMethod())
              .addMethod(getDeleteCustomerProductMethod())
              .addMethod(getCreateCorporateCustomerProductMethod())
              .addMethod(getCreateCorporateAccountMethod())
              .addMethod(getToggleProductStatusMethod())
              .addMethod(getGetCorporateCustomerByAccountMethod())
              .addMethod(getBaseUrlMethod())
              .build();
        }
      }
    }
    return result;
  }
}
