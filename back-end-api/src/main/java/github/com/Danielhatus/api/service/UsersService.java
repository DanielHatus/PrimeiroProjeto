package github.com.Danielhatus.api.service;

import github.com.Danielhatus.api.ResponseDelete.ResponseDelete;
import github.com.Danielhatus.api.dto.UsersDto;
import github.com.Danielhatus.api.exceptions.typeExceptions.BadRequest;
import github.com.Danielhatus.api.exceptions.typeExceptions.NotFound;
import github.com.Danielhatus.api.mapper.MapperObjects;
import github.com.Danielhatus.api.model.Users;
import github.com.Danielhatus.api.repository.UsersRepository;
import github.com.Danielhatus.api.validationData.ValidationDataUsers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsersService {
    @Autowired
    private UsersRepository repository;

    @Autowired
    private MapperObjects mapper;

    @Autowired
    private ValidationDataUsers validationdata;


    public List<UsersDto> findAll() {
        return mapper.mapperListObject(repository.findAll(), UsersDto.class);
    }

    public UsersDto findById(Long id) {
        Users entity = repository.findById(id)
                .orElseThrow(() -> new NotFound("the entity with that id was not found."));
        return mapper.mapperObject(entity, UsersDto.class);
    }

    public UsersDto createUsers(Users entity) {
        Boolean validateNullOrEmpty = validationdata.validationNullOrEmpty(entity.getName(),
                entity.getPassword(), entity.getConfirmPassword(), entity.getEmail());

        Boolean validateName = validationdata.isValidName(entity.getName());

        Boolean validateEmail = validationdata.validationIsEmailCorrect(entity.getEmail());

        Boolean validatePassword = validationdata.passwordIsValid(entity.getPassword(), entity.getConfirmPassword());

        if (validateNullOrEmpty == false || validateName == false || validateEmail == false || validatePassword == false) {
            throw new BadRequest("bad request, the data is not valid to be inserted into the database.");
        } else {
            return mapper.mapperObject(repository.save(entity), UsersDto.class);
        }
    }

    public UsersDto updateUsers(Users entity) {
        Users checkEntity = repository.findById(entity.getId()) //dado antes de atualizar
                .orElseThrow(() -> new NotFound("the entity with that id was not found."));

        checkEntity.setName(entity.getName());
        checkEntity.setPassword(entity.getPassword());
        checkEntity.setEmail(entity.getEmail());
        checkEntity.setConfirmPassword(entity.getConfirmPassword());
        Boolean validateNullOrEmpty = validationdata.validationNullOrEmpty(checkEntity.getName(),
                checkEntity.getPassword(), checkEntity.getConfirmPassword(), checkEntity.getEmail());

        Boolean validateName = validationdata.isValidName(checkEntity.getName());

        Boolean validateEmail = validationdata.validationIsEmailCorrect(checkEntity.getEmail());

        Boolean validatePassword = validationdata.passwordIsValid(checkEntity.getPassword(), checkEntity.getConfirmPassword());

        if (validateNullOrEmpty == false || validateName == false || validateEmail == false || validatePassword == false) {
            throw new BadRequest("bad request, the data is not valid to be inserted into the database.");
        } else {
            return mapper.mapperObject(repository.save(checkEntity), UsersDto.class);
        }
    }

    public ResponseDelete deleteById(Long id) {
        Users entity = repository.findById(id)
                .orElseThrow(() -> new NotFound("the entity with that id was not found."));
        String name = entity.getName();
        String message = "user " + name + " was successfully deleted";
        repository.deleteById(id);
        ResponseDelete responseDelete = new ResponseDelete(message);
        return responseDelete;
    }

    public ResponseDelete deleteAll() {
        String message = "all users were successfully deleted";
        repository.deleteAll();
        ResponseDelete responseDelete = new ResponseDelete(message);
        return responseDelete;
    }


}
