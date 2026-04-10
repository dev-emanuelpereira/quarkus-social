package com.github.dev.emanuelpereira.quarkussocial.rest;

import com.github.dev.emanuelpereira.quarkussocial.domain.model.User;
import com.github.dev.emanuelpereira.quarkussocial.domain.repository.UserRepository;
import com.github.dev.emanuelpereira.quarkussocial.rest.dto.CreateUserRequest;
import com.github.dev.emanuelpereira.quarkussocial.rest.dto.ResponseError;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Set;

@Path("/users")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    private UserRepository repository;
    private Validator validator;

    @Inject
    public UserResource(UserRepository userRepository, Validator validator) {
        this.repository = userRepository;
        this.validator = validator;
    }

    @POST
    @Transactional
    public Response createUser( CreateUserRequest userRequest ){
        Set<ConstraintViolation<CreateUserRequest>> validate = validator.validate(userRequest);
        if(!validate.isEmpty()){

            return ResponseError.createFromValidation(validate).withStatusCode(ResponseError.UNPROCESSABLE_ENTITY_STATUS);
        }

        User user = new User();
        user.setName(userRequest.getName());
        user.setAge(userRequest.getAge());

        repository.persist(user);

        return Response.ok(userRequest).build();
    }

    @GET
    public Response listAllUsers() {
        PanacheQuery<User> allUsers = repository.findAll();
        return Response.ok(allUsers).build();
    }

    @DELETE
    @Path("{id}")
    @Transactional
    public Response deleteUser(@PathParam("id") Long id, CreateUserRequest userRequest) {
        User user = repository.findById(id);
        if (user != null) {
            repository.delete(user);
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @PUT
    @Path("{id}")
    @Transactional
    public Response updateUser(@PathParam("id") Long id, CreateUserRequest userRequest) {
        User user = repository.findById(id);
        if (user != null) {
            user.setAge(userRequest.getAge());
            user.setName(userRequest.getName());
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}
