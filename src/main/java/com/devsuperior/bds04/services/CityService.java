package com.devsuperior.bds04.services;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.bds04.dto.CityDTO;
import com.devsuperior.bds04.entities.City;
import com.devsuperior.bds04.repositories.CityRepository;

@Service
public class CityService {

    @Autowired
    private CityRepository repository;

    @Transactional(readOnly = true)
    public Page<CityDTO> findAll(Pageable pageable){ //there's any kind of validation it can be done here?

        Page<City> entity = repository.findAll(pageable);
        Page<CityDTO> pageDto = entity.map(x -> new CityDTO(x));

        return pageDto;
    }

    @Transactional
    public CityDTO insert (CityDTO dto){ //Which kind of validation I can use here?

        City entity = new City();

        entity.setName(dto.getName());

        entity = repository.save(entity);

        CityDTO response = new CityDTO();

        response.setId(entity.getId());
        response.setName(entity.getName());
        
        return response;
        
    }

    @Transactional(readOnly = true)
    public City findById(Long id){

        City entity = repository.getReferenceById(id);

        return entity;
    }
}
