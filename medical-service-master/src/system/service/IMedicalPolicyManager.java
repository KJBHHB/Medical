package system.service;

import commons.data.DataPage;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import system.domain.MedicalPolicy;
import system.domain.query.MedicalPolicyQuery;

import java.util.List;

@Validated
public interface IMedicalPolicyManager {
    String ID = "medicalPolicyManager";
    String SERVICE_TYPE = "medical.system.service.type";

    void addOrUpdateMedicalPolicy(MedicalPolicy medicalPolicy);

    MedicalPolicy getMedicalPolicyById(Long policyId);

    boolean isPolicyNameExist(String policyName);

    void deleteMedicalPolicy(Long... policyIds);

    void deleteMedicalPolicyByCityNumber(String cityNumber);

    DataPage<MedicalPolicy> findMedicalPolicy(MedicalPolicyQuery query);

    List<MedicalPolicy> findAllMedicalPolicies();
}