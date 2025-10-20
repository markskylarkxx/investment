package com.neptune.cba.transaction.teller;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: teller.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TellerServiceGrpc {

  private TellerServiceGrpc() {}

  public static final String SERVICE_NAME = "com.neptune.cba.TellerService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest,
      com.neptune.cba.transaction.teller.TellerResponse> getVaultInMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "vaultIn",
      requestType = com.neptune.cba.transaction.teller.vaultRequest.class,
      responseType = com.neptune.cba.transaction.teller.TellerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest,
      com.neptune.cba.transaction.teller.TellerResponse> getVaultInMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest, com.neptune.cba.transaction.teller.TellerResponse> getVaultInMethod;
    if ((getVaultInMethod = TellerServiceGrpc.getVaultInMethod) == null) {
      synchronized (TellerServiceGrpc.class) {
        if ((getVaultInMethod = TellerServiceGrpc.getVaultInMethod) == null) {
          TellerServiceGrpc.getVaultInMethod = getVaultInMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.teller.vaultRequest, com.neptune.cba.transaction.teller.TellerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "vaultIn"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.vaultRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.TellerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TellerServiceMethodDescriptorSupplier("vaultIn"))
              .build();
        }
      }
    }
    return getVaultInMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest,
      com.neptune.cba.transaction.teller.TellerResponse> getVaultOutMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "vaultOut",
      requestType = com.neptune.cba.transaction.teller.vaultRequest.class,
      responseType = com.neptune.cba.transaction.teller.TellerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest,
      com.neptune.cba.transaction.teller.TellerResponse> getVaultOutMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest, com.neptune.cba.transaction.teller.TellerResponse> getVaultOutMethod;
    if ((getVaultOutMethod = TellerServiceGrpc.getVaultOutMethod) == null) {
      synchronized (TellerServiceGrpc.class) {
        if ((getVaultOutMethod = TellerServiceGrpc.getVaultOutMethod) == null) {
          TellerServiceGrpc.getVaultOutMethod = getVaultOutMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.teller.vaultRequest, com.neptune.cba.transaction.teller.TellerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "vaultOut"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.vaultRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.TellerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TellerServiceMethodDescriptorSupplier("vaultOut"))
              .build();
        }
      }
    }
    return getVaultOutMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest,
      com.neptune.cba.transaction.teller.TellerResponse> getSellCashMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "sellCash",
      requestType = com.neptune.cba.transaction.teller.vaultRequest.class,
      responseType = com.neptune.cba.transaction.teller.TellerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest,
      com.neptune.cba.transaction.teller.TellerResponse> getSellCashMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest, com.neptune.cba.transaction.teller.TellerResponse> getSellCashMethod;
    if ((getSellCashMethod = TellerServiceGrpc.getSellCashMethod) == null) {
      synchronized (TellerServiceGrpc.class) {
        if ((getSellCashMethod = TellerServiceGrpc.getSellCashMethod) == null) {
          TellerServiceGrpc.getSellCashMethod = getSellCashMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.teller.vaultRequest, com.neptune.cba.transaction.teller.TellerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "sellCash"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.vaultRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.TellerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TellerServiceMethodDescriptorSupplier("sellCash"))
              .build();
        }
      }
    }
    return getSellCashMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest,
      com.neptune.cba.transaction.teller.TellerResponse> getBuyCashMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "buyCash",
      requestType = com.neptune.cba.transaction.teller.vaultRequest.class,
      responseType = com.neptune.cba.transaction.teller.TellerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest,
      com.neptune.cba.transaction.teller.TellerResponse> getBuyCashMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.vaultRequest, com.neptune.cba.transaction.teller.TellerResponse> getBuyCashMethod;
    if ((getBuyCashMethod = TellerServiceGrpc.getBuyCashMethod) == null) {
      synchronized (TellerServiceGrpc.class) {
        if ((getBuyCashMethod = TellerServiceGrpc.getBuyCashMethod) == null) {
          TellerServiceGrpc.getBuyCashMethod = getBuyCashMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.teller.vaultRequest, com.neptune.cba.transaction.teller.TellerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "buyCash"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.vaultRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.TellerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TellerServiceMethodDescriptorSupplier("buyCash"))
              .build();
        }
      }
    }
    return getBuyCashMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.requestPayload,
      com.neptune.cba.transaction.teller.TellerResponse> getRequestResponseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "requestResponse",
      requestType = com.neptune.cba.transaction.teller.requestPayload.class,
      responseType = com.neptune.cba.transaction.teller.TellerResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.requestPayload,
      com.neptune.cba.transaction.teller.TellerResponse> getRequestResponseMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.requestPayload, com.neptune.cba.transaction.teller.TellerResponse> getRequestResponseMethod;
    if ((getRequestResponseMethod = TellerServiceGrpc.getRequestResponseMethod) == null) {
      synchronized (TellerServiceGrpc.class) {
        if ((getRequestResponseMethod = TellerServiceGrpc.getRequestResponseMethod) == null) {
          TellerServiceGrpc.getRequestResponseMethod = getRequestResponseMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.teller.requestPayload, com.neptune.cba.transaction.teller.TellerResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "requestResponse"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.requestPayload.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.TellerResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TellerServiceMethodDescriptorSupplier("requestResponse"))
              .build();
        }
      }
    }
    return getRequestResponseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.emptyRequest,
      com.neptune.cba.transaction.teller.requestListResponse> getRequestListMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "requestList",
      requestType = com.neptune.cba.transaction.teller.emptyRequest.class,
      responseType = com.neptune.cba.transaction.teller.requestListResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.emptyRequest,
      com.neptune.cba.transaction.teller.requestListResponse> getRequestListMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.teller.emptyRequest, com.neptune.cba.transaction.teller.requestListResponse> getRequestListMethod;
    if ((getRequestListMethod = TellerServiceGrpc.getRequestListMethod) == null) {
      synchronized (TellerServiceGrpc.class) {
        if ((getRequestListMethod = TellerServiceGrpc.getRequestListMethod) == null) {
          TellerServiceGrpc.getRequestListMethod = getRequestListMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.teller.emptyRequest, com.neptune.cba.transaction.teller.requestListResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "requestList"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.emptyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.teller.requestListResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TellerServiceMethodDescriptorSupplier("requestList"))
              .build();
        }
      }
    }
    return getRequestListMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TellerServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TellerServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TellerServiceStub>() {
        @java.lang.Override
        public TellerServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TellerServiceStub(channel, callOptions);
        }
      };
    return TellerServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TellerServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TellerServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TellerServiceBlockingStub>() {
        @java.lang.Override
        public TellerServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TellerServiceBlockingStub(channel, callOptions);
        }
      };
    return TellerServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TellerServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TellerServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TellerServiceFutureStub>() {
        @java.lang.Override
        public TellerServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TellerServiceFutureStub(channel, callOptions);
        }
      };
    return TellerServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class TellerServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void vaultIn(com.neptune.cba.transaction.teller.vaultRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVaultInMethod(), responseObserver);
    }

    /**
     */
    public void vaultOut(com.neptune.cba.transaction.teller.vaultRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getVaultOutMethod(), responseObserver);
    }

    /**
     */
    public void sellCash(com.neptune.cba.transaction.teller.vaultRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSellCashMethod(), responseObserver);
    }

    /**
     */
    public void buyCash(com.neptune.cba.transaction.teller.vaultRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getBuyCashMethod(), responseObserver);
    }

    /**
     */
    public void requestResponse(com.neptune.cba.transaction.teller.requestPayload request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRequestResponseMethod(), responseObserver);
    }

    /**
     */
    public void requestList(com.neptune.cba.transaction.teller.emptyRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.requestListResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRequestListMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getVaultInMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.teller.vaultRequest,
                com.neptune.cba.transaction.teller.TellerResponse>(
                  this, METHODID_VAULT_IN)))
          .addMethod(
            getVaultOutMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.teller.vaultRequest,
                com.neptune.cba.transaction.teller.TellerResponse>(
                  this, METHODID_VAULT_OUT)))
          .addMethod(
            getSellCashMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.teller.vaultRequest,
                com.neptune.cba.transaction.teller.TellerResponse>(
                  this, METHODID_SELL_CASH)))
          .addMethod(
            getBuyCashMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.teller.vaultRequest,
                com.neptune.cba.transaction.teller.TellerResponse>(
                  this, METHODID_BUY_CASH)))
          .addMethod(
            getRequestResponseMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.teller.requestPayload,
                com.neptune.cba.transaction.teller.TellerResponse>(
                  this, METHODID_REQUEST_RESPONSE)))
          .addMethod(
            getRequestListMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.teller.emptyRequest,
                com.neptune.cba.transaction.teller.requestListResponse>(
                  this, METHODID_REQUEST_LIST)))
          .build();
    }
  }

  /**
   */
  public static final class TellerServiceStub extends io.grpc.stub.AbstractAsyncStub<TellerServiceStub> {
    private TellerServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TellerServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TellerServiceStub(channel, callOptions);
    }

    /**
     */
    public void vaultIn(com.neptune.cba.transaction.teller.vaultRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVaultInMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void vaultOut(com.neptune.cba.transaction.teller.vaultRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getVaultOutMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void sellCash(com.neptune.cba.transaction.teller.vaultRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSellCashMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void buyCash(com.neptune.cba.transaction.teller.vaultRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getBuyCashMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void requestResponse(com.neptune.cba.transaction.teller.requestPayload request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRequestResponseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void requestList(com.neptune.cba.transaction.teller.emptyRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.requestListResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRequestListMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TellerServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TellerServiceBlockingStub> {
    private TellerServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TellerServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TellerServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.neptune.cba.transaction.teller.TellerResponse vaultIn(com.neptune.cba.transaction.teller.vaultRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVaultInMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.teller.TellerResponse vaultOut(com.neptune.cba.transaction.teller.vaultRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getVaultOutMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.teller.TellerResponse sellCash(com.neptune.cba.transaction.teller.vaultRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSellCashMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.teller.TellerResponse buyCash(com.neptune.cba.transaction.teller.vaultRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getBuyCashMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.teller.TellerResponse requestResponse(com.neptune.cba.transaction.teller.requestPayload request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRequestResponseMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.teller.requestListResponse requestList(com.neptune.cba.transaction.teller.emptyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRequestListMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TellerServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TellerServiceFutureStub> {
    private TellerServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TellerServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TellerServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.teller.TellerResponse> vaultIn(
        com.neptune.cba.transaction.teller.vaultRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVaultInMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.teller.TellerResponse> vaultOut(
        com.neptune.cba.transaction.teller.vaultRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getVaultOutMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.teller.TellerResponse> sellCash(
        com.neptune.cba.transaction.teller.vaultRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSellCashMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.teller.TellerResponse> buyCash(
        com.neptune.cba.transaction.teller.vaultRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getBuyCashMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.teller.TellerResponse> requestResponse(
        com.neptune.cba.transaction.teller.requestPayload request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRequestResponseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.teller.requestListResponse> requestList(
        com.neptune.cba.transaction.teller.emptyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRequestListMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_VAULT_IN = 0;
  private static final int METHODID_VAULT_OUT = 1;
  private static final int METHODID_SELL_CASH = 2;
  private static final int METHODID_BUY_CASH = 3;
  private static final int METHODID_REQUEST_RESPONSE = 4;
  private static final int METHODID_REQUEST_LIST = 5;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TellerServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TellerServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_VAULT_IN:
          serviceImpl.vaultIn((com.neptune.cba.transaction.teller.vaultRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse>) responseObserver);
          break;
        case METHODID_VAULT_OUT:
          serviceImpl.vaultOut((com.neptune.cba.transaction.teller.vaultRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse>) responseObserver);
          break;
        case METHODID_SELL_CASH:
          serviceImpl.sellCash((com.neptune.cba.transaction.teller.vaultRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse>) responseObserver);
          break;
        case METHODID_BUY_CASH:
          serviceImpl.buyCash((com.neptune.cba.transaction.teller.vaultRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse>) responseObserver);
          break;
        case METHODID_REQUEST_RESPONSE:
          serviceImpl.requestResponse((com.neptune.cba.transaction.teller.requestPayload) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.TellerResponse>) responseObserver);
          break;
        case METHODID_REQUEST_LIST:
          serviceImpl.requestList((com.neptune.cba.transaction.teller.emptyRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.teller.requestListResponse>) responseObserver);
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

  private static abstract class TellerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TellerServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.neptune.cba.transaction.teller.Teller.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TellerService");
    }
  }

  private static final class TellerServiceFileDescriptorSupplier
      extends TellerServiceBaseDescriptorSupplier {
    TellerServiceFileDescriptorSupplier() {}
  }

  private static final class TellerServiceMethodDescriptorSupplier
      extends TellerServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TellerServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TellerServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TellerServiceFileDescriptorSupplier())
              .addMethod(getVaultInMethod())
              .addMethod(getVaultOutMethod())
              .addMethod(getSellCashMethod())
              .addMethod(getBuyCashMethod())
              .addMethod(getRequestResponseMethod())
              .addMethod(getRequestListMethod())
              .build();
        }
      }
    }
    return result;
  }
}
