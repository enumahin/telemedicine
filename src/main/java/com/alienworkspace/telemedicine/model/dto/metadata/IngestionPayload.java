package com.alienworkspace.telemedicine.model.dto.metadata;


import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents the payload used for ingestion operations, containing contextual and hierarchical information.
 *
 * <p>
 * This class encapsulates details such as identifiers for the country, state, county, city, community,
 * and facility. Additionally, it includes properties for a unique facility identifier (UUID) and
 * facility code to support detailed resource identification.
 *
 * <p>
 * Features:
 * - Provides getter and setter methods for accessing and modifying properties.
 * - Contains overridden `equals` and `hashCode` methods to ensure proper comparison and hashing
 *   of instances based on their attributes.
 *
 * <p>
 * Attributes:
 * - countryId: Identifier for the country.
 * - stateId: Identifier for the state.
 * - countyId: Identifier for the county.
 * - cityId: Identifier for the city.
 * - communityId: Identifier for the community.
 * - facilityId: Identifier for the facility.
 * - facilityUUID: Unique identifier (UUID) for the facility.
 * - facilityCode: Code assigned to the facility.
 */
@Schema(description = "Ingestion Payload")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class IngestionPayload {

    private Integer countryId;
    private Integer stateId;
    private Integer countyId;
    private Integer cityId;
    private Integer communityId;
    private Integer facilityId;
    private String facilityUUID;
    private String facilityCode;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IngestionPayload that = (IngestionPayload) o;
        return Objects.equals(getCountryId(), that.getCountryId()) && Objects.equals(getStateId(), that.getStateId())
                && Objects.equals(getCountyId(), that.getCountyId()) && Objects.equals(getCityId(), that.getCityId())
                && Objects.equals(getCommunityId(), that.getCommunityId())
                && Objects.equals(getFacilityId(), that.getFacilityId())
                && Objects.equals(getFacilityUUID(), that.getFacilityUUID())
                && Objects.equals(getFacilityCode(), that.getFacilityCode());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCountryId(), getStateId(), getCountyId(), getCityId(), getCommunityId(), getFacilityId(),
                getFacilityUUID(), getFacilityCode());
    }
}