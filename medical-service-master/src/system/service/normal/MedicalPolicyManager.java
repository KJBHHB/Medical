package system.service.normal;

import commons.data.DataPage;
import lombok.extern.apachecommons.CommonsLog;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import system.domain.MedicalPolicy;
import system.domain.query.MedicalPolicyQuery;
import system.event.MedicalPolicyDeleteEvent;
import system.persistence.IMedicalPolicyPersistence;
import system.service.IMedicalPolicyManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service(IMedicalPolicyManager.ID)
@ConditionalOnProperty(name = IMedicalPolicyManager.SERVICE_TYPE, havingValue = "normal")
@Transactional(readOnly = true)
@CacheConfig(cacheNames = {IMedicalPolicyManager.ID})
@CommonsLog
public class MedicalPolicyManager implements IMedicalPolicyManager {

    @Autowired
    private IMedicalPolicyPersistence medicalPolicyPersistence;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Override
    public List<MedicalPolicy> findAllMedicalPolicies() {
        return medicalPolicyPersistence.findAllMedicalPolicies();
    }

    //    @Override
//    @Transactional(rollbackFor = Exception.class)
//    @CacheEvict(allEntries = true)
//    public void addOrUpdateMedicalPolicy(MedicalPolicy medicalPolicy) {
//        Assert.notNull(medicalPolicy, "医保政策对象不能为空");
//        Assert.hasText(medicalPolicy.getTitle(), "政策标题不能为空");
//
//        String cityNumber = medicalPolicy.getCityNumber();
//        Assert.hasText(cityNumber, "城市编号不能为空");
//
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        String now = sdf.format(new Date());
//
//        if (medicalPolicy.getId() == null) {
//            if (isPolicyNameExist(medicalPolicy.getTitle())) {
//                throw new IllegalArgumentException("政策标题" + medicalPolicy.getTitle() + "已存在");
//            }
//            medicalPolicy.setCreateTime(now);
//        } else {
//            MedicalPolicy existing = getMedicalPolicyById(medicalPolicy.getId());
//            Assert.notNull(existing, "医保政策不存在");
//            if (!existing.getTitle().equals(medicalPolicy.getTitle()) &&
//                    isPolicyNameExist(medicalPolicy.getTitle())) {
//                throw new IllegalArgumentException("政策标题" + medicalPolicy.getTitle() + "已存在");
//            }
//        }
//        medicalPolicy.setUpdateTime(now);
//        medicalPolicyPersistence.saveMedicalPolicy(medicalPolicy);
//    }
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(allEntries = true)
    public void addOrUpdateMedicalPolicy(MedicalPolicy medicalPolicy) {
        Assert.notNull(medicalPolicy, "医保政策不能为空");
        Assert.hasText(medicalPolicy.getCityNumber(), "城市编号不能为空");
        Assert.hasText(medicalPolicy.getTitle(), "政策标题不能为空");
        Assert.hasText(medicalPolicy.getMessage(), "政策简介不能为空");

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String now = sdf.format(new Date());

        if (medicalPolicy.getId() == null) {
            // 新增操作
            if (isPolicyNameExist(medicalPolicy.getTitle())) {
                throw new IllegalArgumentException("政策标题" + medicalPolicy.getTitle() + "已存在");
            }
            medicalPolicy.setCreateTime(now);
            medicalPolicy.setUpdateTime(now);
            medicalPolicyPersistence.saveMedicalPolicy(medicalPolicy);
        } else {
            // 更新操作
            MedicalPolicy existing = getMedicalPolicyById(medicalPolicy.getId());
            Assert.notNull(existing, "医保政策不存在");

            // 检查标题是否重复（排除自己）
            if (!existing.getTitle().equals(medicalPolicy.getTitle()) &&
                    isPolicyNameExist(medicalPolicy.getTitle())) {
                throw new IllegalArgumentException("政策标题" + medicalPolicy.getTitle() + "已存在");
            }

            // 更新字段
            existing.setCityNumber(medicalPolicy.getCityNumber());
            existing.setTitle(medicalPolicy.getTitle());
            existing.setMessage(medicalPolicy.getMessage());
            existing.setUpdateTime(now);

            medicalPolicyPersistence.saveMedicalPolicy(existing);
        }
    }

    @Override
    @Cacheable
    public MedicalPolicy getMedicalPolicyById(Long policyId) {
        Assert.notNull(policyId, "医保政策ID不能为空");
        return medicalPolicyPersistence.getMedicalPolicyById(policyId);
    }

    @Override
    public boolean isPolicyNameExist(String policyName) {
        Assert.hasText(policyName, "政策标题不能为空");
        return medicalPolicyPersistence.isPolicyNameExist(policyName);
    }

    /*  改造点：不再直接调用 cityManager，改为发事件 */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(allEntries = true)
    public void deleteMedicalPolicy(Long... policyIds) {
        Assert.notEmpty(policyIds, "医保政策ID不能为空");

        for (Long policyId : policyIds) {
            MedicalPolicy policy = getMedicalPolicyById(policyId);
            Assert.notNull(policy, "医保政策不存在: " + policyId);
            // 发布事件，由 CityManager 监听并删除城市
            eventPublisher.publishEvent(new MedicalPolicyDeleteEvent(policy));
        }
        medicalPolicyPersistence.deleteMedicalPolicy(policyIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @CacheEvict(allEntries = true)
    public void deleteMedicalPolicyByCityNumber(String cityNumer) {
        Assert.hasText(cityNumer, "城市编号不能为空");
        medicalPolicyPersistence.deleteMedicalPolicyByCityNumber(cityNumer);
    }

    @Override
    public DataPage<MedicalPolicy> findMedicalPolicy(MedicalPolicyQuery query) {
        return medicalPolicyPersistence.findMedicalPolicy(query);
    }
}