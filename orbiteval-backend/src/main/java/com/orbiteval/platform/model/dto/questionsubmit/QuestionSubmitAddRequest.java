package com.orbiteval.platform.model.dto.questionsubmit;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 创建请求
 *
 * @author <a href="https://github.com/zc87445/OrbitEval">OrbitEval Team</a>
 * @from <a href="https://github.com/zc87445/OrbitEval">OrbitEval</a>
 */
@Data
public class QuestionSubmitAddRequest implements Serializable {

    /**
     * 编程语言
     */
    private String language;

    /**
     * 用户代码
     */
    private String code;

    /**
     * 题目 id
     */
    private Long questionId;

    @Serial
    private static final long serialVersionUID = 1L;
}