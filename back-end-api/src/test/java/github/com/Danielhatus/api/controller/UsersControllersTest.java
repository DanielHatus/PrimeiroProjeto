package github.com.Danielhatus.api.controller;

import github.com.Danielhatus.api.dto.UsersDto;
import github.com.Danielhatus.api.mocks.MockUsersDto;
import github.com.Danielhatus.api.service.UsersService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UsersControllersTest {
    @Mock
    private UsersService service;

    @InjectMocks
    private UsersControllers controller;

    private MockUsersDto mock=new MockUsersDto();

    public UsersControllersTest (){
        MockitoAnnotations.openMocks(this);
    }
    @Test
    void findById(){
     when(service.findById(1L)).thenReturn(mock.mockDto());
        UsersDto control=controller.findById(1L);
        assertEquals(1L,control.getId());
        assertEquals("nameOneTest",control.getName());
    }

    @Test
    void findAll(){
        when(service.findAll()).thenReturn(mock.mockList());
        List<UsersDto> list=controller.findAll();
        assertEquals(mock.mockDto(),list.get(0));
        assertEquals(1L,list.get(0).getId());
        assertEquals(mock.mockDto2(),list.get(1));
        assertEquals(2L,list.get(1).getId());
    }

}