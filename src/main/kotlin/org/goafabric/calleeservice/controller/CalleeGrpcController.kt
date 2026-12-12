package org.goafabric.calleeservice.controller

import io.grpc.stub.StreamObserver
import org.goafabric.calleeservice.logic.CalleeLogic
import org.goafabric.proto.CalleeGrpc
import org.goafabric.proto.CalleeReply
import org.goafabric.proto.CalleeRequest
import org.springframework.grpc.server.service.GrpcService

//grpcurl -d '{"name":"Heisenberg"}' -plaintext localhost:50900 Callee.SayMyName
@GrpcService
class CalleeGrpcController(private val calleeLogic : CalleeLogic) : CalleeGrpc.CalleeImplBase() {
    override fun sayMyName(request: CalleeRequest, responseObserver: StreamObserver<CalleeReply>) {
        val callee = calleeLogic.sayMyName(request.name)
        val reply = CalleeReply.newBuilder()
            .setId(callee.id)
            .setMessage(callee.message).build()
        responseObserver.onNext(reply)
        responseObserver.onCompleted()

    }
}