package system.persistence.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import system.domain.MedicalPolicy;
import system.domain.query.MedicalPolicyQuery;

import java.util.List;

@Mapper
public interface IMedicalPolicyMapper extends BaseMapper<MedicalPolicy> {
    // 重写updateById方法以添加@Param注解
    @Override
    int updateById(@Param("et") MedicalPolicy entity);
    void deleteMedicalPolicy(@Param("policyIds") Long[] policyIds);

    void deleteMedicalPolicyByCityNumber(@Param("cityNumber") String cityNumber);

    List<MedicalPolicy> findMedicalPolicyByQuery(@Param("query") MedicalPolicyQuery query);

    int countMedicalPolicyByQuery(@Param("query") MedicalPolicyQuery query);

    int countPolicyName(@Param("policyName") String policyName, @Param("policyId") Long policyId);


}