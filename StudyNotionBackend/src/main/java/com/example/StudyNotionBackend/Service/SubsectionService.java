package com.example.StudyNotionBackend.Service;

import com.example.StudyNotionBackend.DTOS.CreateSubsectionReq;
import com.example.StudyNotionBackend.DTOS.UpdateSubsectionReq;
import com.example.StudyNotionBackend.Exception.SectionNotFoundException;
import com.example.StudyNotionBackend.Exception.SubsectionNotFoundException;
import com.example.StudyNotionBackend.Models.Section;
import com.example.StudyNotionBackend.Models.Subsection;
import com.example.StudyNotionBackend.Repository.SectionRepo;
import com.example.StudyNotionBackend.Repository.SubsectionRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class SubsectionService {
    @Autowired
    CloudinaryService cs;
    @Autowired
    SectionRepo sr;
    @Autowired
    SubsectionRepo repo;

    public void createSubsection( CreateSubsectionReq req) throws IOException {
        Section section = sr.findById(req.getSectionId()).orElseThrow(()->new SectionNotFoundException("Section Not Found"));
        Subsection subsection = new Subsection();
        String thumbnailUrl = cs.uploadFile(req.getThumbnail());
        String videoUrl = cs.uploadFile(req.getVideo());
        subsection.setTitle(req.getTitle());
        subsection.setDescription(req.getDescription());
        subsection.setThumbnail(thumbnailUrl);
        subsection.setSection(section);
        subsection.setUrl(videoUrl);

        repo.save(subsection);
    }

    public void updateSubsection(int id, UpdateSubsectionReq req) throws IOException {


        Subsection subsection = repo.findById(id).orElseThrow(()->new SubsectionNotFoundException("Subsection not found"));

        if(req.getTitle()!=null && !req.getTitle().isEmpty()){
            subsection.setTitle(req.getTitle());
        }
        if(req.getDescription()!=null && !req.getDescription().isEmpty()){
            subsection.setDescription(req.getDescription());
        }
        if(req.getThumbnail()!=null && !req.getThumbnail().isEmpty()){
            String thumbnailUrl = cs.uploadFile(req.getThumbnail());
            subsection.setThumbnail(thumbnailUrl);
        }
        if(req.getSectionId()!=null ){
            Section section = sr.findById(req.getSectionId()).orElseThrow(()-> new SectionNotFoundException("Section Not found"));
            subsection.setSection(section);
        }
        if(req.getVideo()!=null && !req.getVideo().isEmpty()){
            String videoUrl = cs.uploadFile(req.getVideo());
            subsection.setUrl(videoUrl);
        }

        repo.save(subsection);
    }


    public void deleteSubsection(int id) {
        Subsection subsection = repo.findById(id).orElseThrow(()->new SubsectionNotFoundException("Subsection Not found"));
        repo.delete(subsection);
    }
}
