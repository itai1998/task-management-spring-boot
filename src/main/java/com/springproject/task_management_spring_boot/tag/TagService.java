package com.springproject.task_management_spring_boot.tag;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public List<TagResponse> getAllTags(){
        return tagRepository.findAll().stream().map(TagResponse::from).toList();
    }

    public TagResponse getTagById(String id){
        return TagResponse.from(findTag(id));
    }

    public Set<Tag> getTagsByIds(Collection<String> ids){
        Set<String> uniqueIds = new LinkedHashSet<>(ids);
        List<Tag> tags = tagRepository.findAllById(uniqueIds);
        if (tags.size() != uniqueIds.size()) {
            Set<String> foundIds = tags.stream().map(Tag::getTagId).collect(Collectors.toSet());
            List<String> missingIds = uniqueIds.stream().filter(id -> !foundIds.contains(id)).toList();
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tags not found: " + missingIds);
        }
        return new HashSet<>(tags);
    }

    public TagResponse insertTag(TagRequest request){
        Tag tag = new Tag(tagRepository.nextTagId(), request.name(), request.color(), request.isCommon());
        return TagResponse.from(tagRepository.save(tag));
    }

    public TagResponse updateTag(String id, TagRequest request){
        Tag tag = findTag(id);
        tag.setName(request.name());
        tag.setColor(request.color());
        tag.setIsCommon(request.isCommon());
        return TagResponse.from(tagRepository.save(tag));
    }

    public void deleteTag(String id){
        tagRepository.delete(findTag(id));
    }

    private Tag findTag(String id){
        return tagRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tag " + id + " not found"));
    }

}
