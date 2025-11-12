package com.ms.serviceImpl;

import com.ms.config.FileStorageConfig;
import com.ms.constant.Message;
import com.ms.dto.requestDto.DepartmentRequest;
import com.ms.dto.responseDto.DepartmentImageResponse;
import com.ms.dto.responseDto.DepartmentResponse;
import com.ms.entity.Department;
import com.ms.enums.DepartmentName;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.DepartmentRepository;
import com.ms.service.DepartmentService;
import com.ms.transformer.DepartmentTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService
{
    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private FileStorageConfig fileStorageConfig;

    @Override
    public DepartmentResponse add(DepartmentRequest request)
    {
        request.validate();
        DepartmentName departmentName = DepartmentName.fromString(request.getName());

        if (departmentRepository.existsByName(departmentName.getDisplayName()))
            throw  AlreadyPresentException.getExceptionWithDesc(Message.DEPARTMENT);

        Department department = DepartmentTransformer.departmentRequestToDepartment(request);
        departmentRepository.save(department);

        return DepartmentTransformer.departmentToDepartmentResponse(department);
    }

    @Override
    public List<DepartmentResponse> findAll()
    {
        List<Department> departments = departmentRepository.findAll();
        if (departments.isEmpty())
            throw NotFoundException.getExceptionWithDesc(Message.DEPARTMENT);

        List<DepartmentResponse> responses = departments.stream()
                                    .map(DepartmentTransformer::departmentToDepartmentResponse)
                                    .toList();
        return responses;
    }

    @Override
    public DepartmentResponse findById(String id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DEPARTMENT));
        return DepartmentTransformer.departmentToDepartmentResponse(department);
    }

    @Override
    public DepartmentResponse update(String id, DepartmentRequest request)
    {
        Department existingDepartment = departmentRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DEPARTMENT));

        request.validate();
        DepartmentName departmentName = DepartmentName.fromString(request.getName());

        Optional<Department> optionalDepartment = departmentRepository.findByName(departmentName.getDisplayName());
        if (optionalDepartment.isPresent() && !optionalDepartment.get().getId().equals(id))
            throw AlreadyPresentException.getExceptionWithDesc(Message.DEPARTMENT);


        existingDepartment.setName(request.getName());
        existingDepartment.setDescription(request.getDescription());
       // existingDepartment.setImage(request.getImage());

        departmentRepository.save(existingDepartment);
        return DepartmentTransformer.departmentToDepartmentResponse(existingDepartment);
    }

    @Override
    public DepartmentResponse deptActiveInactive(String id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DEPARTMENT));

        department.setIsActive(department.getIsActive()?Message.FALSE:Message.TRUE);
        departmentRepository.save(department);
        return DepartmentTransformer.departmentToDepartmentResponse(department);
    }

    @Override
    public String delete(String id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DEPARTMENT));

        departmentRepository.delete(department);
        return Message.DEPARTMENT+Message.TAB+Message.DELETED+Message.TAB+Message.SUCCESSFULLY+Message.DOT;
    }

    @Override
    public Department getById(String id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DEPARTMENT));
        return department;
    }

    @Override
    public Department saveDepartment(DepartmentRequest request, MultipartFile imageFile) {
       if (imageFile.isEmpty() && imageFile == null)
           throw NotFoundException.getExceptionWithDesc(Message.IMAGE);

        // Ensure directory exists
        File dir = new File(fileStorageConfig.getUploadDir());

        if (!dir.exists())
            dir.mkdirs();

        Department department = DepartmentTransformer.departmentRequestToDepartment(request);
        String baseName = department.getName().replaceAll("\\s+", "_");
        String timestamp = String.valueOf(System.currentTimeMillis());
        String fileName = baseName + "_" + timestamp;

        Path filePath = Paths.get(fileStorageConfig.getUploadDir(), new StringBuilder(fileName).append(fileStorageConfig.getImageExtension()).toString());

        // Save file to filesystem
        try {
            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException ex) {
            throw new RuntimeException("File Format is not supported");
        } catch (Exception ex) {
            throw new RuntimeException("Something went wrong while parsing file");
        }

        // Store relative path in DB
        department.setImagePath(fileName);

        return departmentRepository.save(department);
         //DepartmentTransformer.departmentToDepartmentResponse(department);
    }

    @Override
    public DepartmentImageResponse fetchImage(String id)
    {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.DEPARTMENT));

        String imagePath = new StringBuilder(fileStorageConfig.getUploadDir()).append("/").append(department.getImagePath()).append(fileStorageConfig.getImageExtension()).toString();

        Path path = Paths.get(imagePath);

        byte[] fileBytes = null;
        try {
            fileBytes = Files.readAllBytes(path);
        }
        catch (IOException ex) {
            throw new RuntimeException("File Format is not supported");
        }
        catch (Exception ex) {
            throw new RuntimeException("Something went wrong while parsing file");
        }

        DepartmentImageResponse response = DepartmentImageResponse.builder()
                .name(department.getName())
                .description(department.getDescription())
                .fileName(imagePath)
                .build();
        return response;
    }

    @Override
    public Resource loadImageByDepartmentId(String id)
    {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc("Department not found"));

        // Construct full file path
        String imagePath = fileStorageConfig.getUploadDir() + "/"
                + department.getImagePath()
                + fileStorageConfig.getImageExtension();

        try
        {
            Path path = Paths.get(imagePath).normalize();
            Resource resource = new UrlResource(path.toUri());

            if (resource.exists())
            {
                return resource;
            }
            else
            {
                throw new RuntimeException("File not found: " + imagePath);
            }
        }
        catch (MalformedURLException e)
        {
            throw new RuntimeException("Invalid file path: " + imagePath, e);
        }
    }

}
