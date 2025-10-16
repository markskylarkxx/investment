package notification_service;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.35.0)",
    comments = "Source: notification.proto")
public final class NotificationServiceGrpc {

  private NotificationServiceGrpc() {}

  public static final String SERVICE_NAME = "notification_service.NotificationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.NotificationRequest,
      notification_service.NotificationOuterClass.NotificationResponse> getNotifyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Notify",
      requestType = notification_service.NotificationOuterClass.NotificationRequest.class,
      responseType = notification_service.NotificationOuterClass.NotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.NotificationRequest,
      notification_service.NotificationOuterClass.NotificationResponse> getNotifyMethod() {
    io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.NotificationRequest, notification_service.NotificationOuterClass.NotificationResponse> getNotifyMethod;
    if ((getNotifyMethod = NotificationServiceGrpc.getNotifyMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getNotifyMethod = NotificationServiceGrpc.getNotifyMethod) == null) {
          NotificationServiceGrpc.getNotifyMethod = getNotifyMethod =
              io.grpc.MethodDescriptor.<notification_service.NotificationOuterClass.NotificationRequest, notification_service.NotificationOuterClass.NotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Notify"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.NotificationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.NotificationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationServiceMethodDescriptorSupplier("Notify"))
              .build();
        }
      }
    }
    return getNotifyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.Empty,
      notification_service.NotificationOuterClass.GetAllNotificationResponse> getGetAllNotificationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAllNotification",
      requestType = notification_service.NotificationOuterClass.Empty.class,
      responseType = notification_service.NotificationOuterClass.GetAllNotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.Empty,
      notification_service.NotificationOuterClass.GetAllNotificationResponse> getGetAllNotificationMethod() {
    io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.Empty, notification_service.NotificationOuterClass.GetAllNotificationResponse> getGetAllNotificationMethod;
    if ((getGetAllNotificationMethod = NotificationServiceGrpc.getGetAllNotificationMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getGetAllNotificationMethod = NotificationServiceGrpc.getGetAllNotificationMethod) == null) {
          NotificationServiceGrpc.getGetAllNotificationMethod = getGetAllNotificationMethod =
              io.grpc.MethodDescriptor.<notification_service.NotificationOuterClass.Empty, notification_service.NotificationOuterClass.GetAllNotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAllNotification"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.GetAllNotificationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationServiceMethodDescriptorSupplier("GetAllNotification"))
              .build();
        }
      }
    }
    return getGetAllNotificationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.UserNotificationRequest,
      notification_service.NotificationOuterClass.UserNotificationResponse> getGetUserNotificationsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetUserNotifications",
      requestType = notification_service.NotificationOuterClass.UserNotificationRequest.class,
      responseType = notification_service.NotificationOuterClass.UserNotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.UserNotificationRequest,
      notification_service.NotificationOuterClass.UserNotificationResponse> getGetUserNotificationsMethod() {
    io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.UserNotificationRequest, notification_service.NotificationOuterClass.UserNotificationResponse> getGetUserNotificationsMethod;
    if ((getGetUserNotificationsMethod = NotificationServiceGrpc.getGetUserNotificationsMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getGetUserNotificationsMethod = NotificationServiceGrpc.getGetUserNotificationsMethod) == null) {
          NotificationServiceGrpc.getGetUserNotificationsMethod = getGetUserNotificationsMethod =
              io.grpc.MethodDescriptor.<notification_service.NotificationOuterClass.UserNotificationRequest, notification_service.NotificationOuterClass.UserNotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUserNotifications"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.UserNotificationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.UserNotificationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationServiceMethodDescriptorSupplier("GetUserNotifications"))
              .build();
        }
      }
    }
    return getGetUserNotificationsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.GetNotificationByDateRequest,
      notification_service.NotificationOuterClass.GetAllNotificationResponse> getGetNotificationByDateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetNotificationByDate",
      requestType = notification_service.NotificationOuterClass.GetNotificationByDateRequest.class,
      responseType = notification_service.NotificationOuterClass.GetAllNotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.GetNotificationByDateRequest,
      notification_service.NotificationOuterClass.GetAllNotificationResponse> getGetNotificationByDateMethod() {
    io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.GetNotificationByDateRequest, notification_service.NotificationOuterClass.GetAllNotificationResponse> getGetNotificationByDateMethod;
    if ((getGetNotificationByDateMethod = NotificationServiceGrpc.getGetNotificationByDateMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getGetNotificationByDateMethod = NotificationServiceGrpc.getGetNotificationByDateMethod) == null) {
          NotificationServiceGrpc.getGetNotificationByDateMethod = getGetNotificationByDateMethod =
              io.grpc.MethodDescriptor.<notification_service.NotificationOuterClass.GetNotificationByDateRequest, notification_service.NotificationOuterClass.GetAllNotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetNotificationByDate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.GetNotificationByDateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.GetAllNotificationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationServiceMethodDescriptorSupplier("GetNotificationByDate"))
              .build();
        }
      }
    }
    return getGetNotificationByDateMethod;
  }

  private static volatile io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.CustomNotificationRequest,
      notification_service.NotificationOuterClass.CustomNotificationResponse> getCustomNotificationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CustomNotification",
      requestType = notification_service.NotificationOuterClass.CustomNotificationRequest.class,
      responseType = notification_service.NotificationOuterClass.CustomNotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.CustomNotificationRequest,
      notification_service.NotificationOuterClass.CustomNotificationResponse> getCustomNotificationMethod() {
    io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.CustomNotificationRequest, notification_service.NotificationOuterClass.CustomNotificationResponse> getCustomNotificationMethod;
    if ((getCustomNotificationMethod = NotificationServiceGrpc.getCustomNotificationMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getCustomNotificationMethod = NotificationServiceGrpc.getCustomNotificationMethod) == null) {
          NotificationServiceGrpc.getCustomNotificationMethod = getCustomNotificationMethod =
              io.grpc.MethodDescriptor.<notification_service.NotificationOuterClass.CustomNotificationRequest, notification_service.NotificationOuterClass.CustomNotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CustomNotification"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.CustomNotificationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.CustomNotificationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationServiceMethodDescriptorSupplier("CustomNotification"))
              .build();
        }
      }
    }
    return getCustomNotificationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.ReadNotificationRequest,
      notification_service.NotificationOuterClass.NotificationResponse> getReadNotificationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReadNotification",
      requestType = notification_service.NotificationOuterClass.ReadNotificationRequest.class,
      responseType = notification_service.NotificationOuterClass.NotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.ReadNotificationRequest,
      notification_service.NotificationOuterClass.NotificationResponse> getReadNotificationMethod() {
    io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.ReadNotificationRequest, notification_service.NotificationOuterClass.NotificationResponse> getReadNotificationMethod;
    if ((getReadNotificationMethod = NotificationServiceGrpc.getReadNotificationMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getReadNotificationMethod = NotificationServiceGrpc.getReadNotificationMethod) == null) {
          NotificationServiceGrpc.getReadNotificationMethod = getReadNotificationMethod =
              io.grpc.MethodDescriptor.<notification_service.NotificationOuterClass.ReadNotificationRequest, notification_service.NotificationOuterClass.NotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReadNotification"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.ReadNotificationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.NotificationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationServiceMethodDescriptorSupplier("ReadNotification"))
              .build();
        }
      }
    }
    return getReadNotificationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.ReadNotificationRequest,
      notification_service.NotificationOuterClass.NotificationResponse> getDeleteNotificationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteNotification",
      requestType = notification_service.NotificationOuterClass.ReadNotificationRequest.class,
      responseType = notification_service.NotificationOuterClass.NotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.ReadNotificationRequest,
      notification_service.NotificationOuterClass.NotificationResponse> getDeleteNotificationMethod() {
    io.grpc.MethodDescriptor<notification_service.NotificationOuterClass.ReadNotificationRequest, notification_service.NotificationOuterClass.NotificationResponse> getDeleteNotificationMethod;
    if ((getDeleteNotificationMethod = NotificationServiceGrpc.getDeleteNotificationMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getDeleteNotificationMethod = NotificationServiceGrpc.getDeleteNotificationMethod) == null) {
          NotificationServiceGrpc.getDeleteNotificationMethod = getDeleteNotificationMethod =
              io.grpc.MethodDescriptor.<notification_service.NotificationOuterClass.ReadNotificationRequest, notification_service.NotificationOuterClass.NotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteNotification"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.ReadNotificationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  notification_service.NotificationOuterClass.NotificationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationServiceMethodDescriptorSupplier("DeleteNotification"))
              .build();
        }
      }
    }
    return getDeleteNotificationMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static NotificationServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationServiceStub>() {
        @java.lang.Override
        public NotificationServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationServiceStub(channel, callOptions);
        }
      };
    return NotificationServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static NotificationServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationServiceBlockingStub>() {
        @java.lang.Override
        public NotificationServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationServiceBlockingStub(channel, callOptions);
        }
      };
    return NotificationServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static NotificationServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationServiceFutureStub>() {
        @java.lang.Override
        public NotificationServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationServiceFutureStub(channel, callOptions);
        }
      };
    return NotificationServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public static abstract class NotificationServiceImplBase implements io.grpc.BindableService {

    /**
     */
    public void notify(notification_service.NotificationOuterClass.NotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.NotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getNotifyMethod(), responseObserver);
    }

    /**
     */
    public void getAllNotification(notification_service.NotificationOuterClass.Empty request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.GetAllNotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAllNotificationMethod(), responseObserver);
    }

    /**
     */
    public void getUserNotifications(notification_service.NotificationOuterClass.UserNotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.UserNotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetUserNotificationsMethod(), responseObserver);
    }

    /**
     */
    public void getNotificationByDate(notification_service.NotificationOuterClass.GetNotificationByDateRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.GetAllNotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetNotificationByDateMethod(), responseObserver);
    }

    /**
     */
    public void customNotification(notification_service.NotificationOuterClass.CustomNotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.CustomNotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCustomNotificationMethod(), responseObserver);
    }

    /**
     */
    public void readNotification(notification_service.NotificationOuterClass.ReadNotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.NotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReadNotificationMethod(), responseObserver);
    }

    /**
     */
    public void deleteNotification(notification_service.NotificationOuterClass.ReadNotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.NotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteNotificationMethod(), responseObserver);
    }

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
          .addMethod(
            getNotifyMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                notification_service.NotificationOuterClass.NotificationRequest,
                notification_service.NotificationOuterClass.NotificationResponse>(
                  this, METHODID_NOTIFY)))
          .addMethod(
            getGetAllNotificationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                notification_service.NotificationOuterClass.Empty,
                notification_service.NotificationOuterClass.GetAllNotificationResponse>(
                  this, METHODID_GET_ALL_NOTIFICATION)))
          .addMethod(
            getGetUserNotificationsMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                notification_service.NotificationOuterClass.UserNotificationRequest,
                notification_service.NotificationOuterClass.UserNotificationResponse>(
                  this, METHODID_GET_USER_NOTIFICATIONS)))
          .addMethod(
            getGetNotificationByDateMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                notification_service.NotificationOuterClass.GetNotificationByDateRequest,
                notification_service.NotificationOuterClass.GetAllNotificationResponse>(
                  this, METHODID_GET_NOTIFICATION_BY_DATE)))
          .addMethod(
            getCustomNotificationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                notification_service.NotificationOuterClass.CustomNotificationRequest,
                notification_service.NotificationOuterClass.CustomNotificationResponse>(
                  this, METHODID_CUSTOM_NOTIFICATION)))
          .addMethod(
            getReadNotificationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                notification_service.NotificationOuterClass.ReadNotificationRequest,
                notification_service.NotificationOuterClass.NotificationResponse>(
                  this, METHODID_READ_NOTIFICATION)))
          .addMethod(
            getDeleteNotificationMethod(),
            io.grpc.stub.ServerCalls.asyncUnaryCall(
              new MethodHandlers<
                notification_service.NotificationOuterClass.ReadNotificationRequest,
                notification_service.NotificationOuterClass.NotificationResponse>(
                  this, METHODID_DELETE_NOTIFICATION)))
          .build();
    }
  }

  /**
   */
  public static final class NotificationServiceStub extends io.grpc.stub.AbstractAsyncStub<NotificationServiceStub> {
    private NotificationServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationServiceStub(channel, callOptions);
    }

    /**
     */
    public void notify(notification_service.NotificationOuterClass.NotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.NotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getNotifyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAllNotification(notification_service.NotificationOuterClass.Empty request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.GetAllNotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAllNotificationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getUserNotifications(notification_service.NotificationOuterClass.UserNotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.UserNotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetUserNotificationsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getNotificationByDate(notification_service.NotificationOuterClass.GetNotificationByDateRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.GetAllNotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetNotificationByDateMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void customNotification(notification_service.NotificationOuterClass.CustomNotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.CustomNotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCustomNotificationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void readNotification(notification_service.NotificationOuterClass.ReadNotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.NotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReadNotificationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteNotification(notification_service.NotificationOuterClass.ReadNotificationRequest request,
        io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.NotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteNotificationMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   */
  public static final class NotificationServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<NotificationServiceBlockingStub> {
    private NotificationServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public notification_service.NotificationOuterClass.NotificationResponse notify(notification_service.NotificationOuterClass.NotificationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getNotifyMethod(), getCallOptions(), request);
    }

    /**
     */
    public notification_service.NotificationOuterClass.GetAllNotificationResponse getAllNotification(notification_service.NotificationOuterClass.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAllNotificationMethod(), getCallOptions(), request);
    }

    /**
     */
    public notification_service.NotificationOuterClass.UserNotificationResponse getUserNotifications(notification_service.NotificationOuterClass.UserNotificationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetUserNotificationsMethod(), getCallOptions(), request);
    }

    /**
     */
    public notification_service.NotificationOuterClass.GetAllNotificationResponse getNotificationByDate(notification_service.NotificationOuterClass.GetNotificationByDateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetNotificationByDateMethod(), getCallOptions(), request);
    }

    /**
     */
    public notification_service.NotificationOuterClass.CustomNotificationResponse customNotification(notification_service.NotificationOuterClass.CustomNotificationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCustomNotificationMethod(), getCallOptions(), request);
    }

    /**
     */
    public notification_service.NotificationOuterClass.NotificationResponse readNotification(notification_service.NotificationOuterClass.ReadNotificationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReadNotificationMethod(), getCallOptions(), request);
    }

    /**
     */
    public notification_service.NotificationOuterClass.NotificationResponse deleteNotification(notification_service.NotificationOuterClass.ReadNotificationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteNotificationMethod(), getCallOptions(), request);
    }
  }

  /**
   */
  public static final class NotificationServiceFutureStub extends io.grpc.stub.AbstractFutureStub<NotificationServiceFutureStub> {
    private NotificationServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<notification_service.NotificationOuterClass.NotificationResponse> notify(
        notification_service.NotificationOuterClass.NotificationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getNotifyMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<notification_service.NotificationOuterClass.GetAllNotificationResponse> getAllNotification(
        notification_service.NotificationOuterClass.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAllNotificationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<notification_service.NotificationOuterClass.UserNotificationResponse> getUserNotifications(
        notification_service.NotificationOuterClass.UserNotificationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetUserNotificationsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<notification_service.NotificationOuterClass.GetAllNotificationResponse> getNotificationByDate(
        notification_service.NotificationOuterClass.GetNotificationByDateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetNotificationByDateMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<notification_service.NotificationOuterClass.CustomNotificationResponse> customNotification(
        notification_service.NotificationOuterClass.CustomNotificationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCustomNotificationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<notification_service.NotificationOuterClass.NotificationResponse> readNotification(
        notification_service.NotificationOuterClass.ReadNotificationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReadNotificationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<notification_service.NotificationOuterClass.NotificationResponse> deleteNotification(
        notification_service.NotificationOuterClass.ReadNotificationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteNotificationMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_NOTIFY = 0;
  private static final int METHODID_GET_ALL_NOTIFICATION = 1;
  private static final int METHODID_GET_USER_NOTIFICATIONS = 2;
  private static final int METHODID_GET_NOTIFICATION_BY_DATE = 3;
  private static final int METHODID_CUSTOM_NOTIFICATION = 4;
  private static final int METHODID_READ_NOTIFICATION = 5;
  private static final int METHODID_DELETE_NOTIFICATION = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final NotificationServiceImplBase serviceImpl;
    private final int methodId;

    MethodHandlers(NotificationServiceImplBase serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_NOTIFY:
          serviceImpl.notify((notification_service.NotificationOuterClass.NotificationRequest) request,
              (io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.NotificationResponse>) responseObserver);
          break;
        case METHODID_GET_ALL_NOTIFICATION:
          serviceImpl.getAllNotification((notification_service.NotificationOuterClass.Empty) request,
              (io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.GetAllNotificationResponse>) responseObserver);
          break;
        case METHODID_GET_USER_NOTIFICATIONS:
          serviceImpl.getUserNotifications((notification_service.NotificationOuterClass.UserNotificationRequest) request,
              (io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.UserNotificationResponse>) responseObserver);
          break;
        case METHODID_GET_NOTIFICATION_BY_DATE:
          serviceImpl.getNotificationByDate((notification_service.NotificationOuterClass.GetNotificationByDateRequest) request,
              (io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.GetAllNotificationResponse>) responseObserver);
          break;
        case METHODID_CUSTOM_NOTIFICATION:
          serviceImpl.customNotification((notification_service.NotificationOuterClass.CustomNotificationRequest) request,
              (io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.CustomNotificationResponse>) responseObserver);
          break;
        case METHODID_READ_NOTIFICATION:
          serviceImpl.readNotification((notification_service.NotificationOuterClass.ReadNotificationRequest) request,
              (io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.NotificationResponse>) responseObserver);
          break;
        case METHODID_DELETE_NOTIFICATION:
          serviceImpl.deleteNotification((notification_service.NotificationOuterClass.ReadNotificationRequest) request,
              (io.grpc.stub.StreamObserver<notification_service.NotificationOuterClass.NotificationResponse>) responseObserver);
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

  private static abstract class NotificationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    NotificationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return notification_service.NotificationOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("NotificationService");
    }
  }

  private static final class NotificationServiceFileDescriptorSupplier
      extends NotificationServiceBaseDescriptorSupplier {
    NotificationServiceFileDescriptorSupplier() {}
  }

  private static final class NotificationServiceMethodDescriptorSupplier
      extends NotificationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    NotificationServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (NotificationServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new NotificationServiceFileDescriptorSupplier())
              .addMethod(getNotifyMethod())
              .addMethod(getGetAllNotificationMethod())
              .addMethod(getGetUserNotificationsMethod())
              .addMethod(getGetNotificationByDateMethod())
              .addMethod(getCustomNotificationMethod())
              .addMethod(getReadNotificationMethod())
              .addMethod(getDeleteNotificationMethod())
              .build();
        }
      }
    }
    return result;
  }
}
