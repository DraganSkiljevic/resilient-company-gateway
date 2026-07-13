package com.solution.search_service.search.provider.mapper;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.search.provider.dto.PremiumCompanyResponse;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-08T15:02:30+0200",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class PremiumCompanyMapperImpl implements PremiumCompanyMapper {

    private final DateTimeFormatter dateTimeFormatter_yyyy_MM_dd_0159776256 = DateTimeFormatter.ofPattern( "yyyy-MM-dd" );

    @Override
    public CompanyRecord toCompanyRecord(PremiumCompanyResponse response) {
        if ( response == null ) {
            return null;
        }

        String cin = null;
        String name = null;
        LocalDate registrationDate = null;
        String address = null;
        boolean isActive = false;

        cin = response.getCompanyIdentificationNumber();
        name = response.getCompanyName();
        if ( response.getRegistrationDate() != null ) {
            registrationDate = LocalDate.parse( response.getRegistrationDate(), dateTimeFormatter_yyyy_MM_dd_0159776256 );
        }
        address = response.getCompanyFullAddress();
        if ( response.getIsActive() != null ) {
            isActive = response.getIsActive();
        }

        CompanyRecord companyRecord = new CompanyRecord( cin, name, registrationDate, address, isActive );

        return companyRecord;
    }
}
