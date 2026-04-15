package com.github.dev.emanuelpereira.quarkussocial.rest;

import com.github.dev.emanuelpereira.quarkussocial.domain.model.Post;
import com.github.dev.emanuelpereira.quarkussocial.domain.model.User;
import com.github.dev.emanuelpereira.quarkussocial.domain.repository.PostRepository;
import com.github.dev.emanuelpereira.quarkussocial.domain.repository.UserRepository;
import com.github.dev.emanuelpereira.quarkussocial.rest.dto.CreatePostRequest;
import com.github.dev.emanuelpereira.quarkussocial.rest.dto.PostResponse;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.panache.common.Sort;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.stream.Collectors;

@Path("/users/{userId}/posts")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PostResource {

    @Inject
    UserRepository userRepository;

    @Inject
    PostRepository repository;

    @POST
    @Transactional
    public Response savePost(@PathParam("userId") Long userId, CreatePostRequest createPostRequest ) {
        User user = userRepository.findById(userId);
        if(user == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        Post post = new Post();
        post.setText(createPostRequest.getText());
        post.setUser(user);

        repository.persist(post);

        return Response.status(Response.Status.CREATED).build();
    }

    @GET
    public Response listPosts( @PathParam("userId") Long userId ) {
        User user = userRepository.findById(userId);
        if(user == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        var posts = repository.find("user", Sort.by("dateTime", Sort.Direction.Descending), user).list();

        posts.stream()
                .map(PostResponse::fromEntity).collect(Collectors.toList());

        return Response.ok(posts).build();
    }



}
