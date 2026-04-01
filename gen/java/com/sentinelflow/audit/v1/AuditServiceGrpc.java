package com.sentinelflow.audit.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class AuditServiceGrpc {

  private AuditServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "sentinelflow.audit.v1.AuditService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.audit.v1.ListAuditEventsRequest,
      com.sentinelflow.audit.v1.ListAuditEventsResponse> getListAuditEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAuditEvents",
      requestType = com.sentinelflow.audit.v1.ListAuditEventsRequest.class,
      responseType = com.sentinelflow.audit.v1.ListAuditEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.audit.v1.ListAuditEventsRequest,
      com.sentinelflow.audit.v1.ListAuditEventsResponse> getListAuditEventsMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.audit.v1.ListAuditEventsRequest, com.sentinelflow.audit.v1.ListAuditEventsResponse> getListAuditEventsMethod;
    if ((getListAuditEventsMethod = AuditServiceGrpc.getListAuditEventsMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getListAuditEventsMethod = AuditServiceGrpc.getListAuditEventsMethod) == null) {
          AuditServiceGrpc.getListAuditEventsMethod = getListAuditEventsMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.audit.v1.ListAuditEventsRequest, com.sentinelflow.audit.v1.ListAuditEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAuditEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.audit.v1.ListAuditEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.audit.v1.ListAuditEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("ListAuditEvents"))
              .build();
        }
      }
    }
    return getListAuditEventsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.audit.v1.GetResourceTimelineRequest,
      com.sentinelflow.audit.v1.GetResourceTimelineResponse> getGetResourceTimelineMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetResourceTimeline",
      requestType = com.sentinelflow.audit.v1.GetResourceTimelineRequest.class,
      responseType = com.sentinelflow.audit.v1.GetResourceTimelineResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.audit.v1.GetResourceTimelineRequest,
      com.sentinelflow.audit.v1.GetResourceTimelineResponse> getGetResourceTimelineMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.audit.v1.GetResourceTimelineRequest, com.sentinelflow.audit.v1.GetResourceTimelineResponse> getGetResourceTimelineMethod;
    if ((getGetResourceTimelineMethod = AuditServiceGrpc.getGetResourceTimelineMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getGetResourceTimelineMethod = AuditServiceGrpc.getGetResourceTimelineMethod) == null) {
          AuditServiceGrpc.getGetResourceTimelineMethod = getGetResourceTimelineMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.audit.v1.GetResourceTimelineRequest, com.sentinelflow.audit.v1.GetResourceTimelineResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetResourceTimeline"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.audit.v1.GetResourceTimelineRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.audit.v1.GetResourceTimelineResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("GetResourceTimeline"))
              .build();
        }
      }
    }
    return getGetResourceTimelineMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.audit.v1.ExportAuditRequest,
      com.sentinelflow.audit.v1.ExportAuditResponse> getExportAuditMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ExportAudit",
      requestType = com.sentinelflow.audit.v1.ExportAuditRequest.class,
      responseType = com.sentinelflow.audit.v1.ExportAuditResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.audit.v1.ExportAuditRequest,
      com.sentinelflow.audit.v1.ExportAuditResponse> getExportAuditMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.audit.v1.ExportAuditRequest, com.sentinelflow.audit.v1.ExportAuditResponse> getExportAuditMethod;
    if ((getExportAuditMethod = AuditServiceGrpc.getExportAuditMethod) == null) {
      synchronized (AuditServiceGrpc.class) {
        if ((getExportAuditMethod = AuditServiceGrpc.getExportAuditMethod) == null) {
          AuditServiceGrpc.getExportAuditMethod = getExportAuditMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.audit.v1.ExportAuditRequest, com.sentinelflow.audit.v1.ExportAuditResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ExportAudit"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.audit.v1.ExportAuditRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.audit.v1.ExportAuditResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AuditServiceMethodDescriptorSupplier("ExportAudit"))
              .build();
        }
      }
    }
    return getExportAuditMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AuditServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuditServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuditServiceStub>() {
        @java.lang.Override
        public AuditServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuditServiceStub(channel, callOptions);
        }
      };
    return AuditServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static AuditServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuditServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuditServiceBlockingV2Stub>() {
        @java.lang.Override
        public AuditServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuditServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return AuditServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AuditServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuditServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuditServiceBlockingStub>() {
        @java.lang.Override
        public AuditServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuditServiceBlockingStub(channel, callOptions);
        }
      };
    return AuditServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AuditServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuditServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuditServiceFutureStub>() {
        @java.lang.Override
        public AuditServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuditServiceFutureStub(channel, callOptions);
        }
      };
    return AuditServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void listAuditEvents(com.sentinelflow.audit.v1.ListAuditEventsRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.audit.v1.ListAuditEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAuditEventsMethod(), responseObserver);
    }

    /**
     */
    default void getResourceTimeline(com.sentinelflow.audit.v1.GetResourceTimelineRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.audit.v1.GetResourceTimelineResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetResourceTimelineMethod(), responseObserver);
    }

    /**
     */
    default void exportAudit(com.sentinelflow.audit.v1.ExportAuditRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.audit.v1.ExportAuditResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getExportAuditMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service AuditService.
   */
  public static abstract class AuditServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return AuditServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service AuditService.
   */
  public static final class AuditServiceStub
      extends io.grpc.stub.AbstractAsyncStub<AuditServiceStub> {
    private AuditServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuditServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuditServiceStub(channel, callOptions);
    }

    /**
     */
    public void listAuditEvents(com.sentinelflow.audit.v1.ListAuditEventsRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.audit.v1.ListAuditEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAuditEventsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getResourceTimeline(com.sentinelflow.audit.v1.GetResourceTimelineRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.audit.v1.GetResourceTimelineResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetResourceTimelineMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void exportAudit(com.sentinelflow.audit.v1.ExportAuditRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.audit.v1.ExportAuditResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getExportAuditMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service AuditService.
   */
  public static final class AuditServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<AuditServiceBlockingV2Stub> {
    private AuditServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuditServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuditServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.audit.v1.ListAuditEventsResponse listAuditEvents(com.sentinelflow.audit.v1.ListAuditEventsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListAuditEventsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.audit.v1.GetResourceTimelineResponse getResourceTimeline(com.sentinelflow.audit.v1.GetResourceTimelineRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetResourceTimelineMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.audit.v1.ExportAuditResponse exportAudit(com.sentinelflow.audit.v1.ExportAuditRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getExportAuditMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service AuditService.
   */
  public static final class AuditServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<AuditServiceBlockingStub> {
    private AuditServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuditServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuditServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.audit.v1.ListAuditEventsResponse listAuditEvents(com.sentinelflow.audit.v1.ListAuditEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAuditEventsMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.audit.v1.GetResourceTimelineResponse getResourceTimeline(com.sentinelflow.audit.v1.GetResourceTimelineRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetResourceTimelineMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.audit.v1.ExportAuditResponse exportAudit(com.sentinelflow.audit.v1.ExportAuditRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getExportAuditMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AuditService.
   */
  public static final class AuditServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<AuditServiceFutureStub> {
    private AuditServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuditServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuditServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.audit.v1.ListAuditEventsResponse> listAuditEvents(
        com.sentinelflow.audit.v1.ListAuditEventsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAuditEventsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.audit.v1.GetResourceTimelineResponse> getResourceTimeline(
        com.sentinelflow.audit.v1.GetResourceTimelineRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetResourceTimelineMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.audit.v1.ExportAuditResponse> exportAudit(
        com.sentinelflow.audit.v1.ExportAuditRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getExportAuditMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_AUDIT_EVENTS = 0;
  private static final int METHODID_GET_RESOURCE_TIMELINE = 1;
  private static final int METHODID_EXPORT_AUDIT = 2;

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
        case METHODID_LIST_AUDIT_EVENTS:
          serviceImpl.listAuditEvents((com.sentinelflow.audit.v1.ListAuditEventsRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.audit.v1.ListAuditEventsResponse>) responseObserver);
          break;
        case METHODID_GET_RESOURCE_TIMELINE:
          serviceImpl.getResourceTimeline((com.sentinelflow.audit.v1.GetResourceTimelineRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.audit.v1.GetResourceTimelineResponse>) responseObserver);
          break;
        case METHODID_EXPORT_AUDIT:
          serviceImpl.exportAudit((com.sentinelflow.audit.v1.ExportAuditRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.audit.v1.ExportAuditResponse>) responseObserver);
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
          getListAuditEventsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.audit.v1.ListAuditEventsRequest,
              com.sentinelflow.audit.v1.ListAuditEventsResponse>(
                service, METHODID_LIST_AUDIT_EVENTS)))
        .addMethod(
          getGetResourceTimelineMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.audit.v1.GetResourceTimelineRequest,
              com.sentinelflow.audit.v1.GetResourceTimelineResponse>(
                service, METHODID_GET_RESOURCE_TIMELINE)))
        .addMethod(
          getExportAuditMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.audit.v1.ExportAuditRequest,
              com.sentinelflow.audit.v1.ExportAuditResponse>(
                service, METHODID_EXPORT_AUDIT)))
        .build();
  }

  private static abstract class AuditServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AuditServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sentinelflow.audit.v1.AuditServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AuditService");
    }
  }

  private static final class AuditServiceFileDescriptorSupplier
      extends AuditServiceBaseDescriptorSupplier {
    AuditServiceFileDescriptorSupplier() {}
  }

  private static final class AuditServiceMethodDescriptorSupplier
      extends AuditServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    AuditServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (AuditServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AuditServiceFileDescriptorSupplier())
              .addMethod(getListAuditEventsMethod())
              .addMethod(getGetResourceTimelineMethod())
              .addMethod(getExportAuditMethod())
              .build();
        }
      }
    }
    return result;
  }
}
