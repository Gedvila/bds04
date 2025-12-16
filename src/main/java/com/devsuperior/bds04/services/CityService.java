package com.devsuperior.bds04.services;

import com.devsuperior.bds04.dto.CityDTO;
import com.devsuperior.bds04.entities.City;
import com.devsuperior.bds04.repositories.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityService {

    private final CityRepository cityRepository;
    public CityService(CityRepository cityRepository){
        this.cityRepository = cityRepository;
    }

    public CityDTO insert(CityDTO dto){
        City city = new City();
        city.setName(dto.getName());
        cityRepository.save(city);

        return new CityDTO(city);
    }

    public List<CityDTO> findAll(){
        List<City> result = cityRepository.findAll();

        return  result.stream().map(CityDTO::new). toList();
    }
}
