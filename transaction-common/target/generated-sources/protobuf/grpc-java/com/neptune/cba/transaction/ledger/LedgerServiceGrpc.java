package com.neptune.cba.transaction.ledger;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: ledger.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class LedgerServiceGrpc {

  private LedgerServiceGrpc() {}

  public static final String SERVICE_NAME = "com.neptune.cba.LedgerService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.ledger.LedgerHistoryRequest,
      com.neptune.cba.transaction.ledger.LedgerHistoryResponse> getHistoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "history",
      requestType = com.neptune.cba.transaction.ledger.LedgerHistoryRequest.class,
      responseType = com.neptune.cba.transaction.ledger.LedgerHistoryResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.ledger.LedgerHistoryRequest,
      com.neptune.cba.transaction.ledger.LedgerHistoryResponse> getHistoryMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.ledger.LedgerHistoryRequest, com.neptune.cba.transaction.ledger.LedgerHistoryResponse> getHistoryMethod;
    if ((getHistoryMethod = LedgerServiceGrpc.getHistoryMethod) == null) {
      synchronized (LedgerServiceGrpc.class) {
        if ((getHistoryMethod = LedgerServiceGrpc.getHistoryMethod) == null) {
          LedgerServiceGrpc.getHistoryMethod = getHistoryMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.ledger.LedgerHistoryRequest, com.neptune.cba.transaction.ledger.LedgerHistoryResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "history"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.ledger.LedgerHistoryRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.ledger.LedgerHistoryResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LedgerServiceMethodDescriptorSupplier("history"))
              .build();
        }
      }
    }
    return getHistoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.ledger.IntraLedgerRequest,
      com.neptune.cba.transaction.ledger.IntraLedgerResponse> getIntraLedgerMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "intraLedger",
      requestType = com.neptune.cba.transaction.ledger.IntraLedgerRequest.class,
      responseType = com.neptune.cba.transaction.ledger.IntraLedgerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.ledger.IntraLedgerRequest,
      com.neptune.cba.transaction.ledger.IntraLedgerResponse> getIntraLedgerMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.ledger.IntraLedgerRequest, com.neptune.cba.transaction.ledger.IntraLedgerResponse> getIntraLedgerMethod;
    if ((getIntraLedgerMethod = LedgerServiceGrpc.getIntraLedgerMethod) == null) {
      synchronized (LedgerServiceGrpc.class) {
        if ((getIntraLedgerMethod = LedgerServiceGrpc.getIntraLedgerMethod) == null) {
          LedgerServiceGrpc.getIntraLedgerMethod = getIntraLedgerMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.ledger.IntraLedgerRequest, com.neptune.cba.transaction.ledger.IntraLedgerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "intraLedger"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.ledger.IntraLedgerRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.ledger.IntraLedgerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new LedgerServiceMethodDescriptorSupplier("intraLedger"))
              .build();
        }
      }
    }
    return getIntraLedgerMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static LedgerServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LedgerServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LedgerServiceStub>() {
        @java.lang.Override
        public LedgerServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LedgerServiceStub(channel, callOptions);
        }
      };
    return LedgerServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static LedgerServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LedgerServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LedgerServiceBlockingStub>() {
        @java.lang.Override
        public LedgerServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LedgerServiceBlockingStub(channel, callOptions);
        }
      };
    return LedgerServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static LedgerServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<LedgerServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<LedgerServiceFutureStub>() {
        @java.lang.Override
        public LedgerServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new LedgerServiceFutureStub(channel, callOptions);
        }
      };
    return LedgerServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class LedgerServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void history(com.neptune.cba.transaction.ledger.LedgerHistoryRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.ledger.LedgerHistoryResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getHistoryMethod(), responseObserver);
    }

    /**
     */
    public void intraLedger(com.neptune.cba.transaction.ledger.IntraLedgerRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.ledger.IntraLedgerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getIntraLedgerMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getHistoryMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.ledger.LedgerHistoryRequest,
                com.neptune.cba.transaction.ledger.LedgerHistoryResponse>(
                  this, METHODID_HISTORY)))
          .addMethod(
            getIntraLedgerMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.ledger.IntraLedgerRequest,
                com.neptune.cba.transaction.ledger.IntraLedgerResponse>(
                  this, METHODID_INTRA_LEDGER)))
          .build();
    }
  }

  /**
   */
  public static final class LedgerServiceStub extends io.grpc.stub.AbstractAsyncStub<LedgerServiceStub> {
    private LedgerServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LedgerServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LedgerServiceStub(channel, callOptions);
    }

    /**
     */
    public void history(com.neptune.cba.transaction.ledger.LedgerHistoryRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.ledger.LedgerHistoryResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getHistoryMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void intraLedger(com.neptune.cba.transaction.ledger.IntraLedgerRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.ledger.IntraLedgerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getIntraLedgerMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class LedgerServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<LedgerServiceBlockingStub> {
    private LedgerServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LedgerServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LedgerServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.neptune.cba.transaction.ledger.LedgerHistoryResponse history(com.neptune.cba.transaction.ledger.LedgerHistoryRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getHistoryMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.ledger.IntraLedgerResponse intraLedger(com.neptune.cba.transaction.ledger.IntraLedgerRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getIntraLedgerMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class LedgerServiceFutureStub extends io.grpc.stub.AbstractFutureStub<LedgerServiceFutureStub> {
    private LedgerServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected LedgerServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new LedgerServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.ledger.LedgerHistoryResponse> history(
        com.neptune.cba.transaction.ledger.LedgerHistoryRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getHistoryMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.ledger.IntraLedgerResponse> intraLedger(
        com.neptune.cba.transaction.ledger.IntraLedgerRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getIntraLedgerMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_HISTORY = 0;
  private static final int METHODID_INTRA_LEDGER = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final LedgerServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(LedgerServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_HISTORY:
          serviceImpl.history((com.neptune.cba.transaction.ledger.LedgerHistoryRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.ledger.LedgerHistoryResponse>) responseObserver);
          break;
        case METHODID_INTRA_LEDGER:
          serviceImpl.intraLedger((com.neptune.cba.transaction.ledger.IntraLedgerRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.ledger.IntraLedgerResponse>) responseObserver);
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

  private static abstract class LedgerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    LedgerServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.neptune.cba.transaction.ledger.Ledger.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("LedgerService");
    }
  }

  private static final class LedgerServiceFileDescriptorSupplier
      extends LedgerServiceBaseDescriptorSupplier {
    LedgerServiceFileDescriptorSupplier() {}
  }

  private static final class LedgerServiceMethodDescriptorSupplier
      extends LedgerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    LedgerServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (LedgerServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new LedgerServiceFileDescriptorSupplier())
              .addMethod(getHistoryMethod())
              .addMethod(getIntraLedgerMethod())
              .build();
        }
      }
    }
    return result;
  }
}
