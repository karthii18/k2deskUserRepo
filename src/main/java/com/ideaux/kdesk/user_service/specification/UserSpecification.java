package com.ideaux.kdesk.user_service.specification;

import com.ideaux.kdesk.user_service.customData.UserRole;
import com.ideaux.kdesk.user_service.entity.UserEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class UserSpecification {

    public Specification<UserEntity> hasRole(UserRole role) {
        return ((user, query, cb) -> {
           if(role==null) return cb.conjunction();

           return cb.equal(user.get("role"), role);
        });
    }
}
