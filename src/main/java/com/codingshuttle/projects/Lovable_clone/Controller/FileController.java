package com.codingshuttle.projects.Lovable_clone.Controller;

import com.codingshuttle.projects.Lovable_clone.Service.FileService;
import com.codingshuttle.projects.Lovable_clone.dto.project.FileContentResponse;
import com.codingshuttle.projects.Lovable_clone.dto.project.FileNode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/api/projects/{projectId}/files")
@RequiredArgsConstructor
@RestController
public class FileController {

    private final FileService fileService;

    @GetMapping
    public ResponseEntity<List<FileNode>> getFileTree(@PathVariable Long projectId){
        Long userId=1L;
        return ResponseEntity.ok((fileService.getFileTree(projectId,userId)));
    }

    @GetMapping("/*{path}")
    public ResponseEntity<FileContentResponse> getFile(@PathVariable Long projectId, @PathVariable String path){
        Long userId=1L;
        return ResponseEntity.ok(fileService.getFile(projectId,path,userId));
    }



}
