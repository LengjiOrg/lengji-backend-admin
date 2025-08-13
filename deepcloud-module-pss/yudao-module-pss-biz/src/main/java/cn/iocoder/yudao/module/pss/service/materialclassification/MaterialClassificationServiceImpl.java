package cn.iocoder.yudao.module.pss.service.materialclassification;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationQueryReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialclassification.MaterialClassificationDO;
import cn.iocoder.yudao.module.pss.dal.mysql.materialclassification.MaterialClassificationMapper;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;


/**
 * 物料分类信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class MaterialClassificationServiceImpl implements MaterialClassificationService {

    @Resource
    private MaterialClassificationMapper materialClassificationMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createMaterialClassification(MaterialClassificationSaveReqVO createReqVO) {
        // 物料分类编码和物料分类名称唯一性校验
        List<MaterialClassificationDO> list = materialClassificationMapper.selectList();
        validCodeUnique(createReqVO.getCode(), list);
        validNameUnique(createReqVO.getName(), list);
        // 插入
        MaterialClassificationDO materialClassification = BeanUtils.toBean(createReqVO, MaterialClassificationDO.class);
        materialClassificationMapper.insert(materialClassification);
        // 返回
        return materialClassification.getId();
    }

    private void validCodeUnique(String code, List<MaterialClassificationDO> list) {
        long codeCount = list.stream().filter(item -> StringUtils.equals(item.getCode(), code)).count();
        if (codeCount > 0) {
            throw exception(MATERIAL_CLASSIFICATION_CODE_EXISTS);
        }
    }

    private void validNameUnique(String name, List<MaterialClassificationDO> list) {
        long nameCount = list.stream().filter(item -> StringUtils.equals(item.getName(), name)).count();
        if (nameCount > 0) {
            throw exception(MATERIAL_CLASSIFICATION_NAME_EXISTS);
        }
    }

    @Override
    public void updateMaterialClassification(MaterialClassificationSaveReqVO updateReqVO) {
        // 校验存在
        MaterialClassificationDO materialClassificationDO = validateMaterialClassificationExists(updateReqVO.getId());
        // 物料分类编码和物料分类名称唯一性校验
        List<MaterialClassificationDO> list = materialClassificationMapper.selectList();
        if (!materialClassificationDO.getCode().equals(updateReqVO.getCode())){
            validCodeUnique(updateReqVO.getCode(), list);
        }
        if (!materialClassificationDO.getName().equals(updateReqVO.getName())){
            validNameUnique(updateReqVO.getName(), list);
        }
        // 更新
        MaterialClassificationDO updateObj = BeanUtils.toBean(updateReqVO, MaterialClassificationDO.class);
        materialClassificationMapper.updateById(updateObj);
    }

    @Override
    public void deleteMaterialClassification(Integer id) {
        // 校验存在
        validateMaterialClassificationExists(id);
        // 删除
        materialClassificationMapper.deleteById(id);
    }

    private MaterialClassificationDO validateMaterialClassificationExists(Integer id) {
        MaterialClassificationDO materialClassificationDO = materialClassificationMapper.selectById(id);
        if ( materialClassificationDO == null) {
            throw exception(MATERIAL_CLASSIFICATION_NOT_EXISTS);
        }
        return materialClassificationDO;
    }

    @Override
    public MaterialClassificationRespVO getMaterialClassification(Integer id) {
        List<MaterialClassificationRespVO> list = this.getMaterialClassificationList(new MaterialClassificationQueryReqVO().setId(id));
        if (list.isEmpty()){
            return null;
        }
        return list.get(0);
    }

    @Override
    public List<MaterialClassificationRespVO> getMaterialClassificationList(MaterialClassificationQueryReqVO reqVO) {
        LambdaQueryWrapper<MaterialClassificationDO> queryWrapper = new LambdaQueryWrapper<>(MaterialClassificationDO.class);
        queryWrapper.eq(reqVO.getId() != null, MaterialClassificationDO::getId, reqVO.getId());
        queryWrapper.like(StringUtils.isNotEmpty(reqVO.getName()), MaterialClassificationDO::getName, reqVO.getName());
        queryWrapper.like(StringUtils.isNotEmpty(reqVO.getCode()), MaterialClassificationDO::getCode, reqVO.getCode());

        List<MaterialClassificationDO> list = materialClassificationMapper.selectList(queryWrapper);

        if (list.isEmpty()) {
            return Collections.emptyList();
        }

        // Step 1: 转换为 VO 列表
        List<MaterialClassificationRespVO> voList = BeanUtils.toBean(list, MaterialClassificationRespVO.class);

        // Step 2: 构建 Map<code, node>
        Map<String, MaterialClassificationRespVO> codeToNodeMap = new HashMap<>();
        // 获取用户信息
        Map<Long, String> userInfoMap = fetchUserInfoMap(voList, MaterialClassificationRespVO::getCreator, MaterialClassificationRespVO::getUpdater, adminUserApi);
        for (MaterialClassificationRespVO node : voList) {
            node.setCreator(userInfoMap.get(Long.valueOf(node.getCreator())));
            node.setUpdater(userInfoMap.get(Long.valueOf(node.getUpdater())));
            codeToNodeMap.put(node.getCode(), node);
        }

        // Step 3: 建立父子关系
        for (MaterialClassificationRespVO node : voList) {
            String ownerCode = node.getOwner();
            if (StringUtils.isNotBlank(ownerCode)) {
                MaterialClassificationRespVO parentNode = codeToNodeMap.get(ownerCode);
                if (parentNode != null) {
                    if (parentNode.getChildren() == null) {
                        parentNode.setChildren(new ArrayList<>());
                    }
                    parentNode.getChildren().add(node);
                }
            }
        }

        // Step 4: 筛选根节点（owner 为空）
        List<MaterialClassificationRespVO> rootNodes = voList.stream()
                .filter(node -> StringUtils.isBlank(node.getOwner()))
                .collect(Collectors.toList());

        // Step 5: 对整个树结构按 sort 排序（递归）
        sortChildrenRecursively(rootNodes);

        return rootNodes;
    }

    @Override
    public List<MaterialClassificationExportVO> getExportData(MaterialClassificationQueryReqVO reqVO) {
        List<MaterialClassificationRespVO> rootNodes = this.getMaterialClassificationList(reqVO);
        // 使用 DFS 展开为平铺列表
        List<MaterialClassificationExportVO> exportList = new ArrayList<>();
        for (MaterialClassificationRespVO rootNode : rootNodes) {
            dfsFlatten(rootNode, exportList);
        }
        return exportList;
    }

    private void dfsFlatten(MaterialClassificationRespVO node, List<MaterialClassificationExportVO> exportList) {
        // 当前节点加入列表
        MaterialClassificationExportVO exportVO = BeanUtils.toBean(node, MaterialClassificationExportVO.class);
        exportList.add(exportVO);

        // 递归处理子节点
        if (node.getChildren() != null && !node.getChildren().isEmpty()) {
            for (MaterialClassificationRespVO child : node.getChildren()) {
                dfsFlatten(child, exportList);
            }
        }
    }

    private void sortChildrenRecursively(List<MaterialClassificationRespVO> nodes) {
        if (nodes == null || nodes.isEmpty()) {
            return;
        }

        // 对当前层级按 sort 升序排序（转换为 Integer 比较）
        nodes.sort(Comparator.comparing(
                node -> {
                    try {
                        return Integer.valueOf(node.getSort());
                    } catch (NumberFormatException | NullPointerException e) {
                        return Integer.MAX_VALUE; // 将非数字或 null 放到最后
                    }
                },
                Comparator.nullsLast(Comparator.naturalOrder())
        ));

        // 递归排序每个子节点
        for (MaterialClassificationRespVO node : nodes) {
            sortChildrenRecursively(node.getChildren());
        }
    }

}