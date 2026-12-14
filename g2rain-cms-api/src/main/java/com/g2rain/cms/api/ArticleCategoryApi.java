package com.g2rain.cms.api;

import com.g2rain.common.model.PageData;
import com.g2rain.common.model.PageSelectListDto;
import com.g2rain.common.model.Result;
import com.g2rain.cms.dto.ArticleCategorySelectDto;
import com.g2rain.cms.vo.ArticleCategoryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.service.annotation.GetExchange;


/**
 * 文章分类表API接口
 * 表名: article_category
 *
 * @author G2rain Generator
 */
@Tag(name = "文章分类", description = "文章分类：列表与分页查询")
public interface ArticleCategoryApi {

    /**
     * 根据条件查询列表
     *
     * @param selectDto 查询条件DTO
     * @return 数据列表
     */
    @GetExchange("/list")
    @Operation(summary = "查询文章分类列表", description = "按查询条件筛选文章分类，不分页返回列表")
    Result<List<ArticleCategoryVo>> selectList(ArticleCategorySelectDto selectDto);

    /**
     * 根据条件分页查询
     *
     * @param selectDto 查询条件DTO（包含分页参数）
     * @return 分页数据
     */
    @GetExchange("/page")
    @Operation(summary = "分页查询文章分类", description = "按查询条件筛选文章分类并分页，含总数与当前页数据")
    Result<PageData<ArticleCategoryVo>> selectPage(PageSelectListDto<ArticleCategorySelectDto> selectDto);
}