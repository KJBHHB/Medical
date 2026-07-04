package system.rest;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import commons.data.DataPage;
import commons.mvc.WebResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.MessageSource;
import org.springframework.context.MessageSourceAware;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.*;
import system.domain.City;
import system.domain.MedicalPolicy;
import system.domain.query.MedicalPolicyQuery;
import system.service.ICityManager;
import system.service.IMedicalPolicyManager;

import java.util.List;
import java.util.Locale;

@RestController
@Scope(BeanDefinition.SCOPE_PROTOTYPE)
@RequestMapping("/system")
@Tag(name = "医保政策管理", description = "医保政策管理API")
public class MedicalPolicyController implements MessageSourceAware {
    @Autowired
    @Qualifier(IMedicalPolicyManager.ID)
    private IMedicalPolicyManager medicalPolicyManager;
    private MessageSource messageSource;
    @Autowired
    @Qualifier(ICityManager.ID)
    private ICityManager cityManager;
    @Override
    public void setMessageSource(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @Operation(summary = "添加医保政策")
    @PostMapping("/addMedicalPolicy")
    public WebResult<Object> addMedicalPolicy(@RequestBody MedicalPolicy medicalPolicy) {
        // 确保ID为null，以添加新记录
        medicalPolicy.setId(null);

        String cityNumber = medicalPolicy.getCityNumber();
        if (cityNumber == null || cityNumber.trim().isEmpty()) {
            return WebResult.createFailureWebResult("城市编号不能为空");
        }

        //  判断城市是否存在，不存在则添加
        if (!cityManager.isCityNumberExist(cityNumber)) {
            // 创建新城市
            City newCity = new City();
            newCity.setCityNumber(cityNumber);
            newCity.setCityName("未知城市"); // 可从前端传过来
            newCity.setProvince("未知省份"); // 可从前端传过来
            cityManager.addOrUpdateCity(newCity);
        }

        // 保存医保政策
        this.medicalPolicyManager.addOrUpdateMedicalPolicy(medicalPolicy);

        // 返回结果
        java.util.HashMap<String, Object> data = new java.util.HashMap<>();
        data.put("numberOfAdd", 1);
        data.put("pages", 1);
        return WebResult.createSuccessWebResult(data, "添加成功");
    }

//    @Operation(summary = "修改医保政策")
//    @PostMapping("/updateMedicalPolicy")
//    public WebResult<Object> updateMedicalPolicy(@RequestBody MedicalPolicy medicalPolicy) {
//        // 检查ID是否存在
//        if (medicalPolicy.getId() == null) {
//            return WebResult.createFailureWebResult("医保政策ID不能为空");
//        }
//
//        // 检查记录是否存在
//        MedicalPolicy existing = this.medicalPolicyManager.getMedicalPolicyById(medicalPolicy.getId());
//        if (existing == null) {
//            return WebResult.createFailureWebResult("医保政策不存在");
//        }
//
//        // 执行更新操作
//        this.medicalPolicyManager.addOrUpdateMedicalPolicy(medicalPolicy);
//
//        // 获取更新后的完整数据
//        MedicalPolicy updatedPolicy = this.medicalPolicyManager.getMedicalPolicyById(medicalPolicy.getId());
//
//        // 创建返回数据
//        java.util.HashMap<String, Object> data = new java.util.HashMap<>();
//        data.put("id", updatedPolicy.getId());
//        data.put("title", updatedPolicy.getTitle());
//        data.put("message", updatedPolicy.getMessage());
//        data.put("cityNumber", updatedPolicy.getCityNumber());
//
//        return WebResult.createSuccessWebResult(data, "修改成功");
//    }


    @Operation(summary = "修改医保政策")
    @PostMapping("/updateMedicalPolicy")
    public WebResult<Object> updateMedicalPolicy(@RequestBody MedicalPolicy medicalPolicy) {
        // 检查ID是否存在
        if (medicalPolicy.getId() == null) {
            return WebResult.createFailureWebResult("医保政策ID不能为空");
        }

        // 检查记录是否存在
        MedicalPolicy existing = this.medicalPolicyManager.getMedicalPolicyById(medicalPolicy.getId());
        if (existing == null) {
            return WebResult.createFailureWebResult("医保政策不存在");
        }

        // 确保必要的字段都被设置
        if (StringUtils.isBlank(medicalPolicy.getCityNumber())) {
            return WebResult.createFailureWebResult("城市编号不能为空");
        }
        if (StringUtils.isBlank(medicalPolicy.getTitle())) {
            return WebResult.createFailureWebResult("政策标题不能为空");
        }
        if (StringUtils.isBlank(medicalPolicy.getMessage())) {
            return WebResult.createFailureWebResult("政策简介不能为空");
        }

        // 执行更新操作
        this.medicalPolicyManager.addOrUpdateMedicalPolicy(medicalPolicy);

        // 获取更新后的完整数据
        MedicalPolicy updatedPolicy = this.medicalPolicyManager.getMedicalPolicyById(medicalPolicy.getId());

        // 创建返回数据
        java.util.HashMap<String, Object> data = new java.util.HashMap<>();
        data.put("id", updatedPolicy.getId());
        data.put("title", updatedPolicy.getTitle());
        data.put("message", updatedPolicy.getMessage());
        data.put("cityNumber", updatedPolicy.getCityNumber());
        data.put("createTime", updatedPolicy.getCreateTime());
        data.put("updateTime", updatedPolicy.getUpdateTime());

        return WebResult.createSuccessWebResult(data, "修改成功");
    }


    @GetMapping("/getMedicalPolicyById")
    @Operation(summary = "获取医保政策", description = "按医保政策ID获取医保政策信息", parameters = {
            @Parameter(name = "id", description = "医保政策ID")
    })
    public WebResult<MedicalPolicy> getMedicalPolicyById(@RequestParam Long id, Locale locale) {
        MedicalPolicy medicalPolicy = this.medicalPolicyManager.getMedicalPolicyById(id);
        if (medicalPolicy == null) {
            String error = "医保政策不存在: " + id;
            return WebResult.createFailureWebResult(error);
        }
        return WebResult.createSuccessWebResult(medicalPolicy);
    }

    @DeleteMapping("/deleteMedicalPolicy")
    @Operation(summary = "删除医保政策", description = "根据cityNumber、title和message条件或id删除医保政策记录")
    public WebResult<Object> deleteMedicalPolicy(@Parameter(description = "包含cityNumber、title和message条件的请求对象，或包含id的请求对象") @RequestBody java.util.Map<String, Object> request) {
        // 用于存储要删除的政策ID列表
        java.util.List<Long> idList = new java.util.ArrayList<>();

        // 情况1：检查是否提供了cityNumber、title和message字段
        if (request.containsKey("cityNumber") && request.containsKey("title") && request.containsKey("message")) {
            try {
                // 解析cityNumber参数
                Long cityNumber = null;
                Object cityNumberObj = request.get("cityNumber");
                if (cityNumberObj instanceof Number) {
                    cityNumber = ((Number) cityNumberObj).longValue();
                } else if (cityNumberObj instanceof String) {
                    try {
                        cityNumber = Long.parseLong((String) cityNumberObj);
                    } catch (NumberFormatException e) {
                        return WebResult.createFailureWebResult("cityNumber格式无效");
                    }
                } else {
                    return WebResult.createFailureWebResult("cityNumber参数类型错误");
                }

                // 获取title和message
                String title = request.get("title").toString();
                String message = request.get("message").toString();

                // 验证参数有效性
                if (cityNumber == null || cityNumber <= 0) {
                    return WebResult.createFailureWebResult("无效的cityNumber值");
                }
                if (title == null || title.trim().isEmpty()) {
                    return WebResult.createFailureWebResult("title不能为空");
                }
                if (message == null || message.trim().isEmpty()) {
                    return WebResult.createFailureWebResult("message不能为空");
                }

                // 查询匹配的医保政策记录
                List<MedicalPolicy> allPolicies = this.medicalPolicyManager.findAllMedicalPolicies();
                for (MedicalPolicy policy : allPolicies) {
                    if (policy.getCityNumber().equals(cityNumber) &&
                            policy.getTitle().equals(title) &&
                            policy.getMessage().equals(message)) {
                        idList.add(policy.getId());
                    }
                }

                // 检查是否找到匹配的记录
                if (idList.isEmpty()) {
                    return WebResult.createFailureWebResult("未找到匹配的医保政策记录");
                }

            } catch (Exception e) {
                return WebResult.createFailureWebResult("根据条件查询医保政策记录失败：" + e.getMessage());
            }
        }
        // 情况2：检查是否提供了id字段
        else if (request.containsKey("id")) {
            try {
                // 获取并验证id参数
                Long id = null;
                Object idObj = request.get("id");
                if (idObj instanceof Number) {
                    id = ((Number) idObj).longValue();
                } else if (idObj instanceof String) {
                    try {
                        id = Long.parseLong((String) idObj);
                    } catch (NumberFormatException e) {
                        return WebResult.createFailureWebResult("ID格式无效");
                    }
                } else {
                    return WebResult.createFailureWebResult("ID参数类型错误");
                }

                // 检查id是否有效
                if (id == null || id <= 0) {
                    return WebResult.createFailureWebResult("无效的ID值");
                }

                // 检查记录是否存在
                MedicalPolicy existingPolicy = this.medicalPolicyManager.getMedicalPolicyById(id);
                if (existingPolicy == null) {
                    return WebResult.createFailureWebResult("删除失败，未找到对应的医保政策记录");
                }

                idList.add(id);
            } catch (Exception e) {
                return WebResult.createFailureWebResult("验证ID失败：" + e.getMessage());
            }
        }
        // 情况3：未提供有效的条件
        else {
            return WebResult.createFailureWebResult("未提供有效的删除条件，请提供cityNumber、title和message字段，或id字段");
        }

        try {
            // 执行删除操作
            Long[] idsArray = idList.toArray(new Long[0]);
            this.medicalPolicyManager.deleteMedicalPolicy(idsArray);

            // 创建返回数据
            java.util.HashMap<String, Object> data = new java.util.HashMap<>();
            data.put("numberOfPolicyDelete", idsArray.length);
            if (idsArray.length == 1) {
                data.put("id", idsArray[0]);
            } else {
                data.put("ids", idsArray);
            }

            return WebResult.createSuccessWebResult(data, "删除成功");
        } catch (Exception e) {
            return WebResult.createFailureWebResult("删除医保政策记录失败：" + e.getMessage());
        }
    }

    @GetMapping("/findMedicalPolicy")
    @Operation(summary = "分页查询医保政策(GET)", description = "根据URL参数分页查询医保政策列表")
    public WebResult<DataPage<MedicalPolicy>> findMedicalPolicyByParams(
            @RequestParam(defaultValue = "1") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String cityNumber) {
        MedicalPolicyQuery query = new MedicalPolicyQuery();
        query.setPageNumber(pageNumber);
        query.setPageSize(pageSize);
        query.setOffset((pageNumber - 1) * pageSize);
        query.setKeyword(keyword);
        query.setCityNumber(cityNumber);
        DataPage<MedicalPolicy> dataPage = this.medicalPolicyManager.findMedicalPolicy(query);
        return WebResult.createSuccessWebResult(dataPage);
    }

    @GetMapping("/isPolicyNameExist")
    @Operation(summary = "检查医保政策名称是否已存在", description = "检查医保政策名称是否已存在")
    public WebResult<Boolean> isPolicyNameExist(@Parameter(description = "医保政策名称") @RequestParam String policyName) {
        return WebResult.createSuccessWebResult(this.medicalPolicyManager.isPolicyNameExist(policyName));
    }

    @GetMapping("/findAllMedicalPolicies")
    @Operation(summary = "获取所有医保政策", description = "获取所有医保政策")
    public WebResult<List<MedicalPolicy>> findAllMedicalPolicies() {
        return WebResult.createSuccessWebResult(this.medicalPolicyManager.findAllMedicalPolicies());
    }

}