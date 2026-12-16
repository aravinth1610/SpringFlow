package com.springflow.customers.mapper;

import com.springflow.customers.entity.Address;
import com.springflow.customers.entity.Code;
import com.springflow.customers.payload.request.AddressRequest;
import com.springflow.customers.util.CodeUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AddressMapper {

    private final CodeUtil codeUtil;

    public Address toEntity(AddressRequest request) {

        Address address = new Address();

        BeanUtils.copyProperties(request, address);

        Code country = codeUtil.findCode(
                request.country(), "COUNTRY"
        );

        Code state = codeUtil.findCode(
                request.state(), "STATE"
        );

        if (state.getParentCode() == null ||
                !state.getParentCode().getCodeId()
                        .equals(country.getCodeId())) {

            throw new IllegalArgumentException(
                    "Selected state does not belong to selected country"
            );
        }

        address.setCountry(country);
        address.setState(state);

        return address;
    }
}
