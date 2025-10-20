package com.neptune.cba.transaction.easy_pay;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: easypay.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class EasyPayServiceGrpc {

  private EasyPayServiceGrpc() {}

  public static final String SERVICE_NAME = "com.neptune.cba.EasyPayService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.easy_pay.EasyPayRequest,
      com.neptune.cba.transaction.easy_pay.EasyPayResponse> getEasyPayMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "easy_pay",
      requestType = com.neptune.cba.transaction.easy_pay.EasyPayRequest.class,
      responseType = com.neptune.cba.transaction.easy_pay.EasyPayResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.easy_pay.EasyPayRequest,
      com.neptune.cba.transaction.easy_pay.EasyPayResponse> getEasyPayMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.easy_pay.EasyPayRequest, com.neptune.cba.transaction.easy_pay.EasyPayResponse> getEasyPayMethod;
    if ((getEasyPayMethod = EasyPayServiceGrpc.getEasyPayMethod) == null) {
      synchronized (EasyPayServiceGrpc.class) {
        if ((getEasyPayMethod = EasyPayServiceGrpc.getEasyPayMethod) == null) {
          EasyPayServiceGrpc.getEasyPayMethod = getEasyPayMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.easy_pay.EasyPayRequest, com.neptune.cba.transaction.easy_pay.EasyPayResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "easy_pay"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.easy_pay.EasyPayRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.easy_pay.EasyPayResponse.getDefaultInstance()))
              .setSchemaDescriptor(new EasyPayServiceMethodDescriptorSupplier("easy_pay"))
              .build();
        }
      }
    }
    return getEasyPayMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.easy_pay.AllBankRequest,
      com.neptune.cba.transaction.easy_pay.AllBankResponse> getAllBankMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "all_bank",
      requestType = com.neptune.cba.transaction.easy_pay.AllBankRequest.class,
      responseType = com.neptune.cba.transaction.easy_pay.AllBankResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.easy_pay.AllBankRequest,
      com.neptune.cba.transaction.easy_pay.AllBankResponse> getAllBankMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.easy_pay.AllBankRequest, com.neptune.cba.transaction.easy_pay.AllBankResponse> getAllBankMethod;
    if ((getAllBankMethod = EasyPayServiceGrpc.getAllBankMethod) == null) {
      synchronized (EasyPayServiceGrpc.class) {
        if ((getAllBankMethod = EasyPayServiceGrpc.getAllBankMethod) == null) {
          EasyPayServiceGrpc.getAllBankMethod = getAllBankMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.easy_pay.AllBankRequest, com.neptune.cba.transaction.easy_pay.AllBankResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "all_bank"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.easy_pay.AllBankRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.easy_pay.AllBankResponse.getDefaultInstance()))
              .setSchemaDescriptor(new EasyPayServiceMethodDescriptorSupplier("all_bank"))
              .build();
        }
      }
    }
    return getAllBankMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static EasyPayServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EasyPayServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EasyPayServiceStub>() {
        @java.lang.Override
        public EasyPayServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EasyPayServiceStub(channel, callOptions);
        }
      };
    return EasyPayServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static EasyPayServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EasyPayServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EasyPayServiceBlockingStub>() {
        @java.lang.Override
        public EasyPayServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EasyPayServiceBlockingStub(channel, callOptions);
        }
      };
    return EasyPayServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static EasyPayServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EasyPayServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EasyPayServiceFutureStub>() {
        @java.lang.Override
        public EasyPayServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EasyPayServiceFutureStub(channel, callOptions);
        }
      };
    return EasyPayServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class EasyPayServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void easyPay(com.neptune.cba.transaction.easy_pay.EasyPayRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.easy_pay.EasyPayResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEasyPayMethod(), responseObserver);
    }

    /**
     */
    public void allBank(com.neptune.cba.transaction.easy_pay.AllBankRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.easy_pay.AllBankResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAllBankMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getEasyPayMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.easy_pay.EasyPayRequest,
                com.neptune.cba.transaction.easy_pay.EasyPayResponse>(
                  this, METHODID_EASY_PAY)))
          .addMethod(
            getAllBankMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.easy_pay.AllBankRequest,
                com.neptune.cba.transaction.easy_pay.AllBankResponse>(
                  this, METHODID_ALL_BANK)))
          .build();
    }
  }

  /**
   */
  public static final class EasyPayServiceStub extends io.grpc.stub.AbstractAsyncStub<EasyPayServiceStub> {
    private EasyPayServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EasyPayServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EasyPayServiceStub(channel, callOptions);
    }

    /**
     */
    public void easyPay(com.neptune.cba.transaction.easy_pay.EasyPayRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.easy_pay.EasyPayResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEasyPayMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void allBank(com.neptune.cba.transaction.easy_pay.AllBankRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.easy_pay.AllBankResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAllBankMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class EasyPayServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<EasyPayServiceBlockingStub> {
    private EasyPayServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EasyPayServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EasyPayServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.neptune.cba.transaction.easy_pay.EasyPayResponse easyPay(com.neptune.cba.transaction.easy_pay.EasyPayRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEasyPayMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.neptune.cba.transaction.easy_pay.AllBankResponse allBank(com.neptune.cba.transaction.easy_pay.AllBankRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAllBankMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class EasyPayServiceFutureStub extends io.grpc.stub.AbstractFutureStub<EasyPayServiceFutureStub> {
    private EasyPayServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EasyPayServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EasyPayServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.easy_pay.EasyPayResponse> easyPay(
        com.neptune.cba.transaction.easy_pay.EasyPayRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEasyPayMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.easy_pay.AllBankResponse> allBank(
        com.neptune.cba.transaction.easy_pay.AllBankRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAllBankMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_EASY_PAY = 0;
  private static final int METHODID_ALL_BANK = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final EasyPayServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(EasyPayServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_EASY_PAY:
          serviceImpl.easyPay((com.neptune.cba.transaction.easy_pay.EasyPayRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.easy_pay.EasyPayResponse>) responseObserver);
          break;
        case METHODID_ALL_BANK:
          serviceImpl.allBank((com.neptune.cba.transaction.easy_pay.AllBankRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.easy_pay.AllBankResponse>) responseObserver);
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

  private static abstract class EasyPayServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    EasyPayServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.neptune.cba.transaction.easy_pay.Easypay.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("EasyPayService");
    }
  }

  private static final class EasyPayServiceFileDescriptorSupplier
      extends EasyPayServiceBaseDescriptorSupplier {
    EasyPayServiceFileDescriptorSupplier() {}
  }

  private static final class EasyPayServiceMethodDescriptorSupplier
      extends EasyPayServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    EasyPayServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (EasyPayServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new EasyPayServiceFileDescriptorSupplier())
              .addMethod(getEasyPayMethod())
              .addMethod(getAllBankMethod())
              .build();
        }
      }
    }
    return result;
  }
}
