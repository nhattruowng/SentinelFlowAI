package com.sentinelflow.orchestrator.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class OrchestratorServiceGrpc {

  private OrchestratorServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "sentinelflow.orchestrator.v1.OrchestratorService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.orchestrator.v1.GetRunStatusRequest,
      com.sentinelflow.orchestrator.v1.AgentRunSnapshot> getGetRunStatusMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetRunStatus",
      requestType = com.sentinelflow.orchestrator.v1.GetRunStatusRequest.class,
      responseType = com.sentinelflow.orchestrator.v1.AgentRunSnapshot.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.orchestrator.v1.GetRunStatusRequest,
      com.sentinelflow.orchestrator.v1.AgentRunSnapshot> getGetRunStatusMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.orchestrator.v1.GetRunStatusRequest, com.sentinelflow.orchestrator.v1.AgentRunSnapshot> getGetRunStatusMethod;
    if ((getGetRunStatusMethod = OrchestratorServiceGrpc.getGetRunStatusMethod) == null) {
      synchronized (OrchestratorServiceGrpc.class) {
        if ((getGetRunStatusMethod = OrchestratorServiceGrpc.getGetRunStatusMethod) == null) {
          OrchestratorServiceGrpc.getGetRunStatusMethod = getGetRunStatusMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.orchestrator.v1.GetRunStatusRequest, com.sentinelflow.orchestrator.v1.AgentRunSnapshot>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRunStatus"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.orchestrator.v1.GetRunStatusRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.orchestrator.v1.AgentRunSnapshot.getDefaultInstance()))
              .setSchemaDescriptor(new OrchestratorServiceMethodDescriptorSupplier("GetRunStatus"))
              .build();
        }
      }
    }
    return getGetRunStatusMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.orchestrator.v1.ReplayRunRequest,
      com.sentinelflow.orchestrator.v1.ReplayRunResponse> getReplayRunMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ReplayRun",
      requestType = com.sentinelflow.orchestrator.v1.ReplayRunRequest.class,
      responseType = com.sentinelflow.orchestrator.v1.ReplayRunResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.orchestrator.v1.ReplayRunRequest,
      com.sentinelflow.orchestrator.v1.ReplayRunResponse> getReplayRunMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.orchestrator.v1.ReplayRunRequest, com.sentinelflow.orchestrator.v1.ReplayRunResponse> getReplayRunMethod;
    if ((getReplayRunMethod = OrchestratorServiceGrpc.getReplayRunMethod) == null) {
      synchronized (OrchestratorServiceGrpc.class) {
        if ((getReplayRunMethod = OrchestratorServiceGrpc.getReplayRunMethod) == null) {
          OrchestratorServiceGrpc.getReplayRunMethod = getReplayRunMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.orchestrator.v1.ReplayRunRequest, com.sentinelflow.orchestrator.v1.ReplayRunResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ReplayRun"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.orchestrator.v1.ReplayRunRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.orchestrator.v1.ReplayRunResponse.getDefaultInstance()))
              .setSchemaDescriptor(new OrchestratorServiceMethodDescriptorSupplier("ReplayRun"))
              .build();
        }
      }
    }
    return getReplayRunMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static OrchestratorServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrchestratorServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrchestratorServiceStub>() {
        @java.lang.Override
        public OrchestratorServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrchestratorServiceStub(channel, callOptions);
        }
      };
    return OrchestratorServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static OrchestratorServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrchestratorServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrchestratorServiceBlockingV2Stub>() {
        @java.lang.Override
        public OrchestratorServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrchestratorServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return OrchestratorServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static OrchestratorServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrchestratorServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrchestratorServiceBlockingStub>() {
        @java.lang.Override
        public OrchestratorServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrchestratorServiceBlockingStub(channel, callOptions);
        }
      };
    return OrchestratorServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static OrchestratorServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<OrchestratorServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<OrchestratorServiceFutureStub>() {
        @java.lang.Override
        public OrchestratorServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new OrchestratorServiceFutureStub(channel, callOptions);
        }
      };
    return OrchestratorServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void getRunStatus(com.sentinelflow.orchestrator.v1.GetRunStatusRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.orchestrator.v1.AgentRunSnapshot> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetRunStatusMethod(), responseObserver);
    }

    /**
     */
    default void replayRun(com.sentinelflow.orchestrator.v1.ReplayRunRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.orchestrator.v1.ReplayRunResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getReplayRunMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service OrchestratorService.
   */
  public static abstract class OrchestratorServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return OrchestratorServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service OrchestratorService.
   */
  public static final class OrchestratorServiceStub
      extends io.grpc.stub.AbstractAsyncStub<OrchestratorServiceStub> {
    private OrchestratorServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrchestratorServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrchestratorServiceStub(channel, callOptions);
    }

    /**
     */
    public void getRunStatus(com.sentinelflow.orchestrator.v1.GetRunStatusRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.orchestrator.v1.AgentRunSnapshot> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetRunStatusMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void replayRun(com.sentinelflow.orchestrator.v1.ReplayRunRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.orchestrator.v1.ReplayRunResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getReplayRunMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service OrchestratorService.
   */
  public static final class OrchestratorServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<OrchestratorServiceBlockingV2Stub> {
    private OrchestratorServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrchestratorServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrchestratorServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.orchestrator.v1.AgentRunSnapshot getRunStatus(com.sentinelflow.orchestrator.v1.GetRunStatusRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetRunStatusMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.orchestrator.v1.ReplayRunResponse replayRun(com.sentinelflow.orchestrator.v1.ReplayRunRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getReplayRunMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service OrchestratorService.
   */
  public static final class OrchestratorServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<OrchestratorServiceBlockingStub> {
    private OrchestratorServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrchestratorServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrchestratorServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.orchestrator.v1.AgentRunSnapshot getRunStatus(com.sentinelflow.orchestrator.v1.GetRunStatusRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetRunStatusMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.orchestrator.v1.ReplayRunResponse replayRun(com.sentinelflow.orchestrator.v1.ReplayRunRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getReplayRunMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service OrchestratorService.
   */
  public static final class OrchestratorServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<OrchestratorServiceFutureStub> {
    private OrchestratorServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected OrchestratorServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new OrchestratorServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.orchestrator.v1.AgentRunSnapshot> getRunStatus(
        com.sentinelflow.orchestrator.v1.GetRunStatusRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetRunStatusMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.orchestrator.v1.ReplayRunResponse> replayRun(
        com.sentinelflow.orchestrator.v1.ReplayRunRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getReplayRunMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_RUN_STATUS = 0;
  private static final int METHODID_REPLAY_RUN = 1;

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
        case METHODID_GET_RUN_STATUS:
          serviceImpl.getRunStatus((com.sentinelflow.orchestrator.v1.GetRunStatusRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.orchestrator.v1.AgentRunSnapshot>) responseObserver);
          break;
        case METHODID_REPLAY_RUN:
          serviceImpl.replayRun((com.sentinelflow.orchestrator.v1.ReplayRunRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.orchestrator.v1.ReplayRunResponse>) responseObserver);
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
          getGetRunStatusMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.orchestrator.v1.GetRunStatusRequest,
              com.sentinelflow.orchestrator.v1.AgentRunSnapshot>(
                service, METHODID_GET_RUN_STATUS)))
        .addMethod(
          getReplayRunMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.orchestrator.v1.ReplayRunRequest,
              com.sentinelflow.orchestrator.v1.ReplayRunResponse>(
                service, METHODID_REPLAY_RUN)))
        .build();
  }

  private static abstract class OrchestratorServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    OrchestratorServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sentinelflow.orchestrator.v1.OrchestratorEvents.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("OrchestratorService");
    }
  }

  private static final class OrchestratorServiceFileDescriptorSupplier
      extends OrchestratorServiceBaseDescriptorSupplier {
    OrchestratorServiceFileDescriptorSupplier() {}
  }

  private static final class OrchestratorServiceMethodDescriptorSupplier
      extends OrchestratorServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    OrchestratorServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (OrchestratorServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new OrchestratorServiceFileDescriptorSupplier())
              .addMethod(getGetRunStatusMethod())
              .addMethod(getReplayRunMethod())
              .build();
        }
      }
    }
    return result;
  }
}
