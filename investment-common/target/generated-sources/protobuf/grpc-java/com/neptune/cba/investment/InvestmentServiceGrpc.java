package com.neptune.cba.investment;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 *expose all
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: investment.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InvestmentServiceGrpc {

  private InvestmentServiceGrpc() {}

  public static final String SERVICE_NAME = "com.neptune.cba.InvestmentService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.AllInvestmentRequest,
      com.neptune.cba.investment.HistoryResponse> getAllInvestmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "allInvestment",
      requestType = com.neptune.cba.investment.AllInvestmentRequest.class,
      responseType = com.neptune.cba.investment.HistoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.AllInvestmentRequest,
      com.neptune.cba.investment.HistoryResponse> getAllInvestmentMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.AllInvestmentRequest, com.neptune.cba.investment.HistoryResponse> getAllInvestmentMethod;
    if ((getAllInvestmentMethod = InvestmentServiceGrpc.getAllInvestmentMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getAllInvestmentMethod = InvestmentServiceGrpc.getAllInvestmentMethod) == null) {
          InvestmentServiceGrpc.getAllInvestmentMethod = getAllInvestmentMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.AllInvestmentRequest, com.neptune.cba.investment.HistoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "allInvestment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.AllInvestmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.HistoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("allInvestment"))
              .build();
        }
      }
    }
    return getAllInvestmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.BookInvestmentRequest,
      com.neptune.cba.investment.GeneralResponse> getBookInvestmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "bookInvestment",
      requestType = com.neptune.cba.investment.BookInvestmentRequest.class,
      responseType = com.neptune.cba.investment.GeneralResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.BookInvestmentRequest,
      com.neptune.cba.investment.GeneralResponse> getBookInvestmentMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.BookInvestmentRequest, com.neptune.cba.investment.GeneralResponse> getBookInvestmentMethod;
    if ((getBookInvestmentMethod = InvestmentServiceGrpc.getBookInvestmentMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getBookInvestmentMethod = InvestmentServiceGrpc.getBookInvestmentMethod) == null) {
          InvestmentServiceGrpc.getBookInvestmentMethod = getBookInvestmentMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.BookInvestmentRequest, com.neptune.cba.investment.GeneralResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "bookInvestment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.BookInvestmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.GeneralResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("bookInvestment"))
              .build();
        }
      }
    }
    return getBookInvestmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.DisburseInvestmentRequest,
      com.neptune.cba.investment.GeneralResponse> getDisburseInvestmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "disburseInvestment",
      requestType = com.neptune.cba.investment.DisburseInvestmentRequest.class,
      responseType = com.neptune.cba.investment.GeneralResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.DisburseInvestmentRequest,
      com.neptune.cba.investment.GeneralResponse> getDisburseInvestmentMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.DisburseInvestmentRequest, com.neptune.cba.investment.GeneralResponse> getDisburseInvestmentMethod;
    if ((getDisburseInvestmentMethod = InvestmentServiceGrpc.getDisburseInvestmentMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getDisburseInvestmentMethod = InvestmentServiceGrpc.getDisburseInvestmentMethod) == null) {
          InvestmentServiceGrpc.getDisburseInvestmentMethod = getDisburseInvestmentMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.DisburseInvestmentRequest, com.neptune.cba.investment.GeneralResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "disburseInvestment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.DisburseInvestmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.GeneralResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("disburseInvestment"))
              .build();
        }
      }
    }
    return getDisburseInvestmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.CalInterestRequest,
      com.neptune.cba.investment.CalInterestResponse> getCalInterestMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "calInterest",
      requestType = com.neptune.cba.investment.CalInterestRequest.class,
      responseType = com.neptune.cba.investment.CalInterestResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.CalInterestRequest,
      com.neptune.cba.investment.CalInterestResponse> getCalInterestMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.CalInterestRequest, com.neptune.cba.investment.CalInterestResponse> getCalInterestMethod;
    if ((getCalInterestMethod = InvestmentServiceGrpc.getCalInterestMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getCalInterestMethod = InvestmentServiceGrpc.getCalInterestMethod) == null) {
          InvestmentServiceGrpc.getCalInterestMethod = getCalInterestMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.CalInterestRequest, com.neptune.cba.investment.CalInterestResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "calInterest"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.CalInterestRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.CalInterestResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("calInterest"))
              .build();
        }
      }
    }
    return getCalInterestMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.TerminateInvestmentRequest,
      com.neptune.cba.investment.GeneralResponse> getTerminateInvestmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "terminateInvestment",
      requestType = com.neptune.cba.investment.TerminateInvestmentRequest.class,
      responseType = com.neptune.cba.investment.GeneralResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.TerminateInvestmentRequest,
      com.neptune.cba.investment.GeneralResponse> getTerminateInvestmentMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.TerminateInvestmentRequest, com.neptune.cba.investment.GeneralResponse> getTerminateInvestmentMethod;
    if ((getTerminateInvestmentMethod = InvestmentServiceGrpc.getTerminateInvestmentMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getTerminateInvestmentMethod = InvestmentServiceGrpc.getTerminateInvestmentMethod) == null) {
          InvestmentServiceGrpc.getTerminateInvestmentMethod = getTerminateInvestmentMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.TerminateInvestmentRequest, com.neptune.cba.investment.GeneralResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "terminateInvestment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.TerminateInvestmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.GeneralResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("terminateInvestment"))
              .build();
        }
      }
    }
    return getTerminateInvestmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.UpdateInvestmentRequest,
      com.neptune.cba.investment.GeneralResponse> getUpdateInvestmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "updateInvestment",
      requestType = com.neptune.cba.investment.UpdateInvestmentRequest.class,
      responseType = com.neptune.cba.investment.GeneralResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.UpdateInvestmentRequest,
      com.neptune.cba.investment.GeneralResponse> getUpdateInvestmentMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.UpdateInvestmentRequest, com.neptune.cba.investment.GeneralResponse> getUpdateInvestmentMethod;
    if ((getUpdateInvestmentMethod = InvestmentServiceGrpc.getUpdateInvestmentMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getUpdateInvestmentMethod = InvestmentServiceGrpc.getUpdateInvestmentMethod) == null) {
          InvestmentServiceGrpc.getUpdateInvestmentMethod = getUpdateInvestmentMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.UpdateInvestmentRequest, com.neptune.cba.investment.GeneralResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "updateInvestment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.UpdateInvestmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.GeneralResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("updateInvestment"))
              .build();
        }
      }
    }
    return getUpdateInvestmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.CustomerInvestmentRequest,
      com.neptune.cba.investment.HistoryResponse> getAllCustomerInvestmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "allCustomerInvestment",
      requestType = com.neptune.cba.investment.CustomerInvestmentRequest.class,
      responseType = com.neptune.cba.investment.HistoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.CustomerInvestmentRequest,
      com.neptune.cba.investment.HistoryResponse> getAllCustomerInvestmentMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.CustomerInvestmentRequest, com.neptune.cba.investment.HistoryResponse> getAllCustomerInvestmentMethod;
    if ((getAllCustomerInvestmentMethod = InvestmentServiceGrpc.getAllCustomerInvestmentMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getAllCustomerInvestmentMethod = InvestmentServiceGrpc.getAllCustomerInvestmentMethod) == null) {
          InvestmentServiceGrpc.getAllCustomerInvestmentMethod = getAllCustomerInvestmentMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.CustomerInvestmentRequest, com.neptune.cba.investment.HistoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "allCustomerInvestment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.CustomerInvestmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.HistoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("allCustomerInvestment"))
              .build();
        }
      }
    }
    return getAllCustomerInvestmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.PeriodListRequest,
      com.neptune.cba.investment.PeriodListResponse> getGetPeriodListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getPeriodList",
      requestType = com.neptune.cba.investment.PeriodListRequest.class,
      responseType = com.neptune.cba.investment.PeriodListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.PeriodListRequest,
      com.neptune.cba.investment.PeriodListResponse> getGetPeriodListMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.PeriodListRequest, com.neptune.cba.investment.PeriodListResponse> getGetPeriodListMethod;
    if ((getGetPeriodListMethod = InvestmentServiceGrpc.getGetPeriodListMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getGetPeriodListMethod = InvestmentServiceGrpc.getGetPeriodListMethod) == null) {
          InvestmentServiceGrpc.getGetPeriodListMethod = getGetPeriodListMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.PeriodListRequest, com.neptune.cba.investment.PeriodListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getPeriodList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.PeriodListRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.PeriodListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("getPeriodList"))
              .build();
        }
      }
    }
    return getGetPeriodListMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.InvestmentDetailsRequest,
      com.neptune.cba.investment.InvestmentDetailsResponse> getInvestmentDetailsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "investmentDetails",
      requestType = com.neptune.cba.investment.InvestmentDetailsRequest.class,
      responseType = com.neptune.cba.investment.InvestmentDetailsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.InvestmentDetailsRequest,
      com.neptune.cba.investment.InvestmentDetailsResponse> getInvestmentDetailsMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.InvestmentDetailsRequest, com.neptune.cba.investment.InvestmentDetailsResponse> getInvestmentDetailsMethod;
    if ((getInvestmentDetailsMethod = InvestmentServiceGrpc.getInvestmentDetailsMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getInvestmentDetailsMethod = InvestmentServiceGrpc.getInvestmentDetailsMethod) == null) {
          InvestmentServiceGrpc.getInvestmentDetailsMethod = getInvestmentDetailsMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.InvestmentDetailsRequest, com.neptune.cba.investment.InvestmentDetailsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "investmentDetails"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.InvestmentDetailsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.InvestmentDetailsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("investmentDetails"))
              .build();
        }
      }
    }
    return getInvestmentDetailsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.investmentAccrualsRequest,
      com.neptune.cba.investment.investmentAccrualsResponse> getInvestmentAccrualsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "investmentAccruals",
      requestType = com.neptune.cba.investment.investmentAccrualsRequest.class,
      responseType = com.neptune.cba.investment.investmentAccrualsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.investmentAccrualsRequest,
      com.neptune.cba.investment.investmentAccrualsResponse> getInvestmentAccrualsMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.investmentAccrualsRequest, com.neptune.cba.investment.investmentAccrualsResponse> getInvestmentAccrualsMethod;
    if ((getInvestmentAccrualsMethod = InvestmentServiceGrpc.getInvestmentAccrualsMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getInvestmentAccrualsMethod = InvestmentServiceGrpc.getInvestmentAccrualsMethod) == null) {
          InvestmentServiceGrpc.getInvestmentAccrualsMethod = getInvestmentAccrualsMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.investmentAccrualsRequest, com.neptune.cba.investment.investmentAccrualsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "investmentAccruals"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.investmentAccrualsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.investmentAccrualsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("investmentAccruals"))
              .build();
        }
      }
    }
    return getInvestmentAccrualsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.migrateRequest,
      com.neptune.cba.investment.migrateResponse> getMigrageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "migrage",
      requestType = com.neptune.cba.investment.migrateRequest.class,
      responseType = com.neptune.cba.investment.migrateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.migrateRequest,
      com.neptune.cba.investment.migrateResponse> getMigrageMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.migrateRequest, com.neptune.cba.investment.migrateResponse> getMigrageMethod;
    if ((getMigrageMethod = InvestmentServiceGrpc.getMigrageMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getMigrageMethod = InvestmentServiceGrpc.getMigrageMethod) == null) {
          InvestmentServiceGrpc.getMigrageMethod = getMigrageMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.migrateRequest, com.neptune.cba.investment.migrateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "migrage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.migrateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.migrateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("migrage"))
              .build();
        }
      }
    }
    return getMigrageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.AccuralStatusRequest,
      com.neptune.cba.investment.Response> getInvAccuralStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "invAccuralStatus",
      requestType = com.neptune.cba.investment.AccuralStatusRequest.class,
      responseType = com.neptune.cba.investment.Response.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.AccuralStatusRequest,
      com.neptune.cba.investment.Response> getInvAccuralStatusMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.AccuralStatusRequest, com.neptune.cba.investment.Response> getInvAccuralStatusMethod;
    if ((getInvAccuralStatusMethod = InvestmentServiceGrpc.getInvAccuralStatusMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getInvAccuralStatusMethod = InvestmentServiceGrpc.getInvAccuralStatusMethod) == null) {
          InvestmentServiceGrpc.getInvAccuralStatusMethod = getInvAccuralStatusMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.AccuralStatusRequest, com.neptune.cba.investment.Response>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "invAccuralStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.AccuralStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.Response.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("invAccuralStatus"))
              .build();
        }
      }
    }
    return getInvAccuralStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.investment.AccrualsByDateRequest,
      com.neptune.cba.investment.AccrualsByDateResponse> getGetAccrualsByDateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getAccrualsByDate",
      requestType = com.neptune.cba.investment.AccrualsByDateRequest.class,
      responseType = com.neptune.cba.investment.AccrualsByDateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.investment.AccrualsByDateRequest,
      com.neptune.cba.investment.AccrualsByDateResponse> getGetAccrualsByDateMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.investment.AccrualsByDateRequest, com.neptune.cba.investment.AccrualsByDateResponse> getGetAccrualsByDateMethod;
    if ((getGetAccrualsByDateMethod = InvestmentServiceGrpc.getGetAccrualsByDateMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getGetAccrualsByDateMethod = InvestmentServiceGrpc.getGetAccrualsByDateMethod) == null) {
          InvestmentServiceGrpc.getGetAccrualsByDateMethod = getGetAccrualsByDateMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.investment.AccrualsByDateRequest, com.neptune.cba.investment.AccrualsByDateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getAccrualsByDate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.AccrualsByDateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.investment.AccrualsByDateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("getAccrualsByDate"))
              .build();
        }
      }
    }
    return getGetAccrualsByDateMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static InvestmentServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InvestmentServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InvestmentServiceStub>() {
        @java.lang.Override
        public InvestmentServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InvestmentServiceStub(channel, callOptions);
        }
      };
    return InvestmentServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static InvestmentServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InvestmentServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InvestmentServiceBlockingStub>() {
        @java.lang.Override
        public InvestmentServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InvestmentServiceBlockingStub(channel, callOptions);
        }
      };
    return InvestmentServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static InvestmentServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<InvestmentServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<InvestmentServiceFutureStub>() {
        @java.lang.Override
        public InvestmentServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new InvestmentServiceFutureStub(channel, callOptions);
        }
      };
    return InvestmentServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   *expose all
   * </pre>
   */
  public static abstract class InvestmentServiceImplBase implements io.grpc.BindableService {

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void allInvestment(com.neptune.cba.investment.AllInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.HistoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAllInvestmentMethod(), responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void bookInvestment(com.neptune.cba.investment.BookInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBookInvestmentMethod(), responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void disburseInvestment(com.neptune.cba.investment.DisburseInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisburseInvestmentMethod(), responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void calInterest(com.neptune.cba.investment.CalInterestRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.CalInterestResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCalInterestMethod(), responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void terminateInvestment(com.neptune.cba.investment.TerminateInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTerminateInvestmentMethod(), responseObserver);
    }

    /**
     * <pre>
     * exposeable
     * </pre>
     */
    public void updateInvestment(com.neptune.cba.investment.UpdateInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateInvestmentMethod(), responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void allCustomerInvestment(com.neptune.cba.investment.CustomerInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.HistoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAllCustomerInvestmentMethod(), responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void getPeriodList(com.neptune.cba.investment.PeriodListRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.PeriodListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPeriodListMethod(), responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void investmentDetails(com.neptune.cba.investment.InvestmentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.InvestmentDetailsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInvestmentDetailsMethod(), responseObserver);
    }

    /**
     * <pre>
     *end of day
     * </pre>
     */
    public void investmentAccruals(com.neptune.cba.investment.investmentAccrualsRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.investmentAccrualsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInvestmentAccrualsMethod(), responseObserver);
    }

    /**
     */
    public void migrage(com.neptune.cba.investment.migrateRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.migrateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getMigrageMethod(), responseObserver);
    }

    /**
     */
    public void invAccuralStatus(com.neptune.cba.investment.AccuralStatusRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.Response> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInvAccuralStatusMethod(), responseObserver);
    }

    /**
     */
    public void getAccrualsByDate(com.neptune.cba.investment.AccrualsByDateRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.AccrualsByDateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAccrualsByDateMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getAllInvestmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.AllInvestmentRequest,
                com.neptune.cba.investment.HistoryResponse>(
                  this, METHODID_ALL_INVESTMENT)))
          .addMethod(
            getBookInvestmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.BookInvestmentRequest,
                com.neptune.cba.investment.GeneralResponse>(
                  this, METHODID_BOOK_INVESTMENT)))
          .addMethod(
            getDisburseInvestmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.DisburseInvestmentRequest,
                com.neptune.cba.investment.GeneralResponse>(
                  this, METHODID_DISBURSE_INVESTMENT)))
          .addMethod(
            getCalInterestMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.CalInterestRequest,
                com.neptune.cba.investment.CalInterestResponse>(
                  this, METHODID_CAL_INTEREST)))
          .addMethod(
            getTerminateInvestmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.TerminateInvestmentRequest,
                com.neptune.cba.investment.GeneralResponse>(
                  this, METHODID_TERMINATE_INVESTMENT)))
          .addMethod(
            getUpdateInvestmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.UpdateInvestmentRequest,
                com.neptune.cba.investment.GeneralResponse>(
                  this, METHODID_UPDATE_INVESTMENT)))
          .addMethod(
            getAllCustomerInvestmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.CustomerInvestmentRequest,
                com.neptune.cba.investment.HistoryResponse>(
                  this, METHODID_ALL_CUSTOMER_INVESTMENT)))
          .addMethod(
            getGetPeriodListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.PeriodListRequest,
                com.neptune.cba.investment.PeriodListResponse>(
                  this, METHODID_GET_PERIOD_LIST)))
          .addMethod(
            getInvestmentDetailsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.InvestmentDetailsRequest,
                com.neptune.cba.investment.InvestmentDetailsResponse>(
                  this, METHODID_INVESTMENT_DETAILS)))
          .addMethod(
            getInvestmentAccrualsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.investmentAccrualsRequest,
                com.neptune.cba.investment.investmentAccrualsResponse>(
                  this, METHODID_INVESTMENT_ACCRUALS)))
          .addMethod(
            getMigrageMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.migrateRequest,
                com.neptune.cba.investment.migrateResponse>(
                  this, METHODID_MIGRAGE)))
          .addMethod(
            getInvAccuralStatusMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.AccuralStatusRequest,
                com.neptune.cba.investment.Response>(
                  this, METHODID_INV_ACCURAL_STATUS)))
          .addMethod(
            getGetAccrualsByDateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.investment.AccrualsByDateRequest,
                com.neptune.cba.investment.AccrualsByDateResponse>(
                  this, METHODID_GET_ACCRUALS_BY_DATE)))
          .build();
    }
  }

  /**
   * <pre>
   *expose all
   * </pre>
   */
  public static final class InvestmentServiceStub extends io.grpc.stub.AbstractAsyncStub<InvestmentServiceStub> {
    private InvestmentServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InvestmentServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InvestmentServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void allInvestment(com.neptune.cba.investment.AllInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.HistoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAllInvestmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void bookInvestment(com.neptune.cba.investment.BookInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBookInvestmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void disburseInvestment(com.neptune.cba.investment.DisburseInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisburseInvestmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void calInterest(com.neptune.cba.investment.CalInterestRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.CalInterestResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCalInterestMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void terminateInvestment(com.neptune.cba.investment.TerminateInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTerminateInvestmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * exposeable
     * </pre>
     */
    public void updateInvestment(com.neptune.cba.investment.UpdateInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateInvestmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void allCustomerInvestment(com.neptune.cba.investment.CustomerInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.HistoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAllCustomerInvestmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void getPeriodList(com.neptune.cba.investment.PeriodListRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.PeriodListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPeriodListMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public void investmentDetails(com.neptune.cba.investment.InvestmentDetailsRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.InvestmentDetailsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInvestmentDetailsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     *end of day
     * </pre>
     */
    public void investmentAccruals(com.neptune.cba.investment.investmentAccrualsRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.investmentAccrualsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInvestmentAccrualsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void migrage(com.neptune.cba.investment.migrateRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.migrateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getMigrageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void invAccuralStatus(com.neptune.cba.investment.AccuralStatusRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.Response> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInvAccuralStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAccrualsByDate(com.neptune.cba.investment.AccrualsByDateRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.investment.AccrualsByDateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAccrualsByDateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * <pre>
   *expose all
   * </pre>
   */
  public static final class InvestmentServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<InvestmentServiceBlockingStub> {
    private InvestmentServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InvestmentServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InvestmentServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.neptune.cba.investment.HistoryResponse allInvestment(com.neptune.cba.investment.AllInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAllInvestmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.neptune.cba.investment.GeneralResponse bookInvestment(com.neptune.cba.investment.BookInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBookInvestmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.neptune.cba.investment.GeneralResponse disburseInvestment(com.neptune.cba.investment.DisburseInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisburseInvestmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.neptune.cba.investment.CalInterestResponse calInterest(com.neptune.cba.investment.CalInterestRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCalInterestMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.neptune.cba.investment.GeneralResponse terminateInvestment(com.neptune.cba.investment.TerminateInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTerminateInvestmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * exposeable
     * </pre>
     */
    public com.neptune.cba.investment.GeneralResponse updateInvestment(com.neptune.cba.investment.UpdateInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateInvestmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.neptune.cba.investment.HistoryResponse allCustomerInvestment(com.neptune.cba.investment.CustomerInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAllCustomerInvestmentMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.neptune.cba.investment.PeriodListResponse getPeriodList(com.neptune.cba.investment.PeriodListRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPeriodListMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.neptune.cba.investment.InvestmentDetailsResponse investmentDetails(com.neptune.cba.investment.InvestmentDetailsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInvestmentDetailsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     *end of day
     * </pre>
     */
    public com.neptune.cba.investment.investmentAccrualsResponse investmentAccruals(com.neptune.cba.investment.investmentAccrualsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInvestmentAccrualsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.investment.migrateResponse migrage(com.neptune.cba.investment.migrateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getMigrageMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.investment.Response invAccuralStatus(com.neptune.cba.investment.AccuralStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInvAccuralStatusMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.investment.AccrualsByDateResponse getAccrualsByDate(com.neptune.cba.investment.AccrualsByDateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAccrualsByDateMethod(), getCallOptions(), request);
    }
  }

  /**
   * <pre>
   *expose all
   * </pre>
   */
  public static final class InvestmentServiceFutureStub extends io.grpc.stub.AbstractFutureStub<InvestmentServiceFutureStub> {
    private InvestmentServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected InvestmentServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new InvestmentServiceFutureStub(channel, callOptions);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.HistoryResponse> allInvestment(
        com.neptune.cba.investment.AllInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAllInvestmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.GeneralResponse> bookInvestment(
        com.neptune.cba.investment.BookInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBookInvestmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.GeneralResponse> disburseInvestment(
        com.neptune.cba.investment.DisburseInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisburseInvestmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.CalInterestResponse> calInterest(
        com.neptune.cba.investment.CalInterestRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCalInterestMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.GeneralResponse> terminateInvestment(
        com.neptune.cba.investment.TerminateInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTerminateInvestmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     * exposeable
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.GeneralResponse> updateInvestment(
        com.neptune.cba.investment.UpdateInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateInvestmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.HistoryResponse> allCustomerInvestment(
        com.neptune.cba.investment.CustomerInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAllCustomerInvestmentMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.PeriodListResponse> getPeriodList(
        com.neptune.cba.investment.PeriodListRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPeriodListMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *exposeable
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.InvestmentDetailsResponse> investmentDetails(
        com.neptune.cba.investment.InvestmentDetailsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInvestmentDetailsMethod(), getCallOptions()), request);
    }

    /**
     * <pre>
     *end of day
     * </pre>
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.investmentAccrualsResponse> investmentAccruals(
        com.neptune.cba.investment.investmentAccrualsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInvestmentAccrualsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.migrateResponse> migrage(
        com.neptune.cba.investment.migrateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getMigrageMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.Response> invAccuralStatus(
        com.neptune.cba.investment.AccuralStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInvAccuralStatusMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.investment.AccrualsByDateResponse> getAccrualsByDate(
        com.neptune.cba.investment.AccrualsByDateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAccrualsByDateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ALL_INVESTMENT = 0;
  private static final int METHODID_BOOK_INVESTMENT = 1;
  private static final int METHODID_DISBURSE_INVESTMENT = 2;
  private static final int METHODID_CAL_INTEREST = 3;
  private static final int METHODID_TERMINATE_INVESTMENT = 4;
  private static final int METHODID_UPDATE_INVESTMENT = 5;
  private static final int METHODID_ALL_CUSTOMER_INVESTMENT = 6;
  private static final int METHODID_GET_PERIOD_LIST = 7;
  private static final int METHODID_INVESTMENT_DETAILS = 8;
  private static final int METHODID_INVESTMENT_ACCRUALS = 9;
  private static final int METHODID_MIGRAGE = 10;
  private static final int METHODID_INV_ACCURAL_STATUS = 11;
  private static final int METHODID_GET_ACCRUALS_BY_DATE = 12;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final InvestmentServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(InvestmentServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_ALL_INVESTMENT:
          serviceImpl.allInvestment((com.neptune.cba.investment.AllInvestmentRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.HistoryResponse>) responseObserver);
          break;
        case METHODID_BOOK_INVESTMENT:
          serviceImpl.bookInvestment((com.neptune.cba.investment.BookInvestmentRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse>) responseObserver);
          break;
        case METHODID_DISBURSE_INVESTMENT:
          serviceImpl.disburseInvestment((com.neptune.cba.investment.DisburseInvestmentRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse>) responseObserver);
          break;
        case METHODID_CAL_INTEREST:
          serviceImpl.calInterest((com.neptune.cba.investment.CalInterestRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.CalInterestResponse>) responseObserver);
          break;
        case METHODID_TERMINATE_INVESTMENT:
          serviceImpl.terminateInvestment((com.neptune.cba.investment.TerminateInvestmentRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse>) responseObserver);
          break;
        case METHODID_UPDATE_INVESTMENT:
          serviceImpl.updateInvestment((com.neptune.cba.investment.UpdateInvestmentRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.GeneralResponse>) responseObserver);
          break;
        case METHODID_ALL_CUSTOMER_INVESTMENT:
          serviceImpl.allCustomerInvestment((com.neptune.cba.investment.CustomerInvestmentRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.HistoryResponse>) responseObserver);
          break;
        case METHODID_GET_PERIOD_LIST:
          serviceImpl.getPeriodList((com.neptune.cba.investment.PeriodListRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.PeriodListResponse>) responseObserver);
          break;
        case METHODID_INVESTMENT_DETAILS:
          serviceImpl.investmentDetails((com.neptune.cba.investment.InvestmentDetailsRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.InvestmentDetailsResponse>) responseObserver);
          break;
        case METHODID_INVESTMENT_ACCRUALS:
          serviceImpl.investmentAccruals((com.neptune.cba.investment.investmentAccrualsRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.investmentAccrualsResponse>) responseObserver);
          break;
        case METHODID_MIGRAGE:
          serviceImpl.migrage((com.neptune.cba.investment.migrateRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.migrateResponse>) responseObserver);
          break;
        case METHODID_INV_ACCURAL_STATUS:
          serviceImpl.invAccuralStatus((com.neptune.cba.investment.AccuralStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.Response>) responseObserver);
          break;
        case METHODID_GET_ACCRUALS_BY_DATE:
          serviceImpl.getAccrualsByDate((com.neptune.cba.investment.AccrualsByDateRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.investment.AccrualsByDateResponse>) responseObserver);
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

  private static abstract class InvestmentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    InvestmentServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.neptune.cba.investment.Investment.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("InvestmentService");
    }
  }

  private static final class InvestmentServiceFileDescriptorSupplier
      extends InvestmentServiceBaseDescriptorSupplier {
    InvestmentServiceFileDescriptorSupplier() {}
  }

  private static final class InvestmentServiceMethodDescriptorSupplier
      extends InvestmentServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    InvestmentServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (InvestmentServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new InvestmentServiceFileDescriptorSupplier())
              .addMethod(getAllInvestmentMethod())
              .addMethod(getBookInvestmentMethod())
              .addMethod(getDisburseInvestmentMethod())
              .addMethod(getCalInterestMethod())
              .addMethod(getTerminateInvestmentMethod())
              .addMethod(getUpdateInvestmentMethod())
              .addMethod(getAllCustomerInvestmentMethod())
              .addMethod(getGetPeriodListMethod())
              .addMethod(getInvestmentDetailsMethod())
              .addMethod(getInvestmentAccrualsMethod())
              .addMethod(getMigrageMethod())
              .addMethod(getInvAccuralStatusMethod())
              .addMethod(getGetAccrualsByDateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
