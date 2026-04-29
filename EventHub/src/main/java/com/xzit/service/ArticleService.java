package com.xzit.service;

import com.xzit.pojo.Article;
import com.xzit.pojo.PageBean;

public interface ArticleService {
    // 新增
    void add(Article article);
    // 文章列表
    PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state);
    // 寻找文章
    Article findById(Integer id);
    // 更新文章
    void update(Article article);
    // 删除文章
    void delete(Integer id);
}
