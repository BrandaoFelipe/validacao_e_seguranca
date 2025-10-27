package com.devsuperior.bds04.services;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.bds04.dto.EventDTO;
import com.devsuperior.bds04.entities.City;
import com.devsuperior.bds04.entities.Event;
import com.devsuperior.bds04.repositories.EventRepository;

@Service
public class EventService {

    @Autowired
    private CityService cityService;

    @Autowired
    private EventRepository repository;

    @Transactional(readOnly = true)
    public Page<EventDTO> findAll(Pageable pageable){ //there's any kind of validation it can be done here?

        Page<Event> entity = repository.findAll(pageable);
        Page<EventDTO> pageDto = entity.map(x -> new EventDTO(x));

        return pageDto;
    }

    @Transactional
    public EventDTO insert (EventDTO dto){ //Which kind of validation I can use here?

        Event entity = new Event();

        entity.setName(dto.getName());
        entity.setDate(dto.getDate());
        entity.setUrl(dto.getUrl());
        entity.setCity(getCity(dto));

        entity = repository.save(entity);

        EventDTO response = new EventDTO();

        response.setId(entity.getId());
        response.setName(entity.getName());
        response.setDate(entity.getDate());
        response.setUrl(entity.getUrl());
        response.setCityId(entity.getCity().getId());
        
        return response;
        
    }

    private City getCity(EventDTO dto){

        City entity = cityService.findById(dto.getCityId());

        return entity;

    }


}
