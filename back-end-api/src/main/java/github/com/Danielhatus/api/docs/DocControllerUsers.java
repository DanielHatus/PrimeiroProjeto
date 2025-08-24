package github.com.Danielhatus.api.docs;

import github.com.Danielhatus.api.ResponseDelete.ResponseDelete;
import github.com.Danielhatus.api.dto.UsersDto;
import github.com.Danielhatus.api.model.Users;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(name = "Users",
        description = "This method receives data, validates it, inserts it into the " +
                "database or " + "returns a message in the body of the request regarding the problem. " +
                "The available methods are find, findAll, createUser, updateUser, " +
                "deleteById and deleteAll.")
public interface DocControllerUsers {

    @Operation(
            summary = "displays all data for all users in a list.",
            description = "when called, it returns in json or xml form the data of all " +
                    "registered users, if there is no registered user the return will be " +
                    "an empty list -> [] <-",
            tags = {"Users"},
            responses = {
                    @ApiResponse(
                            description = "Success",
                            responseCode = "200",
                            content = @Content(
                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    array = @ArraySchema(schema = @Schema(implementation = UsersDto.class)))
                    )
                    ,@ApiResponse( description = "Bad Request"
                    ,responseCode = "400"
                    ,content = @Content
            ),      @ApiResponse(description = "Internal Server Error"
                    ,responseCode = "500"
                    ,content = @Content)
                   ,@ApiResponse(description = "Unauthorized"
                    ,responseCode = "401"
                    ,content = @Content)
            }
    )

    public List<UsersDto> findAll();

    @Operation(
            summary = "takes the entity by id and returns it as json or xml.",
            description = "The entity ID is passed, a check is made to see if the ID actually exists in the database. If it does, " +
                    "the user data for the passed ID is returned via the request body.",
            tags = {"Users"},
            responses ={
                    @ApiResponse(
                            description = "Success"
                            , responseCode ="200"
                            ,content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE
                            ,schema = @Schema(implementation = UsersDto.class))
                    ),@ApiResponse(
                            description = "Not Found"
                            ,responseCode = "404"
                            ,content = @Content
                    ),@ApiResponse(
                    description = "Unauthorized"
                    ,responseCode = "401"
                    ,content = @Content
                  ),@ApiResponse(
                    description = "Internal Server Error"
                    ,responseCode = "401"
                    ,content = @Content
            )

    }

    )
    public UsersDto findById(Long id);

    @Operation(
            summary = "creates a new user and inserts it into the database.",
            description = "The user's data is passed via the request body to be inserted into the database. Data validation is performed to" +
                    " check whether the data actually meets the API's needs. If any data is incorrectly registered, a bad request and status" +
                    " code 400 are returned.",
            tags = {"Users"},
            responses ={
                    @ApiResponse(
                            description = "Created"
                            , responseCode ="201"
                            ,content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE
                            ,schema = @Schema(implementation =UsersDto.class))
                    ),@ApiResponse(
                    description = "Bad Request"
                    ,responseCode = "400"
                    ,content = @Content
            ),@ApiResponse(
                    description = "Unauthorized"
                    ,responseCode = "401"
                    ,content = @Content
            ),@ApiResponse(
                    description = "Internal Server Error"
                    ,responseCode = "401"
                    ,content = @Content
            )

            }

    )
    public ResponseEntity<UsersDto> createUser(Users entity);

    @Operation(
            summary = "updates user data.",
            description = "The user data that will be updated is passed through the request body. A check is made to see if the ID passed " +
                    "by the client actually exists in the database. If it does, the data will be updated. However, if the ID does not " +
                    "exist in the database, a bad request and status code 400 are returned.",
            tags = {"Users"},
            responses ={
                    @ApiResponse(
                            description = "Success"
                            , responseCode ="200"
                            ,content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE
                            ,schema = @Schema(implementation =UsersDto.class))
                    ),@ApiResponse(
                    description = "Bad Request"
                    ,responseCode = "400"
                    ,content = @Content
            ),@ApiResponse(
                    description = "Unauthorized"
                    ,responseCode = "401"
                    ,content = @Content
            ),@ApiResponse(
                    description = "Internal Server Error"
                    ,responseCode = "401"
                    ,content = @Content
            )

            }

    )

    public UsersDto updateUser(Users entity);

    @Operation(
            summary = "delete the user through the id",
            description = "The ID is passed to that particular user to be deleted, a check is made to see if that ID actually exists in " +
                    "the database, if so, it returns the status code 200 with the message: x(user) was successfully deleted.",
            tags = {"Users"},
            responses ={
                    @ApiResponse(
                            description = "Success"
                            , responseCode ="200"
                            ,content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE
                            ,schema = @Schema(implementation =ResponseDelete.class))
                    ),@ApiResponse(
                    description = "Not found"
                    ,responseCode = "404"
                    ,content = @Content
            ),@ApiResponse(
                    description = "Unauthorized"
                    ,responseCode = "401"
                    ,content = @Content
            ),@ApiResponse(
                    description = "Internal Server Error"
                    ,responseCode = "401"
                    ,content = @Content
            )

            }

    )
    public ResponseEntity<ResponseDelete> deleteById(Long id);



    @Operation(
            summary = "deletes all users from the database.",
            description = "is passed as /All after the controller's base url, after that all the database data is completely deleted, " +
                    "the database remains, but the table data is deleted.",
            tags = {"Users"},
            responses ={
                    @ApiResponse(
                            description = "Success"
                            , responseCode ="200"
                            ,content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE
                            ,schema = @Schema(implementation =ResponseDelete.class))
                    ),@ApiResponse(
                    description = "Unauthorized"
                    ,responseCode = "401"
                    ,content = @Content
            ),@ApiResponse(
                    description = "Internal Server Error"
                    ,responseCode = "401"
                    ,content = @Content
            )
            }

    )
    public ResponseEntity<ResponseDelete> deleteAll();
}