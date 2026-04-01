package com.sentinelflow.workflow.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class WorkflowServiceGrpc {

  private WorkflowServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "sentinelflow.workflow.v1.WorkflowService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.CreateCaseRequest,
      com.sentinelflow.workflow.v1.CaseRecord> getCreateCaseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateCase",
      requestType = com.sentinelflow.workflow.v1.CreateCaseRequest.class,
      responseType = com.sentinelflow.workflow.v1.CaseRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.CreateCaseRequest,
      com.sentinelflow.workflow.v1.CaseRecord> getCreateCaseMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.CreateCaseRequest, com.sentinelflow.workflow.v1.CaseRecord> getCreateCaseMethod;
    if ((getCreateCaseMethod = WorkflowServiceGrpc.getCreateCaseMethod) == null) {
      synchronized (WorkflowServiceGrpc.class) {
        if ((getCreateCaseMethod = WorkflowServiceGrpc.getCreateCaseMethod) == null) {
          WorkflowServiceGrpc.getCreateCaseMethod = getCreateCaseMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.workflow.v1.CreateCaseRequest, com.sentinelflow.workflow.v1.CaseRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateCase"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.CreateCaseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.CaseRecord.getDefaultInstance()))
              .setSchemaDescriptor(new WorkflowServiceMethodDescriptorSupplier("CreateCase"))
              .build();
        }
      }
    }
    return getCreateCaseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.CreateTaskRequest,
      com.sentinelflow.workflow.v1.TaskRecord> getCreateTaskMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateTask",
      requestType = com.sentinelflow.workflow.v1.CreateTaskRequest.class,
      responseType = com.sentinelflow.workflow.v1.TaskRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.CreateTaskRequest,
      com.sentinelflow.workflow.v1.TaskRecord> getCreateTaskMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.CreateTaskRequest, com.sentinelflow.workflow.v1.TaskRecord> getCreateTaskMethod;
    if ((getCreateTaskMethod = WorkflowServiceGrpc.getCreateTaskMethod) == null) {
      synchronized (WorkflowServiceGrpc.class) {
        if ((getCreateTaskMethod = WorkflowServiceGrpc.getCreateTaskMethod) == null) {
          WorkflowServiceGrpc.getCreateTaskMethod = getCreateTaskMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.workflow.v1.CreateTaskRequest, com.sentinelflow.workflow.v1.TaskRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateTask"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.CreateTaskRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.TaskRecord.getDefaultInstance()))
              .setSchemaDescriptor(new WorkflowServiceMethodDescriptorSupplier("CreateTask"))
              .build();
        }
      }
    }
    return getCreateTaskMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.RequestApprovalRequest,
      com.sentinelflow.workflow.v1.TaskRecord> getRequestApprovalMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "RequestApproval",
      requestType = com.sentinelflow.workflow.v1.RequestApprovalRequest.class,
      responseType = com.sentinelflow.workflow.v1.TaskRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.RequestApprovalRequest,
      com.sentinelflow.workflow.v1.TaskRecord> getRequestApprovalMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.RequestApprovalRequest, com.sentinelflow.workflow.v1.TaskRecord> getRequestApprovalMethod;
    if ((getRequestApprovalMethod = WorkflowServiceGrpc.getRequestApprovalMethod) == null) {
      synchronized (WorkflowServiceGrpc.class) {
        if ((getRequestApprovalMethod = WorkflowServiceGrpc.getRequestApprovalMethod) == null) {
          WorkflowServiceGrpc.getRequestApprovalMethod = getRequestApprovalMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.workflow.v1.RequestApprovalRequest, com.sentinelflow.workflow.v1.TaskRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "RequestApproval"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.RequestApprovalRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.TaskRecord.getDefaultInstance()))
              .setSchemaDescriptor(new WorkflowServiceMethodDescriptorSupplier("RequestApproval"))
              .build();
        }
      }
    }
    return getRequestApprovalMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.EscalateCaseRequest,
      com.sentinelflow.workflow.v1.CaseRecord> getEscalateCaseMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "EscalateCase",
      requestType = com.sentinelflow.workflow.v1.EscalateCaseRequest.class,
      responseType = com.sentinelflow.workflow.v1.CaseRecord.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.EscalateCaseRequest,
      com.sentinelflow.workflow.v1.CaseRecord> getEscalateCaseMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.EscalateCaseRequest, com.sentinelflow.workflow.v1.CaseRecord> getEscalateCaseMethod;
    if ((getEscalateCaseMethod = WorkflowServiceGrpc.getEscalateCaseMethod) == null) {
      synchronized (WorkflowServiceGrpc.class) {
        if ((getEscalateCaseMethod = WorkflowServiceGrpc.getEscalateCaseMethod) == null) {
          WorkflowServiceGrpc.getEscalateCaseMethod = getEscalateCaseMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.workflow.v1.EscalateCaseRequest, com.sentinelflow.workflow.v1.CaseRecord>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "EscalateCase"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.EscalateCaseRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.CaseRecord.getDefaultInstance()))
              .setSchemaDescriptor(new WorkflowServiceMethodDescriptorSupplier("EscalateCase"))
              .build();
        }
      }
    }
    return getEscalateCaseMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.ListCasesRequest,
      com.sentinelflow.workflow.v1.ListCasesResponse> getListCasesMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListCases",
      requestType = com.sentinelflow.workflow.v1.ListCasesRequest.class,
      responseType = com.sentinelflow.workflow.v1.ListCasesResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.ListCasesRequest,
      com.sentinelflow.workflow.v1.ListCasesResponse> getListCasesMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.ListCasesRequest, com.sentinelflow.workflow.v1.ListCasesResponse> getListCasesMethod;
    if ((getListCasesMethod = WorkflowServiceGrpc.getListCasesMethod) == null) {
      synchronized (WorkflowServiceGrpc.class) {
        if ((getListCasesMethod = WorkflowServiceGrpc.getListCasesMethod) == null) {
          WorkflowServiceGrpc.getListCasesMethod = getListCasesMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.workflow.v1.ListCasesRequest, com.sentinelflow.workflow.v1.ListCasesResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListCases"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.ListCasesRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.ListCasesResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkflowServiceMethodDescriptorSupplier("ListCases"))
              .build();
        }
      }
    }
    return getListCasesMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.ListTasksRequest,
      com.sentinelflow.workflow.v1.ListTasksResponse> getListTasksMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListTasks",
      requestType = com.sentinelflow.workflow.v1.ListTasksRequest.class,
      responseType = com.sentinelflow.workflow.v1.ListTasksResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.ListTasksRequest,
      com.sentinelflow.workflow.v1.ListTasksResponse> getListTasksMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.workflow.v1.ListTasksRequest, com.sentinelflow.workflow.v1.ListTasksResponse> getListTasksMethod;
    if ((getListTasksMethod = WorkflowServiceGrpc.getListTasksMethod) == null) {
      synchronized (WorkflowServiceGrpc.class) {
        if ((getListTasksMethod = WorkflowServiceGrpc.getListTasksMethod) == null) {
          WorkflowServiceGrpc.getListTasksMethod = getListTasksMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.workflow.v1.ListTasksRequest, com.sentinelflow.workflow.v1.ListTasksResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTasks"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.ListTasksRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.workflow.v1.ListTasksResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WorkflowServiceMethodDescriptorSupplier("ListTasks"))
              .build();
        }
      }
    }
    return getListTasksMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static WorkflowServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkflowServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkflowServiceStub>() {
        @java.lang.Override
        public WorkflowServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkflowServiceStub(channel, callOptions);
        }
      };
    return WorkflowServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static WorkflowServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkflowServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkflowServiceBlockingV2Stub>() {
        @java.lang.Override
        public WorkflowServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkflowServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return WorkflowServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static WorkflowServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkflowServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkflowServiceBlockingStub>() {
        @java.lang.Override
        public WorkflowServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkflowServiceBlockingStub(channel, callOptions);
        }
      };
    return WorkflowServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static WorkflowServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WorkflowServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WorkflowServiceFutureStub>() {
        @java.lang.Override
        public WorkflowServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WorkflowServiceFutureStub(channel, callOptions);
        }
      };
    return WorkflowServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void createCase(com.sentinelflow.workflow.v1.CreateCaseRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.CaseRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateCaseMethod(), responseObserver);
    }

    /**
     */
    default void createTask(com.sentinelflow.workflow.v1.CreateTaskRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.TaskRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateTaskMethod(), responseObserver);
    }

    /**
     */
    default void requestApproval(com.sentinelflow.workflow.v1.RequestApprovalRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.TaskRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRequestApprovalMethod(), responseObserver);
    }

    /**
     */
    default void escalateCase(com.sentinelflow.workflow.v1.EscalateCaseRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.CaseRecord> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getEscalateCaseMethod(), responseObserver);
    }

    /**
     */
    default void listCases(com.sentinelflow.workflow.v1.ListCasesRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.ListCasesResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListCasesMethod(), responseObserver);
    }

    /**
     */
    default void listTasks(com.sentinelflow.workflow.v1.ListTasksRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.ListTasksResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTasksMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service WorkflowService.
   */
  public static abstract class WorkflowServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return WorkflowServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service WorkflowService.
   */
  public static final class WorkflowServiceStub
      extends io.grpc.stub.AbstractAsyncStub<WorkflowServiceStub> {
    private WorkflowServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkflowServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkflowServiceStub(channel, callOptions);
    }

    /**
     */
    public void createCase(com.sentinelflow.workflow.v1.CreateCaseRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.CaseRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateCaseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createTask(com.sentinelflow.workflow.v1.CreateTaskRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.TaskRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateTaskMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void requestApproval(com.sentinelflow.workflow.v1.RequestApprovalRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.TaskRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRequestApprovalMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void escalateCase(com.sentinelflow.workflow.v1.EscalateCaseRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.CaseRecord> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getEscalateCaseMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listCases(com.sentinelflow.workflow.v1.ListCasesRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.ListCasesResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListCasesMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listTasks(com.sentinelflow.workflow.v1.ListTasksRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.ListTasksResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListTasksMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service WorkflowService.
   */
  public static final class WorkflowServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<WorkflowServiceBlockingV2Stub> {
    private WorkflowServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkflowServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkflowServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.CaseRecord createCase(com.sentinelflow.workflow.v1.CreateCaseRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateCaseMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.TaskRecord createTask(com.sentinelflow.workflow.v1.CreateTaskRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getCreateTaskMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.TaskRecord requestApproval(com.sentinelflow.workflow.v1.RequestApprovalRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getRequestApprovalMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.CaseRecord escalateCase(com.sentinelflow.workflow.v1.EscalateCaseRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getEscalateCaseMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.ListCasesResponse listCases(com.sentinelflow.workflow.v1.ListCasesRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListCasesMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.ListTasksResponse listTasks(com.sentinelflow.workflow.v1.ListTasksRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getListTasksMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service WorkflowService.
   */
  public static final class WorkflowServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<WorkflowServiceBlockingStub> {
    private WorkflowServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkflowServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkflowServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.CaseRecord createCase(com.sentinelflow.workflow.v1.CreateCaseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateCaseMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.TaskRecord createTask(com.sentinelflow.workflow.v1.CreateTaskRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateTaskMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.TaskRecord requestApproval(com.sentinelflow.workflow.v1.RequestApprovalRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRequestApprovalMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.CaseRecord escalateCase(com.sentinelflow.workflow.v1.EscalateCaseRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getEscalateCaseMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.ListCasesResponse listCases(com.sentinelflow.workflow.v1.ListCasesRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListCasesMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sentinelflow.workflow.v1.ListTasksResponse listTasks(com.sentinelflow.workflow.v1.ListTasksRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListTasksMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service WorkflowService.
   */
  public static final class WorkflowServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<WorkflowServiceFutureStub> {
    private WorkflowServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WorkflowServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WorkflowServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.workflow.v1.CaseRecord> createCase(
        com.sentinelflow.workflow.v1.CreateCaseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateCaseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.workflow.v1.TaskRecord> createTask(
        com.sentinelflow.workflow.v1.CreateTaskRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateTaskMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.workflow.v1.TaskRecord> requestApproval(
        com.sentinelflow.workflow.v1.RequestApprovalRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRequestApprovalMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.workflow.v1.CaseRecord> escalateCase(
        com.sentinelflow.workflow.v1.EscalateCaseRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getEscalateCaseMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.workflow.v1.ListCasesResponse> listCases(
        com.sentinelflow.workflow.v1.ListCasesRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListCasesMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.workflow.v1.ListTasksResponse> listTasks(
        com.sentinelflow.workflow.v1.ListTasksRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListTasksMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_CASE = 0;
  private static final int METHODID_CREATE_TASK = 1;
  private static final int METHODID_REQUEST_APPROVAL = 2;
  private static final int METHODID_ESCALATE_CASE = 3;
  private static final int METHODID_LIST_CASES = 4;
  private static final int METHODID_LIST_TASKS = 5;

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
        case METHODID_CREATE_CASE:
          serviceImpl.createCase((com.sentinelflow.workflow.v1.CreateCaseRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.CaseRecord>) responseObserver);
          break;
        case METHODID_CREATE_TASK:
          serviceImpl.createTask((com.sentinelflow.workflow.v1.CreateTaskRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.TaskRecord>) responseObserver);
          break;
        case METHODID_REQUEST_APPROVAL:
          serviceImpl.requestApproval((com.sentinelflow.workflow.v1.RequestApprovalRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.TaskRecord>) responseObserver);
          break;
        case METHODID_ESCALATE_CASE:
          serviceImpl.escalateCase((com.sentinelflow.workflow.v1.EscalateCaseRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.CaseRecord>) responseObserver);
          break;
        case METHODID_LIST_CASES:
          serviceImpl.listCases((com.sentinelflow.workflow.v1.ListCasesRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.ListCasesResponse>) responseObserver);
          break;
        case METHODID_LIST_TASKS:
          serviceImpl.listTasks((com.sentinelflow.workflow.v1.ListTasksRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.workflow.v1.ListTasksResponse>) responseObserver);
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
          getCreateCaseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.workflow.v1.CreateCaseRequest,
              com.sentinelflow.workflow.v1.CaseRecord>(
                service, METHODID_CREATE_CASE)))
        .addMethod(
          getCreateTaskMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.workflow.v1.CreateTaskRequest,
              com.sentinelflow.workflow.v1.TaskRecord>(
                service, METHODID_CREATE_TASK)))
        .addMethod(
          getRequestApprovalMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.workflow.v1.RequestApprovalRequest,
              com.sentinelflow.workflow.v1.TaskRecord>(
                service, METHODID_REQUEST_APPROVAL)))
        .addMethod(
          getEscalateCaseMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.workflow.v1.EscalateCaseRequest,
              com.sentinelflow.workflow.v1.CaseRecord>(
                service, METHODID_ESCALATE_CASE)))
        .addMethod(
          getListCasesMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.workflow.v1.ListCasesRequest,
              com.sentinelflow.workflow.v1.ListCasesResponse>(
                service, METHODID_LIST_CASES)))
        .addMethod(
          getListTasksMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.workflow.v1.ListTasksRequest,
              com.sentinelflow.workflow.v1.ListTasksResponse>(
                service, METHODID_LIST_TASKS)))
        .build();
  }

  private static abstract class WorkflowServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    WorkflowServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sentinelflow.workflow.v1.WorkflowServiceOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("WorkflowService");
    }
  }

  private static final class WorkflowServiceFileDescriptorSupplier
      extends WorkflowServiceBaseDescriptorSupplier {
    WorkflowServiceFileDescriptorSupplier() {}
  }

  private static final class WorkflowServiceMethodDescriptorSupplier
      extends WorkflowServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    WorkflowServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (WorkflowServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new WorkflowServiceFileDescriptorSupplier())
              .addMethod(getCreateCaseMethod())
              .addMethod(getCreateTaskMethod())
              .addMethod(getRequestApprovalMethod())
              .addMethod(getEscalateCaseMethod())
              .addMethod(getListCasesMethod())
              .addMethod(getListTasksMethod())
              .build();
        }
      }
    }
    return result;
  }
}
