package com.codingshuttle.projects.Lovable_clone.Service;

import com.codingshuttle.projects.Lovable_clone.dto.project.FileContentResponse;
import com.codingshuttle.projects.Lovable_clone.dto.project.FileNode;

import java.util.List;

public interface FileService {
    List<FileNode> getFileTree(Long id, Long userId);

    FileContentResponse getFile(Long projectId, String path, Long userId);
}
