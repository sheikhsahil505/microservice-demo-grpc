package com.microdemo.grpcService;

import com.google.protobuf.Empty;
import com.grpc.common.AllUsers;
import com.grpc.common.UserProto;
import com.grpc.common.UserServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.netty.shaded.io.grpc.netty.NettyChannelBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserReportsGrpcClient {

    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> list = new ArrayList<>();
        ManagedChannel managedChannel;
        try {

            managedChannel = NettyChannelBuilder.forAddress("localhost", 9000).usePlaintext().build();
            UserServiceGrpc.UserServiceBlockingStub stub = UserServiceGrpc.newBlockingStub(managedChannel);
            Empty empty = Empty.newBuilder().build();
            AllUsers allUser = stub.findAllUser(empty);
            for (UserProto us : allUser.getUsersList()) {
                UserDto dto = new UserDto();
                dto.setId(us.getId());
                dto.setCreateAt(us.getCreatedAt());
                dto.setFirstName(us.getFirstName());
                dto.setLastName(us.getLastName());
                dto.setEmail(us.getEmail());
                dto.setPhoneNumber(us.getPhoneNumber());
                list.add(dto);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return ResponseEntity.ok(list);
    }


}
