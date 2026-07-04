package system.persistence.mybatis;

import commons.data.DataPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import system.domain.MedicalPolicy;
import system.domain.query.MedicalPolicyQuery;
import system.persistence.IMedicalPolicyPersistence;
import system.persistence.mybatis.mapper.IMedicalPolicyMapper;

import java.util.List;

@Repository
public class MedicalPolicyPersistenceForMybatis implements IMedicalPolicyPersistence {

    @Autowired
    private IMedicalPolicyMapper medicalPolicyMapper;

    //    @Override
//    public void saveMedicalPolicy(MedicalPolicy medicalPolicy) {
//        if (medicalPolicy.getId() == null) {
//            medicalPolicyMapper.insert(medicalPolicy);
//        } else {
//            // 使用@Param注解明确指定参数名
//            medicalPolicyMapper.updateById(medicalPolicy);
//        }
//    }
    @Override
    public void saveMedicalPolicy(MedicalPolicy medicalPolicy) {
        if (medicalPolicy.getId() == null) {
            // 新增操作
            medicalPolicyMapper.insert(medicalPolicy);
        } else {
            // 更新操作
            medicalPolicyMapper.updateById(medicalPolicy);
        }
    }


    @Override
    public MedicalPolicy getMedicalPolicyById(String policyId) {
        try {
            Long id = Long.parseLong(policyId);
            return medicalPolicyMapper.selectById(id);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // 新增方法以支持Long类型的ID查询，与IMedicalPolicyManager接口匹配
    public MedicalPolicy getMedicalPolicyById(Long policyId) {
        if (policyId == null) {
            return null;
        }
        return medicalPolicyMapper.selectById(policyId);
    }

    @Override
    public boolean isPolicyNameExist(String policyName) {
        return medicalPolicyMapper.countPolicyName(policyName, null) > 0;
    }

    @Override
    public void deleteMedicalPolicy(Long... policyIds) {
        medicalPolicyMapper.deleteMedicalPolicy(policyIds);
    }

    @Override
    public void deleteMedicalPolicyByCityNumber(String cityNumber) {
        medicalPolicyMapper.deleteMedicalPolicyByCityNumber(cityNumber);
    }

    @Override
    public DataPage<MedicalPolicy> findMedicalPolicy(MedicalPolicyQuery query) {
        // 计算分页偏移量
        if (query.getPageNumber() < 1) {
            query.setPageNumber(1);
        }
        if (query.getPageSize() < 1) {
            query.setPageSize(10);
        }
        // 计算并设置偏移量: (页码-1)*每页大小
        query.setOffset((query.getPageNumber() - 1) * query.getPageSize());

        // 查询总数
        int totalCount = medicalPolicyMapper.countMedicalPolicyByQuery(query);

        // 查询数据
        List<MedicalPolicy> medicalPolicies = medicalPolicyMapper.findMedicalPolicyByQuery(query);

        return DataPage.createDataPage(medicalPolicies, query.getPageNumber(), query.getPageSize(), totalCount);
    }

    @Override
    public List<MedicalPolicy> findAllMedicalPolicies() {
        return medicalPolicyMapper.selectList(null);
    }
}