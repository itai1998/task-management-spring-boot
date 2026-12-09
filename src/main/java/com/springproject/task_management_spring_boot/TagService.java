package com.springproject.task_management_spring_boot;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<Tag> getAllTags(){
        return tagRepository.findAll();
    }

    public Tag insertTag(Tag tag){
        tag.setTag_id(tagRepository.nextTagId());
        return tagRepository.save(tag);
    }

}

