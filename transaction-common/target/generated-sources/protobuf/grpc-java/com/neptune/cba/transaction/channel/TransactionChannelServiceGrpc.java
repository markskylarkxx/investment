package com.neptune.cba.transaction.channel;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: transactionchannel.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class TransactionChannelServiceGrpc {

  private TransactionChannelServiceGrpc() {}

  public static final String SERVICE_NAME = "com.neptune.cba.TransactionChannelService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.channel.EmptyChannel,
      com.neptune.cba.transaction.channel.TransactionChannelResponse> getTransactionChannelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "transaction_channel",
      requestType = com.neptune.cba.transaction.channel.EmptyChannel.class,
      responseType = com.neptune.cba.transaction.channel.TransactionChannelResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.channel.EmptyChannel,
      com.neptune.cba.transaction.channel.TransactionChannelResponse> getTransactionChannelMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.channel.EmptyChannel, com.neptune.cba.transaction.channel.TransactionChannelResponse> getTransactionChannelMethod;
    if ((getTransactionChannelMethod = TransactionChannelServiceGrpc.getTransactionChannelMethod) == null) {
      synchronized (TransactionChannelServiceGrpc.class) {
        if ((getTransactionChannelMethod = TransactionChannelServiceGrpc.getTransactionChannelMethod) == null) {
          TransactionChannelServiceGrpc.getTransactionChannelMethod = getTransactionChannelMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.channel.EmptyChannel, com.neptune.cba.transaction.channel.TransactionChannelResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "transaction_channel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.channel.EmptyChannel.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.channel.TransactionChannelResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TransactionChannelServiceMethodDescriptorSupplier("transaction_channel"))
              .build();
        }
      }
    }
    return getTransactionChannelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.channel.TransactionChannel,
      com.neptune.cba.transaction.channel.CreateTransactionChannelResponse> getCreateChannelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "create_channel",
      requestType = com.neptune.cba.transaction.channel.TransactionChannel.class,
      responseType = com.neptune.cba.transaction.channel.CreateTransactionChannelResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.channel.TransactionChannel,
      com.neptune.cba.transaction.channel.CreateTransactionChannelResponse> getCreateChannelMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.channel.TransactionChannel, com.neptune.cba.transaction.channel.CreateTransactionChannelResponse> getCreateChannelMethod;
    if ((getCreateChannelMethod = TransactionChannelServiceGrpc.getCreateChannelMethod) == null) {
      synchronized (TransactionChannelServiceGrpc.class) {
        if ((getCreateChannelMethod = TransactionChannelServiceGrpc.getCreateChannelMethod) == null) {
          TransactionChannelServiceGrpc.getCreateChannelMethod = getCreateChannelMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.channel.TransactionChannel, com.neptune.cba.transaction.channel.CreateTransactionChannelResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "create_channel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.channel.TransactionChannel.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.channel.CreateTransactionChannelResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TransactionChannelServiceMethodDescriptorSupplier("create_channel"))
              .build();
        }
      }
    }
    return getCreateChannelMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.channel.DeleteChannelRequest,
      com.neptune.cba.transaction.channel.DeleteChannelResponse> getDeleteChannelMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "delete_channel",
      requestType = com.neptune.cba.transaction.channel.DeleteChannelRequest.class,
      responseType = com.neptune.cba.transaction.channel.DeleteChannelResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.channel.DeleteChannelRequest,
      com.neptune.cba.transaction.channel.DeleteChannelResponse> getDeleteChannelMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.channel.DeleteChannelRequest, com.neptune.cba.transaction.channel.DeleteChannelResponse> getDeleteChannelMethod;
    if ((getDeleteChannelMethod = TransactionChannelServiceGrpc.getDeleteChannelMethod) == null) {
      synchronized (TransactionChannelServiceGrpc.class) {
        if ((getDeleteChannelMethod = TransactionChannelServiceGrpc.getDeleteChannelMethod) == null) {
          TransactionChannelServiceGrpc.getDeleteChannelMethod = getDeleteChannelMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.channel.DeleteChannelRequest, com.neptune.cba.transaction.channel.DeleteChannelResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "delete_channel"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.channel.DeleteChannelRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.channel.DeleteChannelResponse.getDefaultInstance()))
              .setSchemaDescriptor(new TransactionChannelServiceMethodDescriptorSupplier("delete_channel"))
              .build();
        }
      }
    }
    return getDeleteChannelMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static TransactionChannelServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TransactionChannelServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TransactionChannelServiceStub>() {
        @java.lang.Override
        public TransactionChannelServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TransactionChannelServiceStub(channel, callOptions);
        }
      };
    return TransactionChannelServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static TransactionChannelServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TransactionChannelServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TransactionChannelServiceBlockingStub>() {
        @java.lang.Override
        public TransactionChannelServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TransactionChannelServiceBlockingStub(channel, callOptions);
        }
      };
    return TransactionChannelServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static TransactionChannelServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<TransactionChannelServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<TransactionChannelServiceFutureStub>() {
        @java.lang.Override
        public TransactionChannelServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new TransactionChannelServiceFutureStub(channel, callOptions);
        }
      };
    return TransactionChannelServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class TransactionChannelServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void transactionChannel(com.neptune.cba.transaction.channel.EmptyChannel request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.channel.TransactionChannelResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getTransactionChannelMethod(), responseObserver);
    }

    /**
     */
    public void createChannel(com.neptune.cba.transaction.channel.TransactionChannel request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.channel.CreateTransactionChannelResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateChannelMethod(), responseObserver);
    }

    /**
     */
    public void deleteChannel(com.neptune.cba.transaction.channel.DeleteChannelRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.channel.DeleteChannelResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteChannelMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getTransactionChannelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.channel.EmptyChannel,
                com.neptune.cba.transaction.channel.TransactionChannelResponse>(
                  this, METHODID_TRANSACTION_CHANNEL)))
          .addMethod(
            getCreateChannelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.channel.TransactionChannel,
                com.neptune.cba.transaction.channel.CreateTransactionChannelResponse>(
                  this, METHODID_CREATE_CHANNEL)))
          .addMethod(
            getDeleteChannelMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.channel.DeleteChannelRequest,
                com.neptune.cba.transaction.channel.DeleteChannelResponse>(
                  this, METHODID_DELETE_CHANNEL)))
          .build();
    }
  }

  /**
   */
  public static final class TransactionChannelServiceStub extends io.grpc.stub.AbstractAsyncStub<TransactionChannelServiceStub> {
    private TransactionChannelServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TransactionChannelServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TransactionChannelServiceStub(channel, callOptions);
    }

    /**
     */
    public void transactionChannel(com.neptune.cba.transaction.channel.EmptyChannel request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.channel.TransactionChannelResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getTransactionChannelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createChannel(com.neptune.cba.transaction.channel.TransactionChannel request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.channel.CreateTransactionChannelResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateChannelMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteChannel(com.neptune.cba.transaction.channel.DeleteChannelRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.channel.DeleteChannelResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteChannelMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class TransactionChannelServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<TransactionChannelServiceBlockingStub> {
    private TransactionChannelServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TransactionChannelServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TransactionChannelServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.neptune.cba.transaction.channel.TransactionChannelResponse transactionChannel(com.neptune.cba.transaction.channel.EmptyChannel request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getTransactionChannelMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.channel.CreateTransactionChannelResponse createChannel(com.neptune.cba.transaction.channel.TransactionChannel request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateChannelMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.channel.DeleteChannelResponse deleteChannel(com.neptune.cba.transaction.channel.DeleteChannelRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteChannelMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class TransactionChannelServiceFutureStub extends io.grpc.stub.AbstractFutureStub<TransactionChannelServiceFutureStub> {
    private TransactionChannelServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected TransactionChannelServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new TransactionChannelServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.channel.TransactionChannelResponse> transactionChannel(
        com.neptune.cba.transaction.channel.EmptyChannel request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getTransactionChannelMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.channel.CreateTransactionChannelResponse> createChannel(
        com.neptune.cba.transaction.channel.TransactionChannel request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateChannelMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.channel.DeleteChannelResponse> deleteChannel(
        com.neptune.cba.transaction.channel.DeleteChannelRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteChannelMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_TRANSACTION_CHANNEL = 0;
  private static final int METHODID_CREATE_CHANNEL = 1;
  private static final int METHODID_DELETE_CHANNEL = 2;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final TransactionChannelServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(TransactionChannelServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_TRANSACTION_CHANNEL:
          serviceImpl.transactionChannel((com.neptune.cba.transaction.channel.EmptyChannel) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.channel.TransactionChannelResponse>) responseObserver);
          break;
        case METHODID_CREATE_CHANNEL:
          serviceImpl.createChannel((com.neptune.cba.transaction.channel.TransactionChannel) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.channel.CreateTransactionChannelResponse>) responseObserver);
          break;
        case METHODID_DELETE_CHANNEL:
          serviceImpl.deleteChannel((com.neptune.cba.transaction.channel.DeleteChannelRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.channel.DeleteChannelResponse>) responseObserver);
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

  private static abstract class TransactionChannelServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    TransactionChannelServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.neptune.cba.transaction.channel.TransactionChannelProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("TransactionChannelService");
    }
  }

  private static final class TransactionChannelServiceFileDescriptorSupplier
      extends TransactionChannelServiceBaseDescriptorSupplier {
    TransactionChannelServiceFileDescriptorSupplier() {}
  }

  private static final class TransactionChannelServiceMethodDescriptorSupplier
      extends TransactionChannelServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    TransactionChannelServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (TransactionChannelServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new TransactionChannelServiceFileDescriptorSupplier())
              .addMethod(getTransactionChannelMethod())
              .addMethod(getCreateChannelMethod())
              .addMethod(getDeleteChannelMethod())
              .build();
        }
      }
    }
    return result;
  }
}
