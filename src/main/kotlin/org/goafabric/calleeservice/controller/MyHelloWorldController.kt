package org.goafabric.calleeservice.controller

import io.grpc.stub.StreamObserver
import org.goafabric.proto.HelloReply
import org.goafabric.proto.HelloRequest
import org.goafabric.proto.HelloWorldGrpc
import org.springframework.grpc.server.service.GrpcService

//grpcurl -d '{"name":"Spring"}' -plaintext localhost:50900 HelloWorld.SayHello
@GrpcService
class MyHelloWorldController : HelloWorldGrpc.HelloWorldImplBase() {

    override fun sayHello(request: HelloRequest, responseObserver: StreamObserver<HelloReply>) {
        val message = "Hello '${request.getName()}'"
        val reply = HelloReply.newBuilder()
            .setMessage(message).build()
        responseObserver.onNext(reply)
        responseObserver.onCompleted()
    }

}