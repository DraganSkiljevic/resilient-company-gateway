package com.solution.search_service.verification.service;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.common.domain.SearchOutcome;
import com.solution.search_service.verification.controller.dto.VerificationResponseDTO;
import com.solution.search_service.verification.domain.VerificationRecord;
import java.time.format.DateTimeFormatter;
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
public class VerificationMapperImpl extends VerificationMapper {

    @Override
    VerificationResponseDTO toResponseDTO(VerificationRecord record, SearchOutcome outcome) {
        if ( record == null && outcome == null ) {
            return null;
        }

        VerificationResponseDTO.VerificationResponseDTOBuilder verificationResponseDTO = VerificationResponseDTO.builder();

        if ( record != null ) {
            verificationResponseDTO.verificationId( record.getVerificationId() );
            verificationResponseDTO.queryText( record.getQueryText() );
            verificationResponseDTO.timestamp( record.getTimestamp() );
        }
        if ( outcome != null ) {
            verificationResponseDTO.source( outcome.source() );
            verificationResponseDTO.result( toResult( outcome ) );
        }

        return verificationResponseDTO.build();
    }

    @Override
    VerificationResponseDTO.Result toResult(SearchOutcome outcome) {
        if ( outcome == null ) {
            return null;
        }

        VerificationResponseDTO.Result.ResultBuilder result = VerificationResponseDTO.Result.builder();

        result.status( outcome.status() );

        result.firstResult( toCompanyResult(extractFirstResult(outcome.results())) );
        result.otherResults( mapCompanyResults(extractOtherResults(outcome.results())) );

        return result.build();
    }

    @Override
    VerificationResponseDTO.CompanyResult toCompanyResult(CompanyRecord companyRecord) {
        if ( companyRecord == null ) {
            return null;
        }

        VerificationResponseDTO.CompanyResult.CompanyResultBuilder companyResult = VerificationResponseDTO.CompanyResult.builder();

        if ( companyRecord.registrationDate() != null ) {
            companyResult.registrationDate( DateTimeFormatter.ISO_LOCAL_DATE.format( companyRecord.registrationDate() ) );
        }
        companyResult.cin( companyRecord.cin() );
        companyResult.name( companyRecord.name() );
        companyResult.address( companyRecord.address() );

        return companyResult.build();
    }

    @Override
    List<VerificationResponseDTO.CompanyResult> mapCompanyResults(List<CompanyRecord> records) {
        if ( records == null ) {
            return null;
        }

        List<VerificationResponseDTO.CompanyResult> list = new ArrayList<VerificationResponseDTO.CompanyResult>( records.size() );
        for ( CompanyRecord companyRecord : records ) {
            list.add( toCompanyResult( companyRecord ) );
        }

        return list;
    }
}
