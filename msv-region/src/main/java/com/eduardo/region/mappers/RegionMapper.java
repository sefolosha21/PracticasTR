package com.eduardo.region.mappers;

import org.springframework.stereotype.Component;

import com.eduardo.commonp.dto.RegionRequest;
import com.eduardo.commonp.dto.RegionResponse;
import com.eduardo.commonp.mappers.CommonMapper;
import com.eduardo.region.entities.Region;

@Component
public class RegionMapper extends CommonMapper<RegionRequest, RegionResponse, Region>{
	
	public Region requestToEntity(RegionRequest request) {
		if(request == null) {
			return null;
		}
		Region region = new Region();
		region.setNombre(request.nombre());
		return region;
		
	}
	
	public RegionResponse entityToResponse (Region entity) {
		if(entity == null) {
			return null;
		}
		RegionResponse response = new RegionResponse(
				entity.getId(),
				entity.getNombre()
				);
		return response;
		
	}

}
