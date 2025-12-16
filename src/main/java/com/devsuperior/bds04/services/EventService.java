package com.devsuperior.bds04.services;

import com.devsuperior.bds04.dto.EventDTO;
import com.devsuperior.bds04.entities.Event;
import com.devsuperior.bds04.repositories.CityRepository;
import com.devsuperior.bds04.repositories.EventRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final CityRepository cityRepository;
    public EventService(EventRepository eventRepository, CityRepository cityRepository){
        this.eventRepository = eventRepository;
        this.cityRepository =cityRepository;
    }

    public EventDTO insert(EventDTO dto){
        Event event = new Event();

        event.setName(dto.getName());
        event.setDate(dto.getDate());
        event.setCity(cityRepository.getReferenceById(dto.getCityId()));
        event.setUrl(dto.getUrl());

        eventRepository.save(event);
        return new EventDTO(event);
    }

    public Page<EventDTO> findAllPaged(Pageable pageable){
        Page<Event> result = eventRepository.findAll(pageable);

        return result.map(EventDTO::new);
    }
}
