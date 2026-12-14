package com.g2rain.cms.api;

import com.g2rain.common.model.PageData;
import com.g2rain.common.model.PageSelectListDto;
import com.g2rain.common.model.Result;
import com.g2rain.cms.dto.SpaceSelectDto;
import com.g2rain.cms.vo.SpaceVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.service.annotation.GetExchange;


/**
 * 内容空间表API接口
 * 表名: space
 *
 * @author G2rain Generator
 */
@Tag(name = "内容空间", description = "内容空间（站点下的内容域）：列表与分页查询")
public interface SpaceApi {

    /**
     * 根据条件查询列表
     *
     * @param selectDto 查询条件DTO
     * @return 数据列表
     */
    @GetExchange("/list")
    @Operation(summary = "查询内容空间列表", description = "按查询条件筛选内容空间，不分页返回列表")
    Result<List<SpaceVo>> selectList(SpaceSelectDto selectDto);

    /**
     * 根据条件分页查询
     *
     * @param selectDto 查询条件DTO（包含分页参数）
     * @return 分页数据
     */
    @GetExchange("/page")
    @Operation(summary = "分页查询内容空间", description = "按查询条件筛选内容空间并分页，含总数与当前页数据")
    Result<PageData<SpaceVo>> selectPage(PageSelectListDto<SpaceSelectDto> selectDto);
}