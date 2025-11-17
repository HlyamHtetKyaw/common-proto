package com.hlyam.waiter.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.57.0)",
    comments = "Source: waiter.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class WaiterServiceGrpc {

  private WaiterServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "com.hlyam.waiter.WaiterService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.hlyam.waiter.grpc.CreateOrderRequest,
      com.hlyam.waiter.grpc.OrderResponse> getCreateOrderMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateOrder",
      requestType = com.hlyam.waiter.grpc.CreateOrderRequest.class,
      responseType = com.hlyam.waiter.grpc.OrderResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.hlyam.waiter.grpc.CreateOrderRequest,
      com.hlyam.waiter.grpc.OrderResponse> getCreateOrderMethod() {
    io.grpc.MethodDescriptor<com.hlyam.waiter.grpc.CreateOrderRequest, com.hlyam.waiter.grpc.OrderResponse> getCreateOrderMethod;
    if ((getCreateOrderMethod = WaiterServiceGrpc.getCreateOrderMethod) == null) {
      synchronized (WaiterServiceGrpc.class) {
        if ((getCreateOrderMethod = WaiterServiceGrpc.getCreateOrderMethod) == null) {
          WaiterServiceGrpc.getCreateOrderMethod = getCreateOrderMethod =
              io.grpc.MethodDescriptor.<com.hlyam.waiter.grpc.CreateOrderRequest, com.hlyam.waiter.grpc.OrderResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateOrder"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.hlyam.waiter.grpc.CreateOrderRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.hlyam.waiter.grpc.OrderResponse.getDefaultInstance()))
              .setSchemaDescriptor(new WaiterServiceMethodDescriptorSupplier("CreateOrder"))
              .build();
        }
      }
    }
    return getCreateOrderMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static WaiterServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WaiterServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WaiterServiceStub>() {
        @java.lang.Override
        public WaiterServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WaiterServiceStub(channel, callOptions);
        }
      };
    return WaiterServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static WaiterServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WaiterServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WaiterServiceBlockingStub>() {
        @java.lang.Override
        public WaiterServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WaiterServiceBlockingStub(channel, callOptions);
        }
      };
    return WaiterServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static WaiterServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<WaiterServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<WaiterServiceFutureStub>() {
        @java.lang.Override
        public WaiterServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new WaiterServiceFutureStub(channel, callOptions);
        }
      };
    return WaiterServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void createOrder(com.hlyam.waiter.grpc.CreateOrderRequest request,
        io.grpc.stub.StreamObserver<com.hlyam.waiter.grpc.OrderResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateOrderMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service WaiterService.
   */
  public static abstract class WaiterServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return WaiterServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service WaiterService.
   */
  public static final class WaiterServiceStub
      extends io.grpc.stub.AbstractAsyncStub<WaiterServiceStub> {
    private WaiterServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WaiterServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WaiterServiceStub(channel, callOptions);
    }

    /**
     */
    public void createOrder(com.hlyam.waiter.grpc.CreateOrderRequest request,
        io.grpc.stub.StreamObserver<com.hlyam.waiter.grpc.OrderResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateOrderMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service WaiterService.
   */
  public static final class WaiterServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<WaiterServiceBlockingStub> {
    private WaiterServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WaiterServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WaiterServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.hlyam.waiter.grpc.OrderResponse createOrder(com.hlyam.waiter.grpc.CreateOrderRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateOrderMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service WaiterService.
   */
  public static final class WaiterServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<WaiterServiceFutureStub> {
    private WaiterServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected WaiterServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new WaiterServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.hlyam.waiter.grpc.OrderResponse> createOrder(
        com.hlyam.waiter.grpc.CreateOrderRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateOrderMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_CREATE_ORDER = 0;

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
        case METHODID_CREATE_ORDER:
          serviceImpl.createOrder((com.hlyam.waiter.grpc.CreateOrderRequest) request,
              (io.grpc.stub.StreamObserver<com.hlyam.waiter.grpc.OrderResponse>) responseObserver);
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
          getCreateOrderMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.hlyam.waiter.grpc.CreateOrderRequest,
              com.hlyam.waiter.grpc.OrderResponse>(
                service, METHODID_CREATE_ORDER)))
        .build();
  }

  private static abstract class WaiterServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    WaiterServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.hlyam.waiter.grpc.WaiterProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("WaiterService");
    }
  }

  private static final class WaiterServiceFileDescriptorSupplier
      extends WaiterServiceBaseDescriptorSupplier {
    WaiterServiceFileDescriptorSupplier() {}
  }

  private static final class WaiterServiceMethodDescriptorSupplier
      extends WaiterServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    WaiterServiceMethodDescriptorSupplier(java.lang.String methodName) {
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
      synchronized (WaiterServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new WaiterServiceFileDescriptorSupplier())
              .addMethod(getCreateOrderMethod())
              .build();
        }
      }
    }
    return result;
  }
}
