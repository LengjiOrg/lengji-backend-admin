package cn.iocoder.yudao.module.infra.api.file.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "RPC 服务 - 文件删除 Request DTO")
@Data
public class FileDeleteReqDTO {

    @Schema(description = "文件url", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "文件url不能为空")
    private String url;

}
