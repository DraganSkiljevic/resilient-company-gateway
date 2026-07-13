package com.solution.search_service.search.controller.mapper;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.common.domain.SearchOutcome;
import com.solution.search_service.search.controller.dto.SearchResponseDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-08T15:02:30+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class SearchOutcomeMapperImpl implements SearchOutcomeMapper {

    @Override
    public SearchResponseDTO.Result toResult(SearchOutcome outcome) {
        if ( outcome == null ) {
            return null;
        }

        SearchResponseDTO.Result.ResultBuilder result = SearchResponseDTO.Result.builder();

        result.firstResult( toCompanyResult( extractFirstResult( outcome.results() ) ) );
        result.otherResults( toCompanyResults( extractOtherResults( outcome.results() ) ) );
        result.status( outcome.status() );

        return result.build();
    }

    @Override
    public SearchResponseDTO.CompanyResult toCompanyResult(CompanyRecord record) {
        if ( record == null ) {
            return null;
        }

        SearchResponseDTO.CompanyResult.CompanyResultBuilder companyResult = SearchResponseDTO.CompanyResult.builder();

        companyResult.registrationDate( localDateToString( record.registrationDate() ) );
        companyResult.cin( record.cin() );
        companyResult.name( record.name() );
        companyResult.address( record.address() );

        return companyResult.build();
    }

    @Override
    public List<SearchResponseDTO.CompanyResult> toCompanyResults(List<CompanyRecord> records) {
        if ( records == null ) {
            return null;
        }

        List<SearchResponseDTO.CompanyResult> list = new ArrayList<SearchResponseDTO.CompanyResult>( records.size() );
        for ( CompanyRecord companyRecord : records ) {
            list.add( toCompanyResult( companyRecord ) );
        }

        return list;
    }
}
