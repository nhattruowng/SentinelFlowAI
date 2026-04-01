package com.sentinelflow.eventing.v1;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.grpc.stub.annotations.GrpcGenerated
public final class EventAcknowledgerGrpc {

  private EventAcknowledgerGrpc() {}

  public static final java.lang.String SERVICE_NAME = "sentinelflow.eventing.v1.EventAcknowledger";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sentinelflow.eventing.v1.AckRequest,
      com.sentinelflow.eventing.v1.AckResponse> getAckMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Ack",
      requestType = com.sentinelflow.eventing.v1.AckRequest.class,
      responseType = com.sentinelflow.eventing.v1.AckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sentinelflow.eventing.v1.AckRequest,
      com.sentinelflow.eventing.v1.AckResponse> getAckMethod() {
    io.grpc.MethodDescriptor<com.sentinelflow.eventing.v1.AckRequest, com.sentinelflow.eventing.v1.AckResponse> getAckMethod;
    if ((getAckMethod = EventAcknowledgerGrpc.getAckMethod) == null) {
      synchronized (EventAcknowledgerGrpc.class) {
        if ((getAckMethod = EventAcknowledgerGrpc.getAckMethod) == null) {
          EventAcknowledgerGrpc.getAckMethod = getAckMethod =
              io.grpc.MethodDescriptor.<com.sentinelflow.eventing.v1.AckRequest, com.sentinelflow.eventing.v1.AckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Ack"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.eventing.v1.AckRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sentinelflow.eventing.v1.AckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new EventAcknowledgerMethodDescriptorSupplier("Ack"))
              .build();
        }
      }
    }
    return getAckMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static EventAcknowledgerStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventAcknowledgerStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventAcknowledgerStub>() {
        @java.lang.Override
        public EventAcknowledgerStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventAcknowledgerStub(channel, callOptions);
        }
      };
    return EventAcknowledgerStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static EventAcknowledgerBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventAcknowledgerBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventAcknowledgerBlockingV2Stub>() {
        @java.lang.Override
        public EventAcknowledgerBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventAcknowledgerBlockingV2Stub(channel, callOptions);
        }
      };
    return EventAcknowledgerBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static EventAcknowledgerBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventAcknowledgerBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventAcknowledgerBlockingStub>() {
        @java.lang.Override
        public EventAcknowledgerBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventAcknowledgerBlockingStub(channel, callOptions);
        }
      };
    return EventAcknowledgerBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static EventAcknowledgerFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<EventAcknowledgerFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<EventAcknowledgerFutureStub>() {
        @java.lang.Override
        public EventAcknowledgerFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new EventAcknowledgerFutureStub(channel, callOptions);
        }
      };
    return EventAcknowledgerFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void ack(com.sentinelflow.eventing.v1.AckRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.eventing.v1.AckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAckMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service EventAcknowledger.
   */
  public static abstract class EventAcknowledgerImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return EventAcknowledgerGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service EventAcknowledger.
   */
  public static final class EventAcknowledgerStub
      extends io.grpc.stub.AbstractAsyncStub<EventAcknowledgerStub> {
    private EventAcknowledgerStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventAcknowledgerStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventAcknowledgerStub(channel, callOptions);
    }

    /**
     */
    public void ack(com.sentinelflow.eventing.v1.AckRequest request,
        io.grpc.stub.StreamObserver<com.sentinelflow.eventing.v1.AckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAckMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service EventAcknowledger.
   */
  public static final class EventAcknowledgerBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<EventAcknowledgerBlockingV2Stub> {
    private EventAcknowledgerBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventAcknowledgerBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventAcknowledgerBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.eventing.v1.AckResponse ack(com.sentinelflow.eventing.v1.AckRequest request) throws io.grpc.StatusException {
      return io.grpc.stub.ClientCalls.blockingV2UnaryCall(
          getChannel(), getAckMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service EventAcknowledger.
   */
  public static final class EventAcknowledgerBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<EventAcknowledgerBlockingStub> {
    private EventAcknowledgerBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventAcknowledgerBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventAcknowledgerBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sentinelflow.eventing.v1.AckResponse ack(com.sentinelflow.eventing.v1.AckRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAckMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service EventAcknowledger.
   */
  public static final class EventAcknowledgerFutureStub
      extends io.grpc.stub.AbstractFutureStub<EventAcknowledgerFutureStub> {
    private EventAcknowledgerFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected EventAcknowledgerFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new EventAcknowledgerFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sentinelflow.eventing.v1.AckResponse> ack(
        com.sentinelflow.eventing.v1.AckRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAckMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_ACK = 0;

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
        case METHODID_ACK:
          serviceImpl.ack((com.sentinelflow.eventing.v1.AckRequest) request,
              (io.grpc.stub.StreamObserver<com.sentinelflow.eventing.v1.AckResponse>) responseObserver);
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
          getAckMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sentinelflow.eventing.v1.AckRequest,
              com.sentinelflow.eventing.v1.AckResponse>(
                service, METHODID_ACK)))
        .build();
  }

  private static abstract class EventAcknowledgerBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    EventAcknowledgerBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sentinelflow.eventing.v1.Eventing.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("EventAcknowledger");
    }
  }

  private static final class EventAcknowledgerFileDescriptorSupplier
      extends EventAcknowledgerBaseDescriptorSupplier {
    EventAcknowledgerFileDescriptorSupplier() {}
  }

  private static final class EventAcknowledgerMethodDescriptorSupplier
      extends EventAcknowledgerBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    EventAcknowledgerMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (EventAcknowledgerGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new EventAcknowledgerFileDescriptorSupplier())
              .addMethod(getAckMethod())
              .build();
        }
      }
    }
    return result;
  }
}
