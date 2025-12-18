package com.example.microdemo.user_service.grpcService;

import com.example.microdemo.user_service.dto.UserDto;
import com.example.microdemo.user_service.service.UserService;
import com.grpc.common.AllUsers;
import com.grpc.common.UserProto;
import com.grpc.common.UserServiceGrpc;
import io.grpc.stub.StreamObserver;

import java.util.ArrayList;
import java.util.List;

@net.devh.boot.grpc.server.service.GrpcService
public class GrpcService extends UserServiceGrpc.UserServiceImplBase {

    private final UserService userService;

    public GrpcService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void findAllUser(com.google.protobuf.Empty request,
                            StreamObserver<AllUsers> responseObserver) {

        List<UserDto> userDtos = userService.listAll();
        AllUsers.Builder allUserBuilder = AllUsers.newBuilder();
        List<UserProto> userProtos = new ArrayList<>();
        for (UserDto userDto : userDtos) {
            UserProto.Builder builder = UserProto.newBuilder()
                    .setId(userDto.getId())
                    .setCreatedAt(userDto.getCreatedAt().toString())
                    .setFirstName(userDto.getFirstName())
                    .setLastName(userDto.getLastName())
                    .setEmail(userDto.getEmail())
                    .setPhoneNumber(userDto.getPhoneNumber());

            userProtos.add(builder.build());
        }
        allUserBuilder.addAllUsers(userProtos);
        responseObserver.onNext(allUserBuilder.build());
        responseObserver.onCompleted();

    }
}
