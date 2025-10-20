package com.neptune.cba.transaction.investment;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: investment.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class InvestmentServiceGrpc {

  private InvestmentServiceGrpc() {}

  public static final String SERVICE_NAME = "com.neptune.cba.InvestmentService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.DisburseInvestmentRequest,
      com.neptune.cba.transaction.investment.tdResponse> getDisburseInvestmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "disburseInvestment",
      requestType = com.neptune.cba.transaction.investment.DisburseInvestmentRequest.class,
      responseType = com.neptune.cba.transaction.investment.tdResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.DisburseInvestmentRequest,
      com.neptune.cba.transaction.investment.tdResponse> getDisburseInvestmentMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.DisburseInvestmentRequest, com.neptune.cba.transaction.investment.tdResponse> getDisburseInvestmentMethod;
    if ((getDisburseInvestmentMethod = InvestmentServiceGrpc.getDisburseInvestmentMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getDisburseInvestmentMethod = InvestmentServiceGrpc.getDisburseInvestmentMethod) == null) {
          InvestmentServiceGrpc.getDisburseInvestmentMethod = getDisburseInvestmentMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.investment.DisburseInvestmentRequest, com.neptune.cba.transaction.investment.tdResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "disburseInvestment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.DisburseInvestmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.tdResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("disburseInvestment"))
              .build();
        }
      }
    }
    return getDisburseInvestmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.TerminateInvestmentRequest,
      com.neptune.cba.transaction.investment.tdResponse> getTerminateInvestmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "terminateInvestment",
      requestType = com.neptune.cba.transaction.investment.TerminateInvestmentRequest.class,
      responseType = com.neptune.cba.transaction.investment.tdResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.TerminateInvestmentRequest,
      com.neptune.cba.transaction.investment.tdResponse> getTerminateInvestmentMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.TerminateInvestmentRequest, com.neptune.cba.transaction.investment.tdResponse> getTerminateInvestmentMethod;
    if ((getTerminateInvestmentMethod = InvestmentServiceGrpc.getTerminateInvestmentMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getTerminateInvestmentMethod = InvestmentServiceGrpc.getTerminateInvestmentMethod) == null) {
          InvestmentServiceGrpc.getTerminateInvestmentMethod = getTerminateInvestmentMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.investment.TerminateInvestmentRequest, com.neptune.cba.transaction.investment.tdResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "terminateInvestment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.TerminateInvestmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.tdResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("terminateInvestment"))
              .build();
        }
      }
    }
    return getTerminateInvestmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.topUpInvestmentRequest,
      com.neptune.cba.transaction.investment.tdResponse> getTopUpInvestmentMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "topUpInvestment",
      requestType = com.neptune.cba.transaction.investment.topUpInvestmentRequest.class,
      responseType = com.neptune.cba.transaction.investment.tdResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.topUpInvestmentRequest,
      com.neptune.cba.transaction.investment.tdResponse> getTopUpInvestmentMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.topUpInvestmentRequest, com.neptune.cba.transaction.investment.tdResponse> getTopUpInvestmentMethod;
    if ((getTopUpInvestmentMethod = InvestmentServiceGrpc.getTopUpInvestmentMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getTopUpInvestmentMethod = InvestmentServiceGrpc.getTopUpInvestmentMethod) == null) {
          InvestmentServiceGrpc.getTopUpInvestmentMethod = getTopUpInvestmentMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.investment.topUpInvestmentRequest, com.neptune.cba.transaction.investment.tdResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "topUpInvestment"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.topUpInvestmentRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.tdResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("topUpInvestment"))
              .build();
        }
      }
    }
    return getTopUpInvestmentMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.topUpHistoryRequest,
      com.neptune.cba.transaction.investment.TdHistoryResponse> getToUpHistoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "toUpHistory",
      requestType = com.neptune.cba.transaction.investment.topUpHistoryRequest.class,
      responseType = com.neptune.cba.transaction.investment.TdHistoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.topUpHistoryRequest,
      com.neptune.cba.transaction.investment.TdHistoryResponse> getToUpHistoryMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.topUpHistoryRequest, com.neptune.cba.transaction.investment.TdHistoryResponse> getToUpHistoryMethod;
    if ((getToUpHistoryMethod = InvestmentServiceGrpc.getToUpHistoryMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getToUpHistoryMethod = InvestmentServiceGrpc.getToUpHistoryMethod) == null) {
          InvestmentServiceGrpc.getToUpHistoryMethod = getToUpHistoryMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.investment.topUpHistoryRequest, com.neptune.cba.transaction.investment.TdHistoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "toUpHistory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.topUpHistoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.TdHistoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("toUpHistory"))
              .build();
        }
      }
    }
    return getToUpHistoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.InvestmentAcuraRequest,
      com.neptune.cba.transaction.investment.tdResponse> getInvestmentAcuraMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "investmentAcura",
      requestType = com.neptune.cba.transaction.investment.InvestmentAcuraRequest.class,
      responseType = com.neptune.cba.transaction.investment.tdResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.InvestmentAcuraRequest,
      com.neptune.cba.transaction.investment.tdResponse> getInvestmentAcuraMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.investment.InvestmentAcuraRequest, com.neptune.cba.transaction.investment.tdResponse> getInvestmentAcuraMethod;
    if ((getInvestmentAcuraMethod = InvestmentServiceGrpc.getInvestmentAcuraMethod) == null) {
      synchronized (InvestmentServiceGrpc.class) {
        if ((getInvestmentAcuraMethod = InvestmentServiceGrpc.getInvestmentAcuraMethod) == null) {
          InvestmentServiceGrpc.getInvestmentAcuraMethod = getInvestmentAcuraMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.investment.InvestmentAcuraRequest, com.neptune.cba.transaction.investment.tdResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "investmentAcura"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.InvestmentAcuraRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.investment.tdResponse.getDefaultInstance()))
              .setSchemaDescriptor(new InvestmentServiceMethodDescriptorSupplier("investmentAcura"))
              .build();
        }
      }
    }
    return getInvestmentAcuraMethod;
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
   */
  public static abstract class InvestmentServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void disburseInvestment(com.neptune.cba.transaction.investment.DisburseInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDisburseInvestmentMethod(), responseObserver);
    }

    /**
     */
    public void terminateInvestment(com.neptune.cba.transaction.investment.TerminateInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTerminateInvestmentMethod(), responseObserver);
    }

    /**
     */
    public void topUpInvestment(com.neptune.cba.transaction.investment.topUpInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTopUpInvestmentMethod(), responseObserver);
    }

    /**
     */
    public void toUpHistory(com.neptune.cba.transaction.investment.topUpHistoryRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.TdHistoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getToUpHistoryMethod(), responseObserver);
    }

    /**
     */
    public void investmentAcura(com.neptune.cba.transaction.investment.InvestmentAcuraRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getInvestmentAcuraMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getDisburseInvestmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.investment.DisburseInvestmentRequest,
                com.neptune.cba.transaction.investment.tdResponse>(
                  this, METHODID_DISBURSE_INVESTMENT)))
          .addMethod(
            getTerminateInvestmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.investment.TerminateInvestmentRequest,
                com.neptune.cba.transaction.investment.tdResponse>(
                  this, METHODID_TERMINATE_INVESTMENT)))
          .addMethod(
            getTopUpInvestmentMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.investment.topUpInvestmentRequest,
                com.neptune.cba.transaction.investment.tdResponse>(
                  this, METHODID_TOP_UP_INVESTMENT)))
          .addMethod(
            getToUpHistoryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.investment.topUpHistoryRequest,
                com.neptune.cba.transaction.investment.TdHistoryResponse>(
                  this, METHODID_TO_UP_HISTORY)))
          .addMethod(
            getInvestmentAcuraMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.investment.InvestmentAcuraRequest,
                com.neptune.cba.transaction.investment.tdResponse>(
                  this, METHODID_INVESTMENT_ACURA)))
          .build();
    }
  }

  /**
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
     */
    public void disburseInvestment(com.neptune.cba.transaction.investment.DisburseInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDisburseInvestmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void terminateInvestment(com.neptune.cba.transaction.investment.TerminateInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTerminateInvestmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void topUpInvestment(com.neptune.cba.transaction.investment.topUpInvestmentRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTopUpInvestmentMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void toUpHistory(com.neptune.cba.transaction.investment.topUpHistoryRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.TdHistoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getToUpHistoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void investmentAcura(com.neptune.cba.transaction.investment.InvestmentAcuraRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getInvestmentAcuraMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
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
     */
    public com.neptune.cba.transaction.investment.tdResponse disburseInvestment(com.neptune.cba.transaction.investment.DisburseInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDisburseInvestmentMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.investment.tdResponse terminateInvestment(com.neptune.cba.transaction.investment.TerminateInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTerminateInvestmentMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.investment.tdResponse topUpInvestment(com.neptune.cba.transaction.investment.topUpInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTopUpInvestmentMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.investment.TdHistoryResponse toUpHistory(com.neptune.cba.transaction.investment.topUpHistoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getToUpHistoryMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.investment.tdResponse investmentAcura(com.neptune.cba.transaction.investment.InvestmentAcuraRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getInvestmentAcuraMethod(), getCallOptions(), request);
    }
  }

  /**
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
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.investment.tdResponse> disburseInvestment(
        com.neptune.cba.transaction.investment.DisburseInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDisburseInvestmentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.investment.tdResponse> terminateInvestment(
        com.neptune.cba.transaction.investment.TerminateInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTerminateInvestmentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.investment.tdResponse> topUpInvestment(
        com.neptune.cba.transaction.investment.topUpInvestmentRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTopUpInvestmentMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.investment.TdHistoryResponse> toUpHistory(
        com.neptune.cba.transaction.investment.topUpHistoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getToUpHistoryMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.investment.tdResponse> investmentAcura(
        com.neptune.cba.transaction.investment.InvestmentAcuraRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getInvestmentAcuraMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_DISBURSE_INVESTMENT = 0;
  private static final int METHODID_TERMINATE_INVESTMENT = 1;
  private static final int METHODID_TOP_UP_INVESTMENT = 2;
  private static final int METHODID_TO_UP_HISTORY = 3;
  private static final int METHODID_INVESTMENT_ACURA = 4;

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
        case METHODID_DISBURSE_INVESTMENT:
          serviceImpl.disburseInvestment((com.neptune.cba.transaction.investment.DisburseInvestmentRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse>) responseObserver);
          break;
        case METHODID_TERMINATE_INVESTMENT:
          serviceImpl.terminateInvestment((com.neptune.cba.transaction.investment.TerminateInvestmentRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse>) responseObserver);
          break;
        case METHODID_TOP_UP_INVESTMENT:
          serviceImpl.topUpInvestment((com.neptune.cba.transaction.investment.topUpInvestmentRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse>) responseObserver);
          break;
        case METHODID_TO_UP_HISTORY:
          serviceImpl.toUpHistory((com.neptune.cba.transaction.investment.topUpHistoryRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.TdHistoryResponse>) responseObserver);
          break;
        case METHODID_INVESTMENT_ACURA:
          serviceImpl.investmentAcura((com.neptune.cba.transaction.investment.InvestmentAcuraRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.investment.tdResponse>) responseObserver);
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
      return com.neptune.cba.transaction.investment.Investment.getDescriptor();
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
              .addMethod(getDisburseInvestmentMethod())
              .addMethod(getTerminateInvestmentMethod())
              .addMethod(getTopUpInvestmentMethod())
              .addMethod(getToUpHistoryMethod())
              .addMethod(getInvestmentAcuraMethod())
              .build();
        }
      }
    }
    return result;
  }
}
