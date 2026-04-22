package com.nhuhuy05.identity_service.mapper;
import com.nhuhuy05.identity_service.dto.request.RoleRequest;
import com.nhuhuy05.identity_service.dto.response.RoleResponse;
import com.nhuhuy05.identity_service.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    // Ánh xạ từ RoleRequest sang Role
    @Mapping(target = "permissions", ignore = true) // Lấy permissions từ RoleRequest
    Role toRole(RoleRequest request);
    // Ánh xạ từ Role sang RoleResponse
    RoleResponse toRoleResponse(Role role);
}
