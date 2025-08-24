package github.com.Danielhatus.api.mocks;

import github.com.Danielhatus.api.dto.UsersDto;

import java.util.ArrayList;
import java.util.List;

public class MockUsersDto {

    public UsersDto mockDto(){
        UsersDto dto=new UsersDto();
        dto.setId(1L);
        dto.setEmail("sla123@gmail.com");
        dto.setName("nameOneTest");
        dto.setPassword("passwordOne123");
        dto.setConfirmPassword("passwordOne123");
        return dto;
    }

    public UsersDto mockDto2(){
        UsersDto dto=new UsersDto();
        dto.setId(2L);
        dto.setEmail("sla1234@gmail.com");
        dto.setName("nameTwoTest");
        dto.setPassword("passwordTwo123");
        dto.setConfirmPassword("passwordTwo123");
        return dto;
    }

    public List<UsersDto> mockList(){
        List<UsersDto> list=new ArrayList<UsersDto>();
        list.add(mockDto());
        list.add(mockDto2());
        return list;
    }





}
