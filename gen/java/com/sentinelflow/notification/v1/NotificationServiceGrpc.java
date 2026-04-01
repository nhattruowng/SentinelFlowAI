package com.sentinelflow.notification.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class NotificationServiceGrpc {

  private NotificationServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "sentinelflow.notification.v1.NotificationService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.notification.v1.DispatchNotificationRequest,
      com.sentinelflow.notification.v1.DispatchNotificationResponse> getDispatchNotificationMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DispatchNotification",
      requestType = com.sentinelflow.notification.v1.DispatchNotificationRequest.class,
      responseType = com.sentinelflow.notification.v1.DispatchNotificationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.notification.v1.DispatchNotificationRequest,
      com.sentinelflow.notification.v1.DispatchNotificationResponse> getDispatchNotificationMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.notification.v1.DispatchNotificationRequest, com.sentinelflow.notification.v1.DispatchNotificationResponse> getDispatchNotificationMethod;
    if ((getDispatchNotificationMethod = NotificationServiceGrpc.getDispatchNotificationMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getDispatchNotificationMethod = NotificationServiceGrpc.getDispatchNotificationMethod) == null) {
          NotificationServiceGrpc.getDispatchNotificationMethod = getDispatchNotificationMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.notification.v1.DispatchNotificationRequest, com.sentinelflow.notification.v1.DispatchNotificationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DispatchNotification"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.notification.v1.DispatchNotificationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.notification.v1.DispatchNotificationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationServiceMethodDescriptorSupplier("DispatchNotification"))
              .build();
        }
      }
    }
    return getDispatchNotificationMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.notification.v1.PreviewTemplateRequest,
      com.sentinelflow.notification.v1.PreviewTemplateResponse> getPreviewTemplateMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "PreviewTemplate",
      requestType = com.sentinelflow.notification.v1.PreviewTemplateRequest.class,
      responseType = com.sentinelflow.notification.v1.PreviewTemplateResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.notification.v1.PreviewTemplateRequest,
      com.sentinelflow.notification.v1.PreviewTemplateResponse> getPreviewTemplateMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.notification.v1.PreviewTemplateRequest, com.sentinelflow.notification.v1.PreviewTemplateResponse> getPreviewTemplateMethod;
    if ((getPreviewTemplateMethod = NotificationServiceGrpc.getPreviewTemplateMethod) == null) {
      synchronized (NotificationServiceGrpc.class) {
        if ((getPreviewTemplateMethod = NotificationServiceGrpc.getPreviewTemplateMethod) == null) {
          NotificationServiceGrpc.getPreviewTemplateMethod = getPreviewTemplateMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.notification.v1.PreviewTemplateRequest, com.sentinelflow.notification.v1.PreviewTemplateResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "PreviewTemplate"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.notification.v1.PreviewTemplateRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.notification.v1.PreviewTemplateResponse.getDefaultInstance()))
              .setSchemaDescriptor(new NotificationServiceMethodDescriptorSupplier("PreviewTemplate"))
              .build();
        }
      }
    }
    return getPreviewTemplateMethod;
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
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static NotificationServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<NotificationServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<NotificationServiceBlockingV2Stub>() {
        @java.lang.Override
        public NotificationServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new NotificationServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return NotificationServiceBlockingV2Stub.newStub(factory, channel);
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
  public interface AsyncService {

    /**
     */
    default void dispatchNotification(com.sentinelflow.notification.v1.DispatchNotificationRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.notification.v1.DispatchNotificationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDispatchNotificationMethod(), responseObserver);
    }

    /**
     */
    default void previewTemplate(com.sentinelflow.notification.v1.PreviewTemplateRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.notification.v1.PreviewTemplateResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getPreviewTemplateMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service NotificationService.
   */
  public static abstract class NotificationServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return NotificationServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service NotificationService.
   */
  public static final class NotificationServiceStub
      extends io.grpc.stub.AbstractAsyncStub<NotificationServiceStub> {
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
    public void dispatchNotification(com.sentinelflow.notification.v1.DispatchNotificationRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.notification.v1.DispatchNotificationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDispatchNotificationMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void previewTemplate(com.sentinelflow.notification.v1.PreviewTemplateRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.notification.v1.PreviewTemplateResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getPreviewTemplateMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service NotificationService.
   */
  public static final class NotificationServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<NotificationServiceBlockingV2Stub> {
    private NotificationServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected NotificationServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new NotificationServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.notification.v1.DispatchNotificationResponse dispatchNotification(com.sentinelflow.notification.v1.DispatchNotificationRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getDispatchNotificationMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.notification.v1.PreviewTemplateResponse previewTemplate(com.sentinelflow.notification.v1.PreviewTemplateRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getPreviewTemplateMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service NotificationService.
   */
  public static final class NotificationServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<NotificationServiceBlockingStub> {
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
    public com.sentinelflow.notification.v1.DispatchNotificationResponse dispatchNotification(com.sentinelflow.notification.v1.DispatchNotificationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDispatchNotificationMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.notification.v1.PreviewTemplateResponse previewTemplate(com.sentinelflow.notification.v1.PreviewTemplateRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getPreviewTemplateMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service NotificationService.
   */
  public static final class NotificationServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<NotificationServiceFutureStub> {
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
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.notification.v1.DispatchNotificationResponse> dispatchNotification(
        com.sentinelflow.notification.v1.DispatchNotificationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDispatchNotificationMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.notification.v1.PreviewTemplateResponse> previewTemplate(
        com.sentinelflow.notification.v1.PreviewTemplateRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getPreviewTemplateMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_DISPATCH_NOTIFICATION = 0;
  private static final int METHODID_PREVIEW_TEMPLATE = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_DISPATCH_NOTIFICATION:
          serviceImpl.dispatchNotification((com.sentinelflow.notification.v1.DispatchNotificationRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.notification.v1.DispatchNotificationResponse>) responseObserver);
          break;
        case METHODID_PREVIEW_TEMPLATE:
          serviceImpl.previewTemplate((com.sentinelflow.notification.v1.PreviewTemplateRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.notification.v1.PreviewTemplateResponse>) responseObserver);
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

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getDispatchNotificationMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.notification.v1.DispatchNotificationRequest,
              com.sentinelflow.notification.v1.DispatchNotificationResponse>(
                service, METHODID_DISPATCH_NOTIFICATION)))
        .addMethod(
          getPreviewTemplateMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.notification.v1.PreviewTemplateRequest,
              com.sentinelflow.notification.v1.PreviewTemplateResponse>(
                service, METHODID_PREVIEW_TEMPLATE)))
        .build();
  }

  private static abstract class NotificationServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    NotificationServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sentinelflow.notification.v1.NotificationServiceOuterClass.getDescriptor();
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
    private final java.lang.String methodName;

    NotificationServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
              .addMethod(getDispatchNotificationMethod())
              .addMethod(getPreviewTemplateMethod())
              .build();
        }
      }
    }
    return result;
  }
}
