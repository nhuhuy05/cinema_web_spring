package com.nhuhuy05.identity_service.mapper;

import com.nhuhuy05.identity_service.dto.request.PermissionRequest;
import com.nhuhuy05.identity_service.dto.response.PermissionReponse;
import com.nhuhuy05.identity_service.entity.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
   //toPermission chuyển đổi  PermissionRequest thành Permission
   Permission toPermission(PermissionRequest request);
  // toPermissionReponse chuyển đổi Permission(dữ liệu của database trả về ngươi dùng) thành reponse
   PermissionReponse toPermissionReponse(Permission permission);

}

