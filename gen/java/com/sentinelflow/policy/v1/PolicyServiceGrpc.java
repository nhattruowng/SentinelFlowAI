package com.sentinelflow.policy.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class PolicyServiceGrpc {

  private PolicyServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "sentinelflow.policy.v1.PolicyService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.EvaluateSlaRequest,
      com.sentinelflow.policy.v1.EvaluateSlaResponse> getEvaluateSlaMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EvaluateSla",
      requestType = com.sentinelflow.policy.v1.EvaluateSlaRequest.class,
      responseType = com.sentinelflow.policy.v1.EvaluateSlaResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.EvaluateSlaRequest,
      com.sentinelflow.policy.v1.EvaluateSlaResponse> getEvaluateSlaMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.EvaluateSlaRequest, com.sentinelflow.policy.v1.EvaluateSlaResponse> getEvaluateSlaMethod;
    if ((getEvaluateSlaMethod = PolicyServiceGrpc.getEvaluateSlaMethod) == null) {
      synchronized (PolicyServiceGrpc.class) {
        if ((getEvaluateSlaMethod = PolicyServiceGrpc.getEvaluateSlaMethod) == null) {
          PolicyServiceGrpc.getEvaluateSlaMethod = getEvaluateSlaMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.policy.v1.EvaluateSlaRequest, com.sentinelflow.policy.v1.EvaluateSlaResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EvaluateSla"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.policy.v1.EvaluateSlaRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.policy.v1.EvaluateSlaResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PolicyServiceMethodDescriptorSupplier("EvaluateSla"))
              .build();
        }
      }
    }
    return getEvaluateSlaMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.EvaluateActionPolicyRequest,
      com.sentinelflow.policy.v1.EvaluateActionPolicyResponse> getEvaluateActionPolicyMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EvaluateActionPolicy",
      requestType = com.sentinelflow.policy.v1.EvaluateActionPolicyRequest.class,
      responseType = com.sentinelflow.policy.v1.EvaluateActionPolicyResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.EvaluateActionPolicyRequest,
      com.sentinelflow.policy.v1.EvaluateActionPolicyResponse> getEvaluateActionPolicyMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.EvaluateActionPolicyRequest, com.sentinelflow.policy.v1.EvaluateActionPolicyResponse> getEvaluateActionPolicyMethod;
    if ((getEvaluateActionPolicyMethod = PolicyServiceGrpc.getEvaluateActionPolicyMethod) == null) {
      synchronized (PolicyServiceGrpc.class) {
        if ((getEvaluateActionPolicyMethod = PolicyServiceGrpc.getEvaluateActionPolicyMethod) == null) {
          PolicyServiceGrpc.getEvaluateActionPolicyMethod = getEvaluateActionPolicyMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.policy.v1.EvaluateActionPolicyRequest, com.sentinelflow.policy.v1.EvaluateActionPolicyResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EvaluateActionPolicy"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.policy.v1.EvaluateActionPolicyRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.policy.v1.EvaluateActionPolicyResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PolicyServiceMethodDescriptorSupplier("EvaluateActionPolicy"))
              .build();
        }
      }
    }
    return getEvaluateActionPolicyMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.EvaluateRoutingRequest,
      com.sentinelflow.policy.v1.EvaluateRoutingResponse> getEvaluateRoutingMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EvaluateRouting",
      requestType = com.sentinelflow.policy.v1.EvaluateRoutingRequest.class,
      responseType = com.sentinelflow.policy.v1.EvaluateRoutingResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.EvaluateRoutingRequest,
      com.sentinelflow.policy.v1.EvaluateRoutingResponse> getEvaluateRoutingMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.EvaluateRoutingRequest, com.sentinelflow.policy.v1.EvaluateRoutingResponse> getEvaluateRoutingMethod;
    if ((getEvaluateRoutingMethod = PolicyServiceGrpc.getEvaluateRoutingMethod) == null) {
      synchronized (PolicyServiceGrpc.class) {
        if ((getEvaluateRoutingMethod = PolicyServiceGrpc.getEvaluateRoutingMethod) == null) {
          PolicyServiceGrpc.getEvaluateRoutingMethod = getEvaluateRoutingMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.policy.v1.EvaluateRoutingRequest, com.sentinelflow.policy.v1.EvaluateRoutingResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EvaluateRouting"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.policy.v1.EvaluateRoutingRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.policy.v1.EvaluateRoutingResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PolicyServiceMethodDescriptorSupplier("EvaluateRouting"))
              .build();
        }
      }
    }
    return getEvaluateRoutingMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.GetActivePolicySetRequest,
      com.sentinelflow.policy.v1.GetActivePolicySetResponse> getGetActivePolicySetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetActivePolicySet",
      requestType = com.sentinelflow.policy.v1.GetActivePolicySetRequest.class,
      responseType = com.sentinelflow.policy.v1.GetActivePolicySetResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.GetActivePolicySetRequest,
      com.sentinelflow.policy.v1.GetActivePolicySetResponse> getGetActivePolicySetMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.policy.v1.GetActivePolicySetRequest, com.sentinelflow.policy.v1.GetActivePolicySetResponse> getGetActivePolicySetMethod;
    if ((getGetActivePolicySetMethod = PolicyServiceGrpc.getGetActivePolicySetMethod) == null) {
      synchronized (PolicyServiceGrpc.class) {
        if ((getGetActivePolicySetMethod = PolicyServiceGrpc.getGetActivePolicySetMethod) == null) {
          PolicyServiceGrpc.getGetActivePolicySetMethod = getGetActivePolicySetMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.policy.v1.GetActivePolicySetRequest, com.sentinelflow.policy.v1.GetActivePolicySetResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetActivePolicySet"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.policy.v1.GetActivePolicySetRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.policy.v1.GetActivePolicySetResponse.getDefaultInstance()))
              .setSchemaDescriptor(new PolicyServiceMethodDescriptorSupplier("GetActivePolicySet"))
              .build();
        }
      }
    }
    return getGetActivePolicySetMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static PolicyServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PolicyServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PolicyServiceStub>() {
        @java.lang.Override
        public PolicyServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PolicyServiceStub(channel, callOptions);
        }
      };
    return PolicyServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static PolicyServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PolicyServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PolicyServiceBlockingV2Stub>() {
        @java.lang.Override
        public PolicyServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PolicyServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return PolicyServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static PolicyServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PolicyServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PolicyServiceBlockingStub>() {
        @java.lang.Override
        public PolicyServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PolicyServiceBlockingStub(channel, callOptions);
        }
      };
    return PolicyServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static PolicyServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<PolicyServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<PolicyServiceFutureStub>() {
        @java.lang.Override
        public PolicyServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new PolicyServiceFutureStub(channel, callOptions);
        }
      };
    return PolicyServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void evaluateSla(com.sentinelflow.policy.v1.EvaluateSlaRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.EvaluateSlaResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEvaluateSlaMethod(), responseObserver);
    }

    /**
     */
    default void evaluateActionPolicy(com.sentinelflow.policy.v1.EvaluateActionPolicyRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.EvaluateActionPolicyResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEvaluateActionPolicyMethod(), responseObserver);
    }

    /**
     */
    default void evaluateRouting(com.sentinelflow.policy.v1.EvaluateRoutingRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.EvaluateRoutingResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEvaluateRoutingMethod(), responseObserver);
    }

    /**
     */
    default void getActivePolicySet(com.sentinelflow.policy.v1.GetActivePolicySetRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.GetActivePolicySetResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetActivePolicySetMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service PolicyService.
   */
  public static abstract class PolicyServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return PolicyServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service PolicyService.
   */
  public static final class PolicyServiceStub
      extends io.grpc.stub.AbstractAsyncStub<PolicyServiceStub> {
    private PolicyServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PolicyServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PolicyServiceStub(channel, callOptions);
    }

    /**
     */
    public void evaluateSla(com.sentinelflow.policy.v1.EvaluateSlaRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.EvaluateSlaResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEvaluateSlaMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void evaluateActionPolicy(com.sentinelflow.policy.v1.EvaluateActionPolicyRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.EvaluateActionPolicyResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEvaluateActionPolicyMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void evaluateRouting(com.sentinelflow.policy.v1.EvaluateRoutingRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.EvaluateRoutingResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEvaluateRoutingMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getActivePolicySet(com.sentinelflow.policy.v1.GetActivePolicySetRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.GetActivePolicySetResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetActivePolicySetMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service PolicyService.
   */
  public static final class PolicyServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<PolicyServiceBlockingV2Stub> {
    private PolicyServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PolicyServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PolicyServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.policy.v1.EvaluateSlaResponse evaluateSla(com.sentinelflow.policy.v1.EvaluateSlaRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getEvaluateSlaMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.policy.v1.EvaluateActionPolicyResponse evaluateActionPolicy(com.sentinelflow.policy.v1.EvaluateActionPolicyRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getEvaluateActionPolicyMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.policy.v1.EvaluateRoutingResponse evaluateRouting(com.sentinelflow.policy.v1.EvaluateRoutingRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getEvaluateRoutingMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.policy.v1.GetActivePolicySetResponse getActivePolicySet(com.sentinelflow.policy.v1.GetActivePolicySetRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGetActivePolicySetMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service PolicyService.
   */
  public static final class PolicyServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<PolicyServiceBlockingStub> {
    private PolicyServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PolicyServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PolicyServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.policy.v1.EvaluateSlaResponse evaluateSla(com.sentinelflow.policy.v1.EvaluateSlaRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEvaluateSlaMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.policy.v1.EvaluateActionPolicyResponse evaluateActionPolicy(com.sentinelflow.policy.v1.EvaluateActionPolicyRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEvaluateActionPolicyMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.policy.v1.EvaluateRoutingResponse evaluateRouting(com.sentinelflow.policy.v1.EvaluateRoutingRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEvaluateRoutingMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.policy.v1.GetActivePolicySetResponse getActivePolicySet(com.sentinelflow.policy.v1.GetActivePolicySetRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetActivePolicySetMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service PolicyService.
   */
  public static final class PolicyServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<PolicyServiceFutureStub> {
    private PolicyServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected PolicyServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new PolicyServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.policy.v1.EvaluateSlaResponse> evaluateSla(
        com.sentinelflow.policy.v1.EvaluateSlaRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEvaluateSlaMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.policy.v1.EvaluateActionPolicyResponse> evaluateActionPolicy(
        com.sentinelflow.policy.v1.EvaluateActionPolicyRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEvaluateActionPolicyMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.policy.v1.EvaluateRoutingResponse> evaluateRouting(
        com.sentinelflow.policy.v1.EvaluateRoutingRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEvaluateRoutingMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.policy.v1.GetActivePolicySetResponse> getActivePolicySet(
        com.sentinelflow.policy.v1.GetActivePolicySetRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetActivePolicySetMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_EVALUATE_SLA = 0;
  private static final int METHODID_EVALUATE_ACTION_POLICY = 1;
  private static final int METHODID_EVALUATE_ROUTING = 2;
  private static final int METHODID_GET_ACTIVE_POLICY_SET = 3;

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
        case METHODID_EVALUATE_SLA:
          serviceImpl.evaluateSla((com.sentinelflow.policy.v1.EvaluateSlaRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.EvaluateSlaResponse>) responseObserver);
          break;
        case METHODID_EVALUATE_ACTION_POLICY:
          serviceImpl.evaluateActionPolicy((com.sentinelflow.policy.v1.EvaluateActionPolicyRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.EvaluateActionPolicyResponse>) responseObserver);
          break;
        case METHODID_EVALUATE_ROUTING:
          serviceImpl.evaluateRouting((com.sentinelflow.policy.v1.EvaluateRoutingRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.EvaluateRoutingResponse>) responseObserver);
          break;
        case METHODID_GET_ACTIVE_POLICY_SET:
          serviceImpl.getActivePolicySet((com.sentinelflow.policy.v1.GetActivePolicySetRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.policy.v1.GetActivePolicySetResponse>) responseObserver);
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
          getEvaluateSlaMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.policy.v1.EvaluateSlaRequest,
              com.sentinelflow.policy.v1.EvaluateSlaResponse>(
                service, METHODID_EVALUATE_SLA)))
        .addMethod(
          getEvaluateActionPolicyMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.policy.v1.EvaluateActionPolicyRequest,
              com.sentinelflow.policy.v1.EvaluateActionPolicyResponse>(
                service, METHODID_EVALUATE_ACTION_POLICY)))
        .addMethod(
          getEvaluateRoutingMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.policy.v1.EvaluateRoutingRequest,
              com.sentinelflow.policy.v1.EvaluateRoutingResponse>(
                service, METHODID_EVALUATE_ROUTING)))
        .addMethod(
          getGetActivePolicySetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.policy.v1.GetActivePolicySetRequest,
              com.sentinelflow.policy.v1.GetActivePolicySetResponse>(
                service, METHODID_GET_ACTIVE_POLICY_SET)))
        .build();
  }

  private static abstract class PolicyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    PolicyServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sentinelflow.policy.v1.PolicyServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("PolicyService");
    }
  }

  private static final class PolicyServiceFileDescriptorSupplier
      extends PolicyServiceBaseDescriptorSupplier {
    PolicyServiceFileDescriptorSupplier() {}
  }

  private static final class PolicyServiceMethodDescriptorSupplier
      extends PolicyServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    PolicyServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (PolicyServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new PolicyServiceFileDescriptorSupplier())
              .addMethod(getEvaluateSlaMethod())
              .addMethod(getEvaluateActionPolicyMethod())
              .addMethod(getEvaluateRoutingMethod())
              .addMethod(getGetActivePolicySetMethod())
              .build();
        }
      }
    }
    return result;
  }
}
