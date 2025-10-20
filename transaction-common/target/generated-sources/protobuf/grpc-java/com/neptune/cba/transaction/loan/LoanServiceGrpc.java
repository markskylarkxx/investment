package com.neptune.cba.transaction.loan;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: loan.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LoanServiceGrpc {

  private LoanServiceGrpc() {}

  public static final String SERVICE_NAME = "com.neptune.cba.LoanService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.DisburseLoanRequest,
      com.neptune.cba.transaction.loan.Response> getDisburseLoanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "disburseLoan",
      requestType = com.neptune.cba.transaction.loan.DisburseLoanRequest.class,
      responseType = com.neptune.cba.transaction.loan.Response.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.DisburseLoanRequest,
      com.neptune.cba.transaction.loan.Response> getDisburseLoanMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.DisburseLoanRequest, com.neptune.cba.transaction.loan.Response> getDisburseLoanMethod;
    if ((getDisburseLoanMethod = LoanServiceGrpc.getDisburseLoanMethod) == null) {
      synchronized (LoanServiceGrpc.class) {
        if ((getDisburseLoanMethod = LoanServiceGrpc.getDisburseLoanMethod) == null) {
          LoanServiceGrpc.getDisburseLoanMethod = getDisburseLoanMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.loan.DisburseLoanRequest, com.neptune.cba.transaction.loan.Response>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "disburseLoan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.DisburseLoanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.Response.getDefaultInstance()))
              .setSchemaDescriptor(new LoanServiceMethodDescriptorSupplier("disburseLoan"))
              .build();
        }
      }
    }
    return getDisburseLoanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.TerminateLoanRequest,
      com.neptune.cba.transaction.loan.Response> getTerminateLoanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "terminateLoan",
      requestType = com.neptune.cba.transaction.loan.TerminateLoanRequest.class,
      responseType = com.neptune.cba.transaction.loan.Response.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.TerminateLoanRequest,
      com.neptune.cba.transaction.loan.Response> getTerminateLoanMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.TerminateLoanRequest, com.neptune.cba.transaction.loan.Response> getTerminateLoanMethod;
    if ((getTerminateLoanMethod = LoanServiceGrpc.getTerminateLoanMethod) == null) {
      synchronized (LoanServiceGrpc.class) {
        if ((getTerminateLoanMethod = LoanServiceGrpc.getTerminateLoanMethod) == null) {
          LoanServiceGrpc.getTerminateLoanMethod = getTerminateLoanMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.loan.TerminateLoanRequest, com.neptune.cba.transaction.loan.Response>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "terminateLoan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.TerminateLoanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.Response.getDefaultInstance()))
              .setSchemaDescriptor(new LoanServiceMethodDescriptorSupplier("terminateLoan"))
              .build();
        }
      }
    }
    return getTerminateLoanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.RepayLoanRequest,
      com.neptune.cba.transaction.loan.Response> getRepayLoanMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "repayLoan",
      requestType = com.neptune.cba.transaction.loan.RepayLoanRequest.class,
      responseType = com.neptune.cba.transaction.loan.Response.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.RepayLoanRequest,
      com.neptune.cba.transaction.loan.Response> getRepayLoanMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.RepayLoanRequest, com.neptune.cba.transaction.loan.Response> getRepayLoanMethod;
    if ((getRepayLoanMethod = LoanServiceGrpc.getRepayLoanMethod) == null) {
      synchronized (LoanServiceGrpc.class) {
        if ((getRepayLoanMethod = LoanServiceGrpc.getRepayLoanMethod) == null) {
          LoanServiceGrpc.getRepayLoanMethod = getRepayLoanMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.loan.RepayLoanRequest, com.neptune.cba.transaction.loan.Response>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "repayLoan"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.RepayLoanRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.Response.getDefaultInstance()))
              .setSchemaDescriptor(new LoanServiceMethodDescriptorSupplier("repayLoan"))
              .build();
        }
      }
    }
    return getRepayLoanMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.repaymentHistoryRequest,
      com.neptune.cba.transaction.loan.LoanHistoryResponse> getRepaymentHistoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "repaymentHistory",
      requestType = com.neptune.cba.transaction.loan.repaymentHistoryRequest.class,
      responseType = com.neptune.cba.transaction.loan.LoanHistoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.repaymentHistoryRequest,
      com.neptune.cba.transaction.loan.LoanHistoryResponse> getRepaymentHistoryMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.repaymentHistoryRequest, com.neptune.cba.transaction.loan.LoanHistoryResponse> getRepaymentHistoryMethod;
    if ((getRepaymentHistoryMethod = LoanServiceGrpc.getRepaymentHistoryMethod) == null) {
      synchronized (LoanServiceGrpc.class) {
        if ((getRepaymentHistoryMethod = LoanServiceGrpc.getRepaymentHistoryMethod) == null) {
          LoanServiceGrpc.getRepaymentHistoryMethod = getRepaymentHistoryMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.loan.repaymentHistoryRequest, com.neptune.cba.transaction.loan.LoanHistoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "repaymentHistory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.repaymentHistoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.LoanHistoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LoanServiceMethodDescriptorSupplier("repaymentHistory"))
              .build();
        }
      }
    }
    return getRepaymentHistoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.LoanAcuraRequest,
      com.neptune.cba.transaction.loan.Response> getLoanAcuraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "loanAcura",
      requestType = com.neptune.cba.transaction.loan.LoanAcuraRequest.class,
      responseType = com.neptune.cba.transaction.loan.Response.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.LoanAcuraRequest,
      com.neptune.cba.transaction.loan.Response> getLoanAcuraMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.loan.LoanAcuraRequest, com.neptune.cba.transaction.loan.Response> getLoanAcuraMethod;
    if ((getLoanAcuraMethod = LoanServiceGrpc.getLoanAcuraMethod) == null) {
      synchronized (LoanServiceGrpc.class) {
        if ((getLoanAcuraMethod = LoanServiceGrpc.getLoanAcuraMethod) == null) {
          LoanServiceGrpc.getLoanAcuraMethod = getLoanAcuraMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.loan.LoanAcuraRequest, com.neptune.cba.transaction.loan.Response>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "loanAcura"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.LoanAcuraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.loan.Response.getDefaultInstance()))
              .setSchemaDescriptor(new LoanServiceMethodDescriptorSupplier("loanAcura"))
              .build();
        }
      }
    }
    return getLoanAcuraMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LoanServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoanServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoanServiceStub>() {
        @java.lang.Override
        public LoanServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoanServiceStub(channel, callOptions);
        }
      };
    return LoanServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LoanServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoanServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoanServiceBlockingStub>() {
        @java.lang.Override
        public LoanServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoanServiceBlockingStub(channel, callOptions);
        }
      };
    return LoanServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LoanServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LoanServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LoanServiceFutureStub>() {
        @java.lang.Override
        public LoanServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LoanServiceFutureStub(channel, callOptions);
        }
      };
    return LoanServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class LoanServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void disburseLoan(com.neptune.cba.transaction.loan.DisburseLoanRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisburseLoanMethod(), responseObserver);
    }

    /**
     */
    public void terminateLoan(com.neptune.cba.transaction.loan.TerminateLoanRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTerminateLoanMethod(), responseObserver);
    }

    /**
     */
    public void repayLoan(com.neptune.cba.transaction.loan.RepayLoanRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRepayLoanMethod(), responseObserver);
    }

    /**
     */
    public void repaymentHistory(com.neptune.cba.transaction.loan.repaymentHistoryRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.LoanHistoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRepaymentHistoryMethod(), responseObserver);
    }

    /**
     */
    public void loanAcura(com.neptune.cba.transaction.loan.LoanAcuraRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getLoanAcuraMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getDisburseLoanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.loan.DisburseLoanRequest,
                com.neptune.cba.transaction.loan.Response>(
                  this, METHODID_DISBURSE_LOAN)))
          .addMethod(
            getTerminateLoanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.loan.TerminateLoanRequest,
                com.neptune.cba.transaction.loan.Response>(
                  this, METHODID_TERMINATE_LOAN)))
          .addMethod(
            getRepayLoanMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.loan.RepayLoanRequest,
                com.neptune.cba.transaction.loan.Response>(
                  this, METHODID_REPAY_LOAN)))
          .addMethod(
            getRepaymentHistoryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.loan.repaymentHistoryRequest,
                com.neptune.cba.transaction.loan.LoanHistoryResponse>(
                  this, METHODID_REPAYMENT_HISTORY)))
          .addMethod(
            getLoanAcuraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.loan.LoanAcuraRequest,
                com.neptune.cba.transaction.loan.Response>(
                  this, METHODID_LOAN_ACURA)))
          .build();
    }
  }

  /**
   */
  public static final class LoanServiceStub extends io.grpc.stub.AbstractAsyncStub<LoanServiceStub> {
    private LoanServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoanServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoanServiceStub(channel, callOptions);
    }

    /**
     */
    public void disburseLoan(com.neptune.cba.transaction.loan.DisburseLoanRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisburseLoanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void terminateLoan(com.neptune.cba.transaction.loan.TerminateLoanRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTerminateLoanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void repayLoan(com.neptune.cba.transaction.loan.RepayLoanRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRepayLoanMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void repaymentHistory(com.neptune.cba.transaction.loan.repaymentHistoryRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.LoanHistoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRepaymentHistoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void loanAcura(com.neptune.cba.transaction.loan.LoanAcuraRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getLoanAcuraMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class LoanServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<LoanServiceBlockingStub> {
    private LoanServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoanServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoanServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.neptune.cba.transaction.loan.Response disburseLoan(com.neptune.cba.transaction.loan.DisburseLoanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisburseLoanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.loan.Response terminateLoan(com.neptune.cba.transaction.loan.TerminateLoanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTerminateLoanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.loan.Response repayLoan(com.neptune.cba.transaction.loan.RepayLoanRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRepayLoanMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.loan.LoanHistoryResponse repaymentHistory(com.neptune.cba.transaction.loan.repaymentHistoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRepaymentHistoryMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.loan.Response loanAcura(com.neptune.cba.transaction.loan.LoanAcuraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getLoanAcuraMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class LoanServiceFutureStub extends io.grpc.stub.AbstractFutureStub<LoanServiceFutureStub> {
    private LoanServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LoanServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LoanServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.loan.Response> disburseLoan(
        com.neptune.cba.transaction.loan.DisburseLoanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisburseLoanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.loan.Response> terminateLoan(
        com.neptune.cba.transaction.loan.TerminateLoanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTerminateLoanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.loan.Response> repayLoan(
        com.neptune.cba.transaction.loan.RepayLoanRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRepayLoanMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.loan.LoanHistoryResponse> repaymentHistory(
        com.neptune.cba.transaction.loan.repaymentHistoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRepaymentHistoryMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.loan.Response> loanAcura(
        com.neptune.cba.transaction.loan.LoanAcuraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getLoanAcuraMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_DISBURSE_LOAN = 0;
  private static final int METHODID_TERMINATE_LOAN = 1;
  private static final int METHODID_REPAY_LOAN = 2;
  private static final int METHODID_REPAYMENT_HISTORY = 3;
  private static final int METHODID_LOAN_ACURA = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final LoanServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(LoanServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_DISBURSE_LOAN:
          serviceImpl.disburseLoan((com.neptune.cba.transaction.loan.DisburseLoanRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response>) responseObserver);
          break;
        case METHODID_TERMINATE_LOAN:
          serviceImpl.terminateLoan((com.neptune.cba.transaction.loan.TerminateLoanRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response>) responseObserver);
          break;
        case METHODID_REPAY_LOAN:
          serviceImpl.repayLoan((com.neptune.cba.transaction.loan.RepayLoanRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response>) responseObserver);
          break;
        case METHODID_REPAYMENT_HISTORY:
          serviceImpl.repaymentHistory((com.neptune.cba.transaction.loan.repaymentHistoryRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.LoanHistoryResponse>) responseObserver);
          break;
        case METHODID_LOAN_ACURA:
          serviceImpl.loanAcura((com.neptune.cba.transaction.loan.LoanAcuraRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.loan.Response>) responseObserver);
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

  private static abstract class LoanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LoanServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.neptune.cba.transaction.loan.Loan.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LoanService");
    }
  }

  private static final class LoanServiceFileDescriptorSupplier
      extends LoanServiceBaseDescriptorSupplier {
    LoanServiceFileDescriptorSupplier() {}
  }

  private static final class LoanServiceMethodDescriptorSupplier
      extends LoanServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    LoanServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (LoanServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LoanServiceFileDescriptorSupplier())
              .addMethod(getDisburseLoanMethod())
              .addMethod(getTerminateLoanMethod())
              .addMethod(getRepayLoanMethod())
              .addMethod(getRepaymentHistoryMethod())
              .addMethod(getLoanAcuraMethod())
              .build();
        }
      }
    }
    return result;
  }
}
