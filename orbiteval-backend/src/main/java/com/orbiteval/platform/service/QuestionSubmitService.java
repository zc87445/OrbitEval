package com.orbiteval.platform.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.orbiteval.platform.model.dto.question.QuestionQueryRequest;
import com.orbiteval.platform.model.dto.questionsubmit.QuestionSubmitAddRequest;
import com.orbiteval.platform.model.dto.questionsubmit.QuestionSubmitQueryRequest;
import com.orbiteval.platform.model.entity.Question;
import com.orbiteval.platform.model.entity.QuestionSubmit;
import com.baomidou.mybatisplus.extension.service.IService;
import com.orbiteval.platform.model.entity.User;
import com.orbiteval.platform.model.vo.QuestionSubmitVO;
import com.orbiteval.platform.model.vo.QuestionVO;

import javax.servlet.http.HttpServletRequest;

/**
* @author OrbitEval Team
* @description 针对表【question_submit(题目提交)】的数据库操作Service
* @createDate 2023-08-07 20:58:53
*/
public interface QuestionSubmitService extends IService<QuestionSubmit> {
    
    /**
     * 题目提交
     *
     * @param questionSubmitAddRequest 题目提交信息
     * @param loginUser
     * @return
     */
    long doQuestionSubmit(QuestionSubmitAddRequest questionSubmitAddRequest, User loginUser);

    /**
     * 获取查询条件
     *
     * @param questionSubmitQueryRequest
     * @return
     */
    QueryWrapper<QuestionSubmit> getQueryWrapper(QuestionSubmitQueryRequest questionSubmitQueryRequest);

    /**
     * 获取题目封装
     *
     * @param questionSubmit
     * @param loginUser
     * @return
     */
    QuestionSubmitVO getQuestionSubmitVO(QuestionSubmit questionSubmit, User loginUser);

    /**
     * 分页获取题目封装
     *
     * @param questionSubmitPage
     * @param loginUser
     * @return
     */
    Page<QuestionSubmitVO> getQuestionSubmitVOPage(Page<QuestionSubmit> questionSubmitPage, User loginUser);
}
