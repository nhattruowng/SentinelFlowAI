package com.sentinelflow.ai.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class AIBrainServiceGrpc {

  private AIBrainServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "sentinelflow.ai.v1.AIBrainService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.SummarizeTicketRequest,
      com.sentinelflow.ai.v1.SummarizeTicketResponse> getSummarizeTicketMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SummarizeTicket",
      requestType = com.sentinelflow.ai.v1.SummarizeTicketRequest.class,
      responseType = com.sentinelflow.ai.v1.SummarizeTicketResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.SummarizeTicketRequest,
      com.sentinelflow.ai.v1.SummarizeTicketResponse> getSummarizeTicketMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.SummarizeTicketRequest, com.sentinelflow.ai.v1.SummarizeTicketResponse> getSummarizeTicketMethod;
    if ((getSummarizeTicketMethod = AIBrainServiceGrpc.getSummarizeTicketMethod) == null) {
      synchronized (AIBrainServiceGrpc.class) {
        if ((getSummarizeTicketMethod = AIBrainServiceGrpc.getSummarizeTicketMethod) == null) {
          AIBrainServiceGrpc.getSummarizeTicketMethod = getSummarizeTicketMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.ai.v1.SummarizeTicketRequest, com.sentinelflow.ai.v1.SummarizeTicketResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SummarizeTicket"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.ai.v1.SummarizeTicketRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.ai.v1.SummarizeTicketResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AIBrainServiceMethodDescriptorSupplier("SummarizeTicket"))
              .build();
        }
      }
    }
    return getSummarizeTicketMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.ClassifyTicketRequest,
      com.sentinelflow.ai.v1.ClassifyTicketResponse> getClassifyTicketMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ClassifyTicket",
      requestType = com.sentinelflow.ai.v1.ClassifyTicketRequest.class,
      responseType = com.sentinelflow.ai.v1.ClassifyTicketResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.ClassifyTicketRequest,
      com.sentinelflow.ai.v1.ClassifyTicketResponse> getClassifyTicketMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.ClassifyTicketRequest, com.sentinelflow.ai.v1.ClassifyTicketResponse> getClassifyTicketMethod;
    if ((getClassifyTicketMethod = AIBrainServiceGrpc.getClassifyTicketMethod) == null) {
      synchronized (AIBrainServiceGrpc.class) {
        if ((getClassifyTicketMethod = AIBrainServiceGrpc.getClassifyTicketMethod) == null) {
          AIBrainServiceGrpc.getClassifyTicketMethod = getClassifyTicketMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.ai.v1.ClassifyTicketRequest, com.sentinelflow.ai.v1.ClassifyTicketResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ClassifyTicket"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.ai.v1.ClassifyTicketRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.ai.v1.ClassifyTicketResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AIBrainServiceMethodDescriptorSupplier("ClassifyTicket"))
              .build();
        }
      }
    }
    return getClassifyTicketMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.EstimateRiskRequest,
      com.sentinelflow.ai.v1.EstimateRiskResponse> getEstimateRiskMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EstimateRisk",
      requestType = com.sentinelflow.ai.v1.EstimateRiskRequest.class,
      responseType = com.sentinelflow.ai.v1.EstimateRiskResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.EstimateRiskRequest,
      com.sentinelflow.ai.v1.EstimateRiskResponse> getEstimateRiskMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.EstimateRiskRequest, com.sentinelflow.ai.v1.EstimateRiskResponse> getEstimateRiskMethod;
    if ((getEstimateRiskMethod = AIBrainServiceGrpc.getEstimateRiskMethod) == null) {
      synchronized (AIBrainServiceGrpc.class) {
        if ((getEstimateRiskMethod = AIBrainServiceGrpc.getEstimateRiskMethod) == null) {
          AIBrainServiceGrpc.getEstimateRiskMethod = getEstimateRiskMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.ai.v1.EstimateRiskRequest, com.sentinelflow.ai.v1.EstimateRiskResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EstimateRisk"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.ai.v1.EstimateRiskRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.ai.v1.EstimateRiskResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AIBrainServiceMethodDescriptorSupplier("EstimateRisk"))
              .build();
        }
      }
    }
    return getEstimateRiskMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest,
      com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse> getGenerateSuggestedActionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GenerateSuggestedActions",
      requestType = com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest.class,
      responseType = com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest,
      com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse> getGenerateSuggestedActionsMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest, com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse> getGenerateSuggestedActionsMethod;
    if ((getGenerateSuggestedActionsMethod = AIBrainServiceGrpc.getGenerateSuggestedActionsMethod) == null) {
      synchronized (AIBrainServiceGrpc.class) {
        if ((getGenerateSuggestedActionsMethod = AIBrainServiceGrpc.getGenerateSuggestedActionsMethod) == null) {
          AIBrainServiceGrpc.getGenerateSuggestedActionsMethod = getGenerateSuggestedActionsMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest, com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateSuggestedActions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new AIBrainServiceMethodDescriptorSupplier("GenerateSuggestedActions"))
              .build();
        }
      }
    }
    return getGenerateSuggestedActionsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AIBrainServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AIBrainServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AIBrainServiceStub>() {
        @java.lang.Override
        public AIBrainServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AIBrainServiceStub(channel, callOptions);
        }
      };
    return AIBrainServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static AIBrainServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AIBrainServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AIBrainServiceBlockingV2Stub>() {
        @java.lang.Override
        public AIBrainServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AIBrainServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return AIBrainServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AIBrainServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AIBrainServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AIBrainServiceBlockingStub>() {
        @java.lang.Override
        public AIBrainServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AIBrainServiceBlockingStub(channel, callOptions);
        }
      };
    return AIBrainServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AIBrainServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AIBrainServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AIBrainServiceFutureStub>() {
        @java.lang.Override
        public AIBrainServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AIBrainServiceFutureStub(channel, callOptions);
        }
      };
    return AIBrainServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void summarizeTicket(com.sentinelflow.ai.v1.SummarizeTicketRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.SummarizeTicketResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSummarizeTicketMethod(), responseObserver);
    }

    /**
     */
    default void classifyTicket(com.sentinelflow.ai.v1.ClassifyTicketRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.ClassifyTicketResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getClassifyTicketMethod(), responseObserver);
    }

    /**
     */
    default void estimateRisk(com.sentinelflow.ai.v1.EstimateRiskRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.EstimateRiskResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEstimateRiskMethod(), responseObserver);
    }

    /**
     */
    default void generateSuggestedActions(com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateSuggestedActionsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service AIBrainService.
   */
  public static abstract class AIBrainServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return AIBrainServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service AIBrainService.
   */
  public static final class AIBrainServiceStub
      extends io.grpc.stub.AbstractAsyncStub<AIBrainServiceStub> {
    private AIBrainServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AIBrainServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AIBrainServiceStub(channel, callOptions);
    }

    /**
     */
    public void summarizeTicket(com.sentinelflow.ai.v1.SummarizeTicketRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.SummarizeTicketResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSummarizeTicketMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void classifyTicket(com.sentinelflow.ai.v1.ClassifyTicketRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.ClassifyTicketResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getClassifyTicketMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void estimateRisk(com.sentinelflow.ai.v1.EstimateRiskRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.EstimateRiskResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEstimateRiskMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void generateSuggestedActions(com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGenerateSuggestedActionsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service AIBrainService.
   */
  public static final class AIBrainServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<AIBrainServiceBlockingV2Stub> {
    private AIBrainServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AIBrainServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AIBrainServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.ai.v1.SummarizeTicketResponse summarizeTicket(com.sentinelflow.ai.v1.SummarizeTicketRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getSummarizeTicketMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.ai.v1.ClassifyTicketResponse classifyTicket(com.sentinelflow.ai.v1.ClassifyTicketRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getClassifyTicketMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.ai.v1.EstimateRiskResponse estimateRisk(com.sentinelflow.ai.v1.EstimateRiskRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getEstimateRiskMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse generateSuggestedActions(com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getGenerateSuggestedActionsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service AIBrainService.
   */
  public static final class AIBrainServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<AIBrainServiceBlockingStub> {
    private AIBrainServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AIBrainServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AIBrainServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.ai.v1.SummarizeTicketResponse summarizeTicket(com.sentinelflow.ai.v1.SummarizeTicketRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSummarizeTicketMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.ai.v1.ClassifyTicketResponse classifyTicket(com.sentinelflow.ai.v1.ClassifyTicketRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getClassifyTicketMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.ai.v1.EstimateRiskResponse estimateRisk(com.sentinelflow.ai.v1.EstimateRiskRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEstimateRiskMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse generateSuggestedActions(com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGenerateSuggestedActionsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AIBrainService.
   */
  public static final class AIBrainServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<AIBrainServiceFutureStub> {
    private AIBrainServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AIBrainServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AIBrainServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.ai.v1.SummarizeTicketResponse> summarizeTicket(
        com.sentinelflow.ai.v1.SummarizeTicketRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSummarizeTicketMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.ai.v1.ClassifyTicketResponse> classifyTicket(
        com.sentinelflow.ai.v1.ClassifyTicketRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getClassifyTicketMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.ai.v1.EstimateRiskResponse> estimateRisk(
        com.sentinelflow.ai.v1.EstimateRiskRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEstimateRiskMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse> generateSuggestedActions(
        com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGenerateSuggestedActionsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SUMMARIZE_TICKET = 0;
  private static final int METHODID_CLASSIFY_TICKET = 1;
  private static final int METHODID_ESTIMATE_RISK = 2;
  private static final int METHODID_GENERATE_SUGGESTED_ACTIONS = 3;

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
        case METHODID_SUMMARIZE_TICKET:
          serviceImpl.summarizeTicket((com.sentinelflow.ai.v1.SummarizeTicketRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.SummarizeTicketResponse>) responseObserver);
          break;
        case METHODID_CLASSIFY_TICKET:
          serviceImpl.classifyTicket((com.sentinelflow.ai.v1.ClassifyTicketRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.ClassifyTicketResponse>) responseObserver);
          break;
        case METHODID_ESTIMATE_RISK:
          serviceImpl.estimateRisk((com.sentinelflow.ai.v1.EstimateRiskRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.EstimateRiskResponse>) responseObserver);
          break;
        case METHODID_GENERATE_SUGGESTED_ACTIONS:
          serviceImpl.generateSuggestedActions((com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse>) responseObserver);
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
          getSummarizeTicketMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.ai.v1.SummarizeTicketRequest,
              com.sentinelflow.ai.v1.SummarizeTicketResponse>(
                service, METHODID_SUMMARIZE_TICKET)))
        .addMethod(
          getClassifyTicketMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.ai.v1.ClassifyTicketRequest,
              com.sentinelflow.ai.v1.ClassifyTicketResponse>(
                service, METHODID_CLASSIFY_TICKET)))
        .addMethod(
          getEstimateRiskMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.ai.v1.EstimateRiskRequest,
              com.sentinelflow.ai.v1.EstimateRiskResponse>(
                service, METHODID_ESTIMATE_RISK)))
        .addMethod(
          getGenerateSuggestedActionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.ai.v1.GenerateSuggestedActionsRequest,
              com.sentinelflow.ai.v1.GenerateSuggestedActionsResponse>(
                service, METHODID_GENERATE_SUGGESTED_ACTIONS)))
        .build();
  }

  private static abstract class AIBrainServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AIBrainServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sentinelflow.ai.v1.AiBrainService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AIBrainService");
    }
  }

  private static final class AIBrainServiceFileDescriptorSupplier
      extends AIBrainServiceBaseDescriptorSupplier {
    AIBrainServiceFileDescriptorSupplier() {}
  }

  private static final class AIBrainServiceMethodDescriptorSupplier
      extends AIBrainServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    AIBrainServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (AIBrainServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AIBrainServiceFileDescriptorSupplier())
              .addMethod(getSummarizeTicketMethod())
              .addMethod(getClassifyTicketMethod())
              .addMethod(getEstimateRiskMethod())
              .addMethod(getGenerateSuggestedActionsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
