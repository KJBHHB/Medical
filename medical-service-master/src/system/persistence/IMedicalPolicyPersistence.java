package system.persistence;

import commons.data.DataPage;
import system.domain.MedicalPolicy;
import system.domain.query.MedicalPolicyQuery;

import java.util.List;

public interface IMedicalPolicyPersistence {
    void saveMedicalPolicy(MedicalPolicy medicalPolicy);

    MedicalPolicy getMedicalPolicyById(String policyId);

    MedicalPolicy getMedicalPolicyById(Long policyId);

    boolean isPolicyNameExist(String policyName);

    void deleteMedicalPolicy(Long... policyIds);

    void deleteMedicalPolicyByCityNumber(String cityNumber);

    DataPage<MedicalPolicy> findMedicalPolicy(MedicalPolicyQuery query);

    List<MedicalPolicy> findAllMedicalPolicies();
}