package org.goafabric.calleeservice.grpc

import org.assertj.core.api.Assertions.assertThat
import org.goafabric.proto.HelloReply
import org.goafabric.proto.HelloRequest
import org.goafabric.proto.HelloWorldGrpc
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.grpc.client.ImportGrpcClients

@ImportGrpcClients(target = "hello", types = [HelloWorldGrpc.HelloWorldBlockingStub::class])
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
class HelloWorldControllerIT {
    @Autowired
    lateinit var helloStub: HelloWorldGrpc.HelloWorldBlockingStub

    @Test
    fun test() {
        val request = HelloRequest.newBuilder().setName("Spring").build()
        val reply: HelloReply = helloStub.sayHello(request)
        assertThat(reply.getMessage()).isEqualTo("Hello Spring")
    }
}