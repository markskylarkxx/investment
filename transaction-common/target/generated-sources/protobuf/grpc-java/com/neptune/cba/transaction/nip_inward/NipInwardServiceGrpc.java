package com.neptune.cba.transaction.nip_inward;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.51.0)",
    comments = "Source: nipinward.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class NipInwardServiceGrpc {

  private NipInwardServiceGrpc() {}

  public static final String SERVICE_NAME = "com.neptune.cba.NipInwardService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.neptune.cba.transaction.nip_inward.NipInwardRequest,
      com.neptune.cba.transaction.nip_inward.NipInwardResponse> getNipInwardMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "nip_inward",
      requestType = com.neptune.cba.transaction.nip_inward.NipInwardRequest.class,
      responseType = com.neptune.cba.transaction.nip_inward.NipInwardResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.neptune.cba.transaction.nip_inward.NipInwardRequest,
      com.neptune.cba.transaction.nip_inward.NipInwardResponse> getNipInwardMethod() {
    io.grpc.MethodDescriptor<com.neptune.cba.transaction.nip_inward.NipInwardRequest, com.neptune.cba.transaction.nip_inward.NipInwardResponse> getNipInwardMethod;
    if ((getNipInwardMethod = NipInwardServiceGrpc.getNipInwardMethod) == null) {
      synchronized (NipInwardServiceGrpc.class) {
        if ((getNipInwardMethod = NipInwardServiceGrpc.getNipInwardMethod) == null) {
          NipInwardServiceGrpc.getNipInwardMethod = getNipInwardMethod =
              io.grpc.MethodDescriptor.<com.neptune.cba.transaction.nip_inward.NipInwardRequest, com.neptune.cba.transaction.nip_inward.NipInwardResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "nip_inward"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.nip_inward.NipInwardRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.neptune.cba.transaction.nip_inward.NipInwardResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NipInwardServiceMethodDescriptorSupplier("nip_inward"))
              .build();
        }
      }
    }
    return getNipInwardMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static NipInwardServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NipInwardServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NipInwardServiceStub>() {
        @java.lang.Override
        public NipInwardServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NipInwardServiceStub(channel, callOptions);
        }
      };
    return NipInwardServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static NipInwardServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NipInwardServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NipInwardServiceBlockingStub>() {
        @java.lang.Override
        public NipInwardServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NipInwardServiceBlockingStub(channel, callOptions);
        }
      };
    return NipInwardServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static NipInwardServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NipInwardServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NipInwardServiceFutureStub>() {
        @java.lang.Override
        public NipInwardServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NipInwardServiceFutureStub(channel, callOptions);
        }
      };
    return NipInwardServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class NipInwardServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void nipInward(com.neptune.cba.transaction.nip_inward.NipInwardRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.nip_inward.NipInwardResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNipInwardMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNipInwardMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                com.neptune.cba.transaction.nip_inward.NipInwardRequest,
                com.neptune.cba.transaction.nip_inward.NipInwardResponse>(
                  this, METHODID_NIP_INWARD)))
          .build();
    }
  }

  /**
   */
  public static final class NipInwardServiceStub extends io.grpc.stub.AbstractAsyncStub<NipInwardServiceStub> {
    private NipInwardServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NipInwardServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NipInwardServiceStub(channel, callOptions);
    }

    /**
     */
    public void nipInward(com.neptune.cba.transaction.nip_inward.NipInwardRequest request,
        io.grpc.stub.StreamObserver<com.neptune.cba.transaction.nip_inward.NipInwardResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNipInwardMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class NipInwardServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<NipInwardServiceBlockingStub> {
    private NipInwardServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NipInwardServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NipInwardServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.neptune.cba.transaction.nip_inward.NipInwardResponse nipInward(com.neptune.cba.transaction.nip_inward.NipInwardRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNipInwardMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class NipInwardServiceFutureStub extends io.grpc.stub.AbstractFutureStub<NipInwardServiceFutureStub> {
    private NipInwardServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NipInwardServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NipInwardServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.neptune.cba.transaction.nip_inward.NipInwardResponse> nipInward(
        com.neptune.cba.transaction.nip_inward.NipInwardRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNipInwardMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NIP_INWARD = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final NipInwardServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(NipInwardServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NIP_INWARD:
          serviceImpl.nipInward((com.neptune.cba.transaction.nip_inward.NipInwardRequest) request,
              (io.grpc.stub.StreamObserver<com.neptune.cba.transaction.nip_inward.NipInwardResponse>) responseObserver);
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

  private static abstract class NipInwardServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    NipInwardServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.neptune.cba.transaction.nip_inward.Nipinward.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("NipInwardService");
    }
  }

  private static final class NipInwardServiceFileDescriptorSupplier
      extends NipInwardServiceBaseDescriptorSupplier {
    NipInwardServiceFileDescriptorSupplier() {}
  }

  private static final class NipInwardServiceMethodDescriptorSupplier
      extends NipInwardServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    NipInwardServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (NipInwardServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new NipInwardServiceFileDescriptorSupplier())
              .addMethod(getNipInwardMethod())
              .build();
        }
      }
    }
    return result;
  }
}
