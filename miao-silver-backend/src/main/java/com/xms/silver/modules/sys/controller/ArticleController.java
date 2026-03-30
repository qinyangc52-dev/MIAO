package com.xms.silver.modules.sys.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xms.silver.common.Result;
import com.xms.silver.modules.sys.entity.Article;
import com.xms.silver.modules.sys.mapper.ArticleMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/sys/article")
@CrossOrigin
public class ArticleController extends ServiceImpl<ArticleMapper, Article> {

    // 1. 获取文章列表
    @GetMapping("/list")
    public Result<List<Article>> listArticle() {
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Article::getCreateTime);
        return Result.success(this.list(wrapper));
    }

    // 2. 获取文章详情 (并增加阅读量)
    @GetMapping("/detail")
    public Result<Article> getDetail(@RequestParam Long id) {
        Article article = this.getById(id);
        if (article != null) {
            // 每次查看，阅读量+1
            article.setViews(article.getViews() + 1);
            this.updateById(article);
            return Result.success(article);
        }
        return Result.error("文章不存在");
    }

    // 3. 【后台用】发布/修改文章
    @PostMapping("/save")
    public Result<String> saveArticle(@RequestBody Article article) {
        if (article.getViews() == null) article.setViews(0);
        this.saveOrUpdate(article);
        return Result.success("保存成功");
    }

    // 4. 【后台用】删除
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        this.removeById(id);
        return Result.success("删除成功");
    }
}