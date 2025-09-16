package com.Dhanraj.joblisting.repository;

import java.util.List;
import com.Dhanraj.joblisting.model.Post;

public interface SearchRepository {
    List<Post> findByText(String text);
}
