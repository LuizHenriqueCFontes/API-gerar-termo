package com.gerar.termo.termgenerate.mapper;

import org.mapstruct.Mapper;

import com.gerar.termo.termgenerate.dto.GenerateTermRequestDTO;
import com.gerar.termo.termgenerate.dto.TermDocumentDataDTO;

@Mapper(componentModel = "spring")
public interface TermGenerateMapper {
	
	public TermDocumentDataDTO toTermDocumentDataDTO(GenerateTermRequestDTO generateTermRequestDTO);

}
