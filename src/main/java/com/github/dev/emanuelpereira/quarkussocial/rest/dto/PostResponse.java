package com.github.dev.emanuelpereira.quarkussocial.rest.dto;

import com.github.dev.emanuelpereira.quarkussocial.domain.model.Post;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostResponse {
    private String text;
    private LocalDateTime dateTime;

    public static PostResponse fromEntity(Post post) {
        PostResponse response = new PostResponse();

        response.setText(post.getText());
        response.getDateTime();

        return response;
    }
}
