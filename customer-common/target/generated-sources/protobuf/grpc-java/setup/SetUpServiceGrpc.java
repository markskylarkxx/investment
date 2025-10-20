package setup;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: product.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SetUpServiceGrpc {

  private SetUpServiceGrpc() {}

  public static final String SERVICE_NAME = "setup.SetUpService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetGlNodesRequest,
      setup.ProductOuterClass.GetGlNodesResponse> getGetGlNodesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetGlNodes",
      requestType = setup.ProductOuterClass.GetGlNodesRequest.class,
      responseType = setup.ProductOuterClass.GetGlNodesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetGlNodesRequest,
      setup.ProductOuterClass.GetGlNodesResponse> getGetGlNodesMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetGlNodesRequest, setup.ProductOuterClass.GetGlNodesResponse> getGetGlNodesMethod;
    if ((getGetGlNodesMethod = SetUpServiceGrpc.getGetGlNodesMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetGlNodesMethod = SetUpServiceGrpc.getGetGlNodesMethod) == null) {
          SetUpServiceGrpc.getGetGlNodesMethod = getGetGlNodesMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetGlNodesRequest, setup.ProductOuterClass.GetGlNodesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGlNodes"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetGlNodesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetGlNodesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetGlNodes"))
              .build();
        }
      }
    }
    return getGetGlNodesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetLedgerRequest,
      setup.ProductOuterClass.GetLedgerResponse> getGetLedgerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLedger",
      requestType = setup.ProductOuterClass.GetLedgerRequest.class,
      responseType = setup.ProductOuterClass.GetLedgerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetLedgerRequest,
      setup.ProductOuterClass.GetLedgerResponse> getGetLedgerMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetLedgerRequest, setup.ProductOuterClass.GetLedgerResponse> getGetLedgerMethod;
    if ((getGetLedgerMethod = SetUpServiceGrpc.getGetLedgerMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetLedgerMethod = SetUpServiceGrpc.getGetLedgerMethod) == null) {
          SetUpServiceGrpc.getGetLedgerMethod = getGetLedgerMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetLedgerRequest, setup.ProductOuterClass.GetLedgerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLedger"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetLedgerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetLedgerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetLedger"))
              .build();
        }
      }
    }
    return getGetLedgerMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetLedgersRequest,
      setup.ProductOuterClass.GetLedgersResponse> getGetLedgersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetLedgers",
      requestType = setup.ProductOuterClass.GetLedgersRequest.class,
      responseType = setup.ProductOuterClass.GetLedgersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetLedgersRequest,
      setup.ProductOuterClass.GetLedgersResponse> getGetLedgersMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetLedgersRequest, setup.ProductOuterClass.GetLedgersResponse> getGetLedgersMethod;
    if ((getGetLedgersMethod = SetUpServiceGrpc.getGetLedgersMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetLedgersMethod = SetUpServiceGrpc.getGetLedgersMethod) == null) {
          SetUpServiceGrpc.getGetLedgersMethod = getGetLedgersMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetLedgersRequest, setup.ProductOuterClass.GetLedgersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetLedgers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetLedgersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetLedgersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetLedgers"))
              .build();
        }
      }
    }
    return getGetLedgersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.Empty,
      setup.ProductOuterClass.AccountChartResponse> getGetAccountChartMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAccountChart",
      requestType = setup.ProductOuterClass.Empty.class,
      responseType = setup.ProductOuterClass.AccountChartResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.Empty,
      setup.ProductOuterClass.AccountChartResponse> getGetAccountChartMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.Empty, setup.ProductOuterClass.AccountChartResponse> getGetAccountChartMethod;
    if ((getGetAccountChartMethod = SetUpServiceGrpc.getGetAccountChartMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetAccountChartMethod = SetUpServiceGrpc.getGetAccountChartMethod) == null) {
          SetUpServiceGrpc.getGetAccountChartMethod = getGetAccountChartMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.Empty, setup.ProductOuterClass.AccountChartResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAccountChart"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.AccountChartResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetAccountChart"))
              .build();
        }
      }
    }
    return getGetAccountChartMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetGlClassRequest,
      setup.ProductOuterClass.GetGlClassResponse> getGetGlClassMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetGlClass",
      requestType = setup.ProductOuterClass.GetGlClassRequest.class,
      responseType = setup.ProductOuterClass.GetGlClassResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetGlClassRequest,
      setup.ProductOuterClass.GetGlClassResponse> getGetGlClassMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetGlClassRequest, setup.ProductOuterClass.GetGlClassResponse> getGetGlClassMethod;
    if ((getGetGlClassMethod = SetUpServiceGrpc.getGetGlClassMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetGlClassMethod = SetUpServiceGrpc.getGetGlClassMethod) == null) {
          SetUpServiceGrpc.getGetGlClassMethod = getGetGlClassMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetGlClassRequest, setup.ProductOuterClass.GetGlClassResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGlClass"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetGlClassRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetGlClassResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetGlClass"))
              .build();
        }
      }
    }
    return getGetGlClassMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductRequest,
      setup.ProductOuterClass.GetProductResponse> getGetProductMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProduct",
      requestType = setup.ProductOuterClass.GetProductRequest.class,
      responseType = setup.ProductOuterClass.GetProductResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductRequest,
      setup.ProductOuterClass.GetProductResponse> getGetProductMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductRequest, setup.ProductOuterClass.GetProductResponse> getGetProductMethod;
    if ((getGetProductMethod = SetUpServiceGrpc.getGetProductMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetProductMethod = SetUpServiceGrpc.getGetProductMethod) == null) {
          SetUpServiceGrpc.getGetProductMethod = getGetProductMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetProductRequest, setup.ProductOuterClass.GetProductResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProduct"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetProduct"))
              .build();
        }
      }
    }
    return getGetProductMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetBranchRequest,
      setup.ProductOuterClass.GetBranchResponse> getGetBranchMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBranch",
      requestType = setup.ProductOuterClass.GetBranchRequest.class,
      responseType = setup.ProductOuterClass.GetBranchResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetBranchRequest,
      setup.ProductOuterClass.GetBranchResponse> getGetBranchMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetBranchRequest, setup.ProductOuterClass.GetBranchResponse> getGetBranchMethod;
    if ((getGetBranchMethod = SetUpServiceGrpc.getGetBranchMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetBranchMethod = SetUpServiceGrpc.getGetBranchMethod) == null) {
          SetUpServiceGrpc.getGetBranchMethod = getGetBranchMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetBranchRequest, setup.ProductOuterClass.GetBranchResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBranch"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetBranchRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetBranchResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetBranch"))
              .build();
        }
      }
    }
    return getGetBranchMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductChargesRequest,
      setup.ProductOuterClass.GetProductChargesResponse> getGetProductChargesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProductCharges",
      requestType = setup.ProductOuterClass.GetProductChargesRequest.class,
      responseType = setup.ProductOuterClass.GetProductChargesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductChargesRequest,
      setup.ProductOuterClass.GetProductChargesResponse> getGetProductChargesMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductChargesRequest, setup.ProductOuterClass.GetProductChargesResponse> getGetProductChargesMethod;
    if ((getGetProductChargesMethod = SetUpServiceGrpc.getGetProductChargesMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetProductChargesMethod = SetUpServiceGrpc.getGetProductChargesMethod) == null) {
          SetUpServiceGrpc.getGetProductChargesMethod = getGetProductChargesMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetProductChargesRequest, setup.ProductOuterClass.GetProductChargesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProductCharges"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductChargesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductChargesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetProductCharges"))
              .build();
        }
      }
    }
    return getGetProductChargesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductLedgersRequest,
      setup.ProductOuterClass.GetProductLedgersResponse> getGetProductLedgersMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProductLedgers",
      requestType = setup.ProductOuterClass.GetProductLedgersRequest.class,
      responseType = setup.ProductOuterClass.GetProductLedgersResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductLedgersRequest,
      setup.ProductOuterClass.GetProductLedgersResponse> getGetProductLedgersMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductLedgersRequest, setup.ProductOuterClass.GetProductLedgersResponse> getGetProductLedgersMethod;
    if ((getGetProductLedgersMethod = SetUpServiceGrpc.getGetProductLedgersMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetProductLedgersMethod = SetUpServiceGrpc.getGetProductLedgersMethod) == null) {
          SetUpServiceGrpc.getGetProductLedgersMethod = getGetProductLedgersMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetProductLedgersRequest, setup.ProductOuterClass.GetProductLedgersResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProductLedgers"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductLedgersRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductLedgersResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetProductLedgers"))
              .build();
        }
      }
    }
    return getGetProductLedgersMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.Empty,
      setup.ProductOuterClass.GetBranchesResponse> getGetBranchesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetBranches",
      requestType = setup.ProductOuterClass.Empty.class,
      responseType = setup.ProductOuterClass.GetBranchesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.Empty,
      setup.ProductOuterClass.GetBranchesResponse> getGetBranchesMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.Empty, setup.ProductOuterClass.GetBranchesResponse> getGetBranchesMethod;
    if ((getGetBranchesMethod = SetUpServiceGrpc.getGetBranchesMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetBranchesMethod = SetUpServiceGrpc.getGetBranchesMethod) == null) {
          SetUpServiceGrpc.getGetBranchesMethod = getGetBranchesMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.Empty, setup.ProductOuterClass.GetBranchesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetBranches"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetBranchesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetBranches"))
              .build();
        }
      }
    }
    return getGetBranchesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetGlTypeRequest,
      setup.ProductOuterClass.GetGlTypeResponse> getGetGlTypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetGlType",
      requestType = setup.ProductOuterClass.GetGlTypeRequest.class,
      responseType = setup.ProductOuterClass.GetGlTypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetGlTypeRequest,
      setup.ProductOuterClass.GetGlTypeResponse> getGetGlTypeMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetGlTypeRequest, setup.ProductOuterClass.GetGlTypeResponse> getGetGlTypeMethod;
    if ((getGetGlTypeMethod = SetUpServiceGrpc.getGetGlTypeMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetGlTypeMethod = SetUpServiceGrpc.getGetGlTypeMethod) == null) {
          SetUpServiceGrpc.getGetGlTypeMethod = getGetGlTypeMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetGlTypeRequest, setup.ProductOuterClass.GetGlTypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGlType"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetGlTypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetGlTypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetGlType"))
              .build();
        }
      }
    }
    return getGetGlTypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.Empty,
      setup.ProductOuterClass.GetGlTypesResponse> getGetGlTypesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetGlTypes",
      requestType = setup.ProductOuterClass.Empty.class,
      responseType = setup.ProductOuterClass.GetGlTypesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.Empty,
      setup.ProductOuterClass.GetGlTypesResponse> getGetGlTypesMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.Empty, setup.ProductOuterClass.GetGlTypesResponse> getGetGlTypesMethod;
    if ((getGetGlTypesMethod = SetUpServiceGrpc.getGetGlTypesMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetGlTypesMethod = SetUpServiceGrpc.getGetGlTypesMethod) == null) {
          SetUpServiceGrpc.getGetGlTypesMethod = getGetGlTypesMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.Empty, setup.ProductOuterClass.GetGlTypesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetGlTypes"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetGlTypesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetGlTypes"))
              .build();
        }
      }
    }
    return getGetGlTypesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductsById,
      setup.ProductOuterClass.GetProductsResponse> getGetProductByIdsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProductByIds",
      requestType = setup.ProductOuterClass.GetProductsById.class,
      responseType = setup.ProductOuterClass.GetProductsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductsById,
      setup.ProductOuterClass.GetProductsResponse> getGetProductByIdsMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductsById, setup.ProductOuterClass.GetProductsResponse> getGetProductByIdsMethod;
    if ((getGetProductByIdsMethod = SetUpServiceGrpc.getGetProductByIdsMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetProductByIdsMethod = SetUpServiceGrpc.getGetProductByIdsMethod) == null) {
          SetUpServiceGrpc.getGetProductByIdsMethod = getGetProductByIdsMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetProductsById, setup.ProductOuterClass.GetProductsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProductByIds"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductsById.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetProductByIds"))
              .build();
        }
      }
    }
    return getGetProductByIdsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductsRequest,
      setup.ProductOuterClass.GetProductsResponse> getGetProductsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetProducts",
      requestType = setup.ProductOuterClass.GetProductsRequest.class,
      responseType = setup.ProductOuterClass.GetProductsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductsRequest,
      setup.ProductOuterClass.GetProductsResponse> getGetProductsMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetProductsRequest, setup.ProductOuterClass.GetProductsResponse> getGetProductsMethod;
    if ((getGetProductsMethod = SetUpServiceGrpc.getGetProductsMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetProductsMethod = SetUpServiceGrpc.getGetProductsMethod) == null) {
          SetUpServiceGrpc.getGetProductsMethod = getGetProductsMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetProductsRequest, setup.ProductOuterClass.GetProductsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProducts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetProductsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetProducts"))
              .build();
        }
      }
    }
    return getGetProductsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<setup.ProductOuterClass.GetEmployeeRequest,
      setup.ProductOuterClass.GetEmployeeResponse> getGetEmployeeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetEmployee",
      requestType = setup.ProductOuterClass.GetEmployeeRequest.class,
      responseType = setup.ProductOuterClass.GetEmployeeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<setup.ProductOuterClass.GetEmployeeRequest,
      setup.ProductOuterClass.GetEmployeeResponse> getGetEmployeeMethod() {
    io.grpc.MethodDescriptor<setup.ProductOuterClass.GetEmployeeRequest, setup.ProductOuterClass.GetEmployeeResponse> getGetEmployeeMethod;
    if ((getGetEmployeeMethod = SetUpServiceGrpc.getGetEmployeeMethod) == null) {
      synchronized (SetUpServiceGrpc.class) {
        if ((getGetEmployeeMethod = SetUpServiceGrpc.getGetEmployeeMethod) == null) {
          SetUpServiceGrpc.getGetEmployeeMethod = getGetEmployeeMethod =
              io.grpc.MethodDescriptor.<setup.ProductOuterClass.GetEmployeeRequest, setup.ProductOuterClass.GetEmployeeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetEmployee"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetEmployeeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  setup.ProductOuterClass.GetEmployeeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SetUpServiceMethodDescriptorSupplier("GetEmployee"))
              .build();
        }
      }
    }
    return getGetEmployeeMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SetUpServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SetUpServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SetUpServiceStub>() {
        @java.lang.Override
        public SetUpServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SetUpServiceStub(channel, callOptions);
        }
      };
    return SetUpServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SetUpServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SetUpServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SetUpServiceBlockingStub>() {
        @java.lang.Override
        public SetUpServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SetUpServiceBlockingStub(channel, callOptions);
        }
      };
    return SetUpServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SetUpServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SetUpServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SetUpServiceFutureStub>() {
        @java.lang.Override
        public SetUpServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SetUpServiceFutureStub(channel, callOptions);
        }
      };
    return SetUpServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class SetUpServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void getGlNodes(setup.ProductOuterClass.GetGlNodesRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlNodesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGlNodesMethod(), responseObserver);
    }

    /**
     */
    public void getLedger(setup.ProductOuterClass.GetLedgerRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetLedgerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLedgerMethod(), responseObserver);
    }

    /**
     */
    public void getLedgers(setup.ProductOuterClass.GetLedgersRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetLedgersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetLedgersMethod(), responseObserver);
    }

    /**
     */
    public void getAccountChart(setup.ProductOuterClass.Empty request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.AccountChartResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAccountChartMethod(), responseObserver);
    }

    /**
     */
    public void getGlClass(setup.ProductOuterClass.GetGlClassRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlClassResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGlClassMethod(), responseObserver);
    }

    /**
     * <pre>
     *    rpc DeleteProduct(deleteProductRequest) returns (Empty) {}
     *    rpc EditProduct(EditProductRequest) returns (Empty) {}
     * </pre>
     */
    public void getProduct(setup.ProductOuterClass.GetProductRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProductMethod(), responseObserver);
    }

    /**
     * <pre>
     *    rpc CreateBranch(CreateBranchRequest) returns (CreateBranchResponse) {}
     *    rpc DeleteBranch(DeleteBranchRequest) returns (Empty) {}
     *    rpc EditBranch(EditBranchRequest) returns (Empty) {}
     * </pre>
     */
    public void getBranch(setup.ProductOuterClass.GetBranchRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetBranchResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBranchMethod(), responseObserver);
    }

    /**
     */
    public void getProductCharges(setup.ProductOuterClass.GetProductChargesRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductChargesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProductChargesMethod(), responseObserver);
    }

    /**
     */
    public void getProductLedgers(setup.ProductOuterClass.GetProductLedgersRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductLedgersResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProductLedgersMethod(), responseObserver);
    }

    /**
     */
    public void getBranches(setup.ProductOuterClass.Empty request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetBranchesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetBranchesMethod(), responseObserver);
    }

    /**
     */
    public void getGlType(setup.ProductOuterClass.GetGlTypeRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlTypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGlTypeMethod(), responseObserver);
    }

    /**
     */
    public void getGlTypes(setup.ProductOuterClass.Empty request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlTypesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetGlTypesMethod(), responseObserver);
    }

    /**
     */
    public void getProductByIds(setup.ProductOuterClass.GetProductsById request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProductByIdsMethod(), responseObserver);
    }

    /**
     */
    public void getProducts(setup.ProductOuterClass.GetProductsRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProductsMethod(), responseObserver);
    }

    /**
     * <pre>
     *    rpc GetEmployee(GetEmployeeRequest) returns (GetEmployeeResponse) {} // new updated_at
     * </pre>
     */
    public void getEmployee(setup.ProductOuterClass.GetEmployeeRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetEmployeeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetEmployeeMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getGetGlNodesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetGlNodesRequest,
                setup.ProductOuterClass.GetGlNodesResponse>(
                  this, METHODID_GET_GL_NODES)))
          .addMethod(
            getGetLedgerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetLedgerRequest,
                setup.ProductOuterClass.GetLedgerResponse>(
                  this, METHODID_GET_LEDGER)))
          .addMethod(
            getGetLedgersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetLedgersRequest,
                setup.ProductOuterClass.GetLedgersResponse>(
                  this, METHODID_GET_LEDGERS)))
          .addMethod(
            getGetAccountChartMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.Empty,
                setup.ProductOuterClass.AccountChartResponse>(
                  this, METHODID_GET_ACCOUNT_CHART)))
          .addMethod(
            getGetGlClassMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetGlClassRequest,
                setup.ProductOuterClass.GetGlClassResponse>(
                  this, METHODID_GET_GL_CLASS)))
          .addMethod(
            getGetProductMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetProductRequest,
                setup.ProductOuterClass.GetProductResponse>(
                  this, METHODID_GET_PRODUCT)))
          .addMethod(
            getGetBranchMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetBranchRequest,
                setup.ProductOuterClass.GetBranchResponse>(
                  this, METHODID_GET_BRANCH)))
          .addMethod(
            getGetProductChargesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetProductChargesRequest,
                setup.ProductOuterClass.GetProductChargesResponse>(
                  this, METHODID_GET_PRODUCT_CHARGES)))
          .addMethod(
            getGetProductLedgersMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetProductLedgersRequest,
                setup.ProductOuterClass.GetProductLedgersResponse>(
                  this, METHODID_GET_PRODUCT_LEDGERS)))
          .addMethod(
            getGetBranchesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.Empty,
                setup.ProductOuterClass.GetBranchesResponse>(
                  this, METHODID_GET_BRANCHES)))
          .addMethod(
            getGetGlTypeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetGlTypeRequest,
                setup.ProductOuterClass.GetGlTypeResponse>(
                  this, METHODID_GET_GL_TYPE)))
          .addMethod(
            getGetGlTypesMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.Empty,
                setup.ProductOuterClass.GetGlTypesResponse>(
                  this, METHODID_GET_GL_TYPES)))
          .addMethod(
            getGetProductByIdsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetProductsById,
                setup.ProductOuterClass.GetProductsResponse>(
                  this, METHODID_GET_PRODUCT_BY_IDS)))
          .addMethod(
            getGetProductsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetProductsRequest,
                setup.ProductOuterClass.GetProductsResponse>(
                  this, METHODID_GET_PRODUCTS)))
          .addMethod(
            getGetEmployeeMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                setup.ProductOuterClass.GetEmployeeRequest,
                setup.ProductOuterClass.GetEmployeeResponse>(
                  this, METHODID_GET_EMPLOYEE)))
          .build();
    }
  }

  /**
   */
  public static final class SetUpServiceStub extends io.grpc.stub.AbstractAsyncStub<SetUpServiceStub> {
    private SetUpServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SetUpServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SetUpServiceStub(channel, callOptions);
    }

    /**
     */
    public void getGlNodes(setup.ProductOuterClass.GetGlNodesRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlNodesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetGlNodesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getLedger(setup.ProductOuterClass.GetLedgerRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetLedgerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLedgerMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getLedgers(setup.ProductOuterClass.GetLedgersRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetLedgersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetLedgersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAccountChart(setup.ProductOuterClass.Empty request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.AccountChartResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAccountChartMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getGlClass(setup.ProductOuterClass.GetGlClassRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlClassResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetGlClassMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *    rpc DeleteProduct(deleteProductRequest) returns (Empty) {}
     *    rpc EditProduct(EditProductRequest) returns (Empty) {}
     * </pre>
     */
    public void getProduct(setup.ProductOuterClass.GetProductRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetProductMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *    rpc CreateBranch(CreateBranchRequest) returns (CreateBranchResponse) {}
     *    rpc DeleteBranch(DeleteBranchRequest) returns (Empty) {}
     *    rpc EditBranch(EditBranchRequest) returns (Empty) {}
     * </pre>
     */
    public void getBranch(setup.ProductOuterClass.GetBranchRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetBranchResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBranchMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getProductCharges(setup.ProductOuterClass.GetProductChargesRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductChargesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetProductChargesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getProductLedgers(setup.ProductOuterClass.GetProductLedgersRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductLedgersResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetProductLedgersMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getBranches(setup.ProductOuterClass.Empty request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetBranchesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetBranchesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getGlType(setup.ProductOuterClass.GetGlTypeRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlTypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetGlTypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getGlTypes(setup.ProductOuterClass.Empty request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlTypesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetGlTypesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getProductByIds(setup.ProductOuterClass.GetProductsById request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetProductByIdsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getProducts(setup.ProductOuterClass.GetProductsRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetProductsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *    rpc GetEmployee(GetEmployeeRequest) returns (GetEmployeeResponse) {} // new updated_at
     * </pre>
     */
    public void getEmployee(setup.ProductOuterClass.GetEmployeeRequest request,
        io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetEmployeeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetEmployeeMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class SetUpServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<SetUpServiceBlockingStub> {
    private SetUpServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SetUpServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SetUpServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public setup.ProductOuterClass.GetGlNodesResponse getGlNodes(setup.ProductOuterClass.GetGlNodesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetGlNodesMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetLedgerResponse getLedger(setup.ProductOuterClass.GetLedgerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLedgerMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetLedgersResponse getLedgers(setup.ProductOuterClass.GetLedgersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetLedgersMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.AccountChartResponse getAccountChart(setup.ProductOuterClass.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAccountChartMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetGlClassResponse getGlClass(setup.ProductOuterClass.GetGlClassRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetGlClassMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *    rpc DeleteProduct(deleteProductRequest) returns (Empty) {}
     *    rpc EditProduct(EditProductRequest) returns (Empty) {}
     * </pre>
     */
    public setup.ProductOuterClass.GetProductResponse getProduct(setup.ProductOuterClass.GetProductRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetProductMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *    rpc CreateBranch(CreateBranchRequest) returns (CreateBranchResponse) {}
     *    rpc DeleteBranch(DeleteBranchRequest) returns (Empty) {}
     *    rpc EditBranch(EditBranchRequest) returns (Empty) {}
     * </pre>
     */
    public setup.ProductOuterClass.GetBranchResponse getBranch(setup.ProductOuterClass.GetBranchRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBranchMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetProductChargesResponse getProductCharges(setup.ProductOuterClass.GetProductChargesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetProductChargesMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetProductLedgersResponse getProductLedgers(setup.ProductOuterClass.GetProductLedgersRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetProductLedgersMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetBranchesResponse getBranches(setup.ProductOuterClass.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetBranchesMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetGlTypeResponse getGlType(setup.ProductOuterClass.GetGlTypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetGlTypeMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetGlTypesResponse getGlTypes(setup.ProductOuterClass.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetGlTypesMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetProductsResponse getProductByIds(setup.ProductOuterClass.GetProductsById request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetProductByIdsMethod(), getCallOptions(), request);
    }

    /**
     */
    public setup.ProductOuterClass.GetProductsResponse getProducts(setup.ProductOuterClass.GetProductsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetProductsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *    rpc GetEmployee(GetEmployeeRequest) returns (GetEmployeeResponse) {} // new updated_at
     * </pre>
     */
    public setup.ProductOuterClass.GetEmployeeResponse getEmployee(setup.ProductOuterClass.GetEmployeeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetEmployeeMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class SetUpServiceFutureStub extends io.grpc.stub.AbstractFutureStub<SetUpServiceFutureStub> {
    private SetUpServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SetUpServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SetUpServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetGlNodesResponse> getGlNodes(
        setup.ProductOuterClass.GetGlNodesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetGlNodesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetLedgerResponse> getLedger(
        setup.ProductOuterClass.GetLedgerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLedgerMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetLedgersResponse> getLedgers(
        setup.ProductOuterClass.GetLedgersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetLedgersMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.AccountChartResponse> getAccountChart(
        setup.ProductOuterClass.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAccountChartMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetGlClassResponse> getGlClass(
        setup.ProductOuterClass.GetGlClassRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetGlClassMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *    rpc DeleteProduct(deleteProductRequest) returns (Empty) {}
     *    rpc EditProduct(EditProductRequest) returns (Empty) {}
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetProductResponse> getProduct(
        setup.ProductOuterClass.GetProductRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetProductMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *    rpc CreateBranch(CreateBranchRequest) returns (CreateBranchResponse) {}
     *    rpc DeleteBranch(DeleteBranchRequest) returns (Empty) {}
     *    rpc EditBranch(EditBranchRequest) returns (Empty) {}
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetBranchResponse> getBranch(
        setup.ProductOuterClass.GetBranchRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBranchMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetProductChargesResponse> getProductCharges(
        setup.ProductOuterClass.GetProductChargesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetProductChargesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetProductLedgersResponse> getProductLedgers(
        setup.ProductOuterClass.GetProductLedgersRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetProductLedgersMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetBranchesResponse> getBranches(
        setup.ProductOuterClass.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetBranchesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetGlTypeResponse> getGlType(
        setup.ProductOuterClass.GetGlTypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetGlTypeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetGlTypesResponse> getGlTypes(
        setup.ProductOuterClass.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetGlTypesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetProductsResponse> getProductByIds(
        setup.ProductOuterClass.GetProductsById request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetProductByIdsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetProductsResponse> getProducts(
        setup.ProductOuterClass.GetProductsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetProductsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *    rpc GetEmployee(GetEmployeeRequest) returns (GetEmployeeResponse) {} // new updated_at
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<setup.ProductOuterClass.GetEmployeeResponse> getEmployee(
        setup.ProductOuterClass.GetEmployeeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetEmployeeMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_GL_NODES = 0;
  private static final int METHODID_GET_LEDGER = 1;
  private static final int METHODID_GET_LEDGERS = 2;
  private static final int METHODID_GET_ACCOUNT_CHART = 3;
  private static final int METHODID_GET_GL_CLASS = 4;
  private static final int METHODID_GET_PRODUCT = 5;
  private static final int METHODID_GET_BRANCH = 6;
  private static final int METHODID_GET_PRODUCT_CHARGES = 7;
  private static final int METHODID_GET_PRODUCT_LEDGERS = 8;
  private static final int METHODID_GET_BRANCHES = 9;
  private static final int METHODID_GET_GL_TYPE = 10;
  private static final int METHODID_GET_GL_TYPES = 11;
  private static final int METHODID_GET_PRODUCT_BY_IDS = 12;
  private static final int METHODID_GET_PRODUCTS = 13;
  private static final int METHODID_GET_EMPLOYEE = 14;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final SetUpServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(SetUpServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_GL_NODES:
          serviceImpl.getGlNodes((setup.ProductOuterClass.GetGlNodesRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlNodesResponse>) responseObserver);
          break;
        case METHODID_GET_LEDGER:
          serviceImpl.getLedger((setup.ProductOuterClass.GetLedgerRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetLedgerResponse>) responseObserver);
          break;
        case METHODID_GET_LEDGERS:
          serviceImpl.getLedgers((setup.ProductOuterClass.GetLedgersRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetLedgersResponse>) responseObserver);
          break;
        case METHODID_GET_ACCOUNT_CHART:
          serviceImpl.getAccountChart((setup.ProductOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.AccountChartResponse>) responseObserver);
          break;
        case METHODID_GET_GL_CLASS:
          serviceImpl.getGlClass((setup.ProductOuterClass.GetGlClassRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlClassResponse>) responseObserver);
          break;
        case METHODID_GET_PRODUCT:
          serviceImpl.getProduct((setup.ProductOuterClass.GetProductRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductResponse>) responseObserver);
          break;
        case METHODID_GET_BRANCH:
          serviceImpl.getBranch((setup.ProductOuterClass.GetBranchRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetBranchResponse>) responseObserver);
          break;
        case METHODID_GET_PRODUCT_CHARGES:
          serviceImpl.getProductCharges((setup.ProductOuterClass.GetProductChargesRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductChargesResponse>) responseObserver);
          break;
        case METHODID_GET_PRODUCT_LEDGERS:
          serviceImpl.getProductLedgers((setup.ProductOuterClass.GetProductLedgersRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductLedgersResponse>) responseObserver);
          break;
        case METHODID_GET_BRANCHES:
          serviceImpl.getBranches((setup.ProductOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetBranchesResponse>) responseObserver);
          break;
        case METHODID_GET_GL_TYPE:
          serviceImpl.getGlType((setup.ProductOuterClass.GetGlTypeRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlTypeResponse>) responseObserver);
          break;
        case METHODID_GET_GL_TYPES:
          serviceImpl.getGlTypes((setup.ProductOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetGlTypesResponse>) responseObserver);
          break;
        case METHODID_GET_PRODUCT_BY_IDS:
          serviceImpl.getProductByIds((setup.ProductOuterClass.GetProductsById) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductsResponse>) responseObserver);
          break;
        case METHODID_GET_PRODUCTS:
          serviceImpl.getProducts((setup.ProductOuterClass.GetProductsRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetProductsResponse>) responseObserver);
          break;
        case METHODID_GET_EMPLOYEE:
          serviceImpl.getEmployee((setup.ProductOuterClass.GetEmployeeRequest) request,
              (io.grpc.stub.StreamObserver<setup.ProductOuterClass.GetEmployeeResponse>) responseObserver);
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

  private static abstract class SetUpServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SetUpServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return setup.ProductOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SetUpService");
    }
  }

  private static final class SetUpServiceFileDescriptorSupplier
      extends SetUpServiceBaseDescriptorSupplier {
    SetUpServiceFileDescriptorSupplier() {}
  }

  private static final class SetUpServiceMethodDescriptorSupplier
      extends SetUpServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SetUpServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SetUpServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SetUpServiceFileDescriptorSupplier())
              .addMethod(getGetGlNodesMethod())
              .addMethod(getGetLedgerMethod())
              .addMethod(getGetLedgersMethod())
              .addMethod(getGetAccountChartMethod())
              .addMethod(getGetGlClassMethod())
              .addMethod(getGetProductMethod())
              .addMethod(getGetBranchMethod())
              .addMethod(getGetProductChargesMethod())
              .addMethod(getGetProductLedgersMethod())
              .addMethod(getGetBranchesMethod())
              .addMethod(getGetGlTypeMethod())
              .addMethod(getGetGlTypesMethod())
              .addMethod(getGetProductByIdsMethod())
              .addMethod(getGetProductsMethod())
              .addMethod(getGetEmployeeMethod())
              .build();
        }
      }
    }
    return result;
  }
}
