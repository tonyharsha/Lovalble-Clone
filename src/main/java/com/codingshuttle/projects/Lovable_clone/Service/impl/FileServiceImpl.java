package com.codingshuttle.projects.Lovable_clone.Service.impl;

import com.codingshuttle.projects.Lovable_clone.Service.FileService;
import com.codingshuttle.projects.Lovable_clone.dto.project.FileContentResponse;
import com.codingshuttle.projects.Lovable_clone.dto.project.FileNode;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FileServiceImpl implements FileService {
    @Override
    public List<FileNode> getFileTree(Long id, Long userId) {
        return List.of();
    }

    @Override
    public FileContentResponse getFile(Long projectId, String path, Long userId) {
        return null;
    }
}
