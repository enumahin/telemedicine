package com.alienworkspace.telemedicine.model.dto.metadata;

import com.alienworkspace.telemedicine.model.dto.patient.PatientDto;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents an asynchronous ingestion payload that extends the base functionality of {@link IngestionPayload}.
 * This class introduces the inclusion of a patient detail object while preserving the properties
 * and behavior of the parent class.
 *
 * <p>
 * The class allows for easier data transfer of ingestion-related information combined with patient data.
 * It provides getter and setter methods for all its attributes, facilitating its use in different scenarios.
 *
 * <p>
 * Features overridden methods for {@code equals} and {@code hashCode} to ensure accurate comparisons
 * and hash code generation, based on its properties including those inherited from {@link IngestionPayload}.
 */
@Schema(description = "Async Ingestion Payload")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AsyncIngestionPayload extends IngestionPayload {

    private PatientDto patient;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AsyncIngestionPayload that = (AsyncIngestionPayload) o;
        return Objects.equals(patient, that.patient) && Objects.equals(getCountryId(), that.getCountryId())
                && Objects.equals(getStateId(), that.getStateId())
                && Objects.equals(getCountyId(), that.getCountyId()) && Objects.equals(getCityId(), that.getCityId())
                && Objects.equals(getCommunityId(), that.getCommunityId())
                && Objects.equals(getFacilityId(), that.getFacilityId())
                && Objects.equals(getFacilityUUID(), that.getFacilityUUID())
                && Objects.equals(getFacilityCode(), that.getFacilityCode());
    }

    @Override
    public int hashCode() {
        return Objects.hash(patient, getCountryId(), getStateId(), getCountyId(), getCityId(), getCommunityId(),
                getFacilityId(), getFacilityUUID(), getFacilityCode());
    }
}