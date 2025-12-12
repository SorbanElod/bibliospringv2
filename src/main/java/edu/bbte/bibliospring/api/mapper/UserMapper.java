package edu.bbte.bibliospring.api.mapper;

import edu.bbte.bibliospring.dto.in.UserInDto;
import edu.bbte.bibliospring.dto.out.UserOutDto;
import edu.bbte.bibliospring.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    public User userInDtoToUser(UserInDto userInDto);

    public UserOutDto userToUserOutDto(User user);
}
